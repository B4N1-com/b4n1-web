// resolver.go — de donde sale el motor cuando el paquete no lo lleva dentro.
//
// El paquete publicado es el SDK: el motor viaja como asset del release
// v0.16.10 del crate, se verifica por SHA-256 contra el SHA256SUMS del MISMO tag
// y se cachea. B4N1_WEB_BIN gana siempre (puerta offline): no hay bin/
// empotrado ni adivinar por PATH.
package b4n1web

import (
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"io"
	"net/http"
	"os"
	"path/filepath"
	"runtime"
	"strings"
	"time"
)

const (
	engineCrate       = "b4n1-web"
	engineVersion     = "0.16.10"
	engineAsset       = "b4n1web"
	engineBinEnv      = "B4N1_WEB_BIN"
	engineLegacyEnv   = "B4N1_WEB_BIN_PATH"
	engineCacheEnv    = "B4N1_WEB_CACHE_DIR"
	engineBaseEnv     = "B4N1_WEB_RELEASE_BASE_URL"
	engineDefaultBase = "https://github.com/B4N1-com/b4n1-web/releases/download"
)

var enginePublished = []string{"linux-amd64", "linux-arm64", "linux-ia32",
	"macos-x64", "macos-arm64", "windows-amd64", "windows-ia32"}

// ResolveError is the typed failure; its message starts with the code.
type ResolveError struct {
	Code string
	Msg  string
}

func (e *ResolveError) Error() string { return e.Code + ": " + e.Msg }

func resolveErr(code, format string, args ...any) error {
	return &ResolveError{Code: code, Msg: fmt.Sprintf(format, args...)}
}

func enginePlatform() string {
	arch := map[string]string{"amd64": "amd64", "arm64": "arm64", "386": "ia32"}[runtime.GOARCH]
	if arch == "" {
		return ""
	}
	switch runtime.GOOS {
	case "linux":
		return "linux-" + arch
	case "darwin":
		return "macos-" + arch
	case "windows":
		return "windows-" + arch
	}
	return ""
}

func engineAssetName(plat string) string {
	if strings.HasPrefix(plat, "windows-") {
		return engineAsset + "-" + plat + ".exe"
	}
	return engineAsset + "-" + plat
}

func engineCacheRoot() string {
	if o := strings.TrimSpace(os.Getenv(engineCacheEnv)); o != "" {
		return o
	}
	base := os.Getenv("XDG_CACHE_HOME")
	if base == "" {
		home, _ := os.UserHomeDir()
		base = filepath.Join(home, ".cache")
	}
	return filepath.Join(base, "b4n1", engineCrate, engineVersion)
}

func engineSHA256(path string) (string, error) {
	f, err := os.Open(path)
	if err != nil {
		return "", err
	}
	defer f.Close()
	h := sha256.New()
	if _, err := io.Copy(h, f); err != nil {
		return "", err
	}
	return hex.EncodeToString(h.Sum(nil)), nil
}

func engineReadSums(text, asset string) string {
	for _, line := range strings.Split(text, "\n") {
		fields := strings.Fields(strings.TrimSpace(line))
		if len(fields) == 2 && len(fields[0]) == 64 &&
			filepath.Base(strings.TrimPrefix(fields[1], "*")) == asset {
			return fields[0]
		}
	}
	return ""
}

func engineDownload(url, dest string) error {
	client := &http.Client{Timeout: 120 * time.Second}
	res, err := client.Get(url)
	if err != nil {
		return err
	}
	defer res.Body.Close()
	if res.StatusCode != http.StatusOK {
		return fmt.Errorf("HTTP %d", res.StatusCode)
	}
	out, err := os.Create(dest)
	if err != nil {
		return err
	}
	defer out.Close()
	_, err = io.Copy(out, res.Body)
	return err
}

// resolveEngine returns the engine path, downloading and verifying it if needed.
func resolveEngine() (string, error) {
	if explicit := strings.TrimSpace(os.Getenv(engineBinEnv)); explicit != "" {
		if _, err := os.Stat(explicit); err != nil {
			return "", resolveErr("web-binary-not-found",
				"%s=%s no existe (la variable es la puerta offline)", engineBinEnv, explicit)
		}
		return explicit, nil
	}
	if legacy := strings.TrimSpace(os.Getenv(engineLegacyEnv)); legacy != "" {
		if _, err := os.Stat(legacy); err != nil {
			return "", resolveErr("web-binary-not-found", "%s=%s no existe", engineLegacyEnv, legacy)
		}
		return legacy, nil
	}

	plat := enginePlatform()
	known := false
	for _, p := range enginePublished {
		if p == plat {
			known = true
		}
	}
	if !known {
		return "", resolveErr("web-unsupported-platform",
			"%s/%s fuera de la matriz (%s)", runtime.GOOS, runtime.GOARCH, strings.Join(enginePublished, " "))
	}

	asset := engineAssetName(plat)
	dir := filepath.Join(engineCacheRoot(), plat)
	file := filepath.Join(dir, asset)
	sums := filepath.Join(dir, "SHA256SUMS")
	base := strings.TrimRight(os.Getenv(engineBaseEnv), "/")
	if base == "" {
		base = engineDefaultBase
	}

	if sumText, err := os.ReadFile(sums); err == nil {
		if want := engineReadSums(string(sumText), asset); want != "" {
			if got, err := engineSHA256(file); err == nil && got == want {
				return file, nil // cache fiel: sin red
			}
		}
	}

	if err := os.MkdirAll(dir, 0o755); err != nil {
		return "", resolveErr("web-download-failed", "no se pudo crear %s: %v", dir, err)
	}
	tag := base + "/v" + engineVersion
	if err := engineDownload(tag+"/"+asset, file); err != nil {
		return "", resolveErr("web-download-failed",
			"no se pudo descargar %s desde %s (%v). pon %s y SHA256SUMS en %s o define %s",
			asset, tag, err, asset, dir, engineBinEnv)
	}
	if err := engineDownload(tag+"/SHA256SUMS", sums); err != nil {
		return "", resolveErr("web-download-failed", "no se pudo descargar SHA256SUMS (%v)", err)
	}

	sumText, _ := os.ReadFile(sums)
	want := engineReadSums(string(sumText), asset)
	got, err := engineSHA256(file)
	if err != nil || want == "" || want != got {
		os.Remove(file)
		return "", resolveErr("web-checksum-mismatch",
			"%s esperado %q y recibido %q; NO se ejecuta", asset, want, got)
	}
	if err := os.Chmod(file, 0o755); err != nil {
		return "", resolveErr("web-download-failed", "no se pudo marcar ejecutable %s: %v", file, err)
	}
	return file, nil
}

var _ = errors.New

// Resolve returns the engine path, downloading and verifying the release asset
// when needed. It is the contract the release-delivery suite drives; ResolveError
// carries the typed code (web-download-failed, web-checksum-mismatch, ...).
func Resolve() (string, error) {
	return resolveEngine()
}

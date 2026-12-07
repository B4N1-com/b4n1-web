package main

import (
	"fmt"
	"os"
	"path/filepath"
	"runtime"

	web "github.com/B4N1-com/b4n1-web/sdks/go"
)

// The Go module does not ship the engine (it resolves an installed one), so the
// smoke points B4N1WEB_BIN_PATH at the binary built in the SDK tree — the same
// variable an operator sets after installing it.
func main() {
	if os.Getenv("B4N1WEB_BIN_PATH") == "" {
		name := "b4n1web-linux-amd64"
		switch runtime.GOOS {
		case "darwin":
			if runtime.GOARCH == "arm64" {
				name = "b4n1web-macos-arm64"
			} else {
				name = "b4n1web-macos-x64"
			}
		case "windows":
			name = "b4n1web-windows-amd64.exe"
		case "linux":
			if runtime.GOARCH == "arm64" {
				name = "b4n1web-linux-arm64"
			}
		}
		os.Setenv("B4N1WEB_BIN_PATH",
			filepath.Join(os.Getenv("B4N1_SMOKE_TREE"), "sdks", "python", "b4n1web", "bin", name))
	}

	browser, err := web.New(web.Options{})
	if err != nil {
		panic(err)
	}
	if browser.BinaryPath() == "" {
		panic("the module resolved no engine")
	}
	fmt.Println("ok")
}

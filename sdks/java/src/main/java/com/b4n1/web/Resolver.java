package com.b4n1.web;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.Locale;
import java.util.function.Function;

/**
 * Resolver — de donde sale el motor cuando el paquete no lo lleva dentro.
 *
 * <p>El paquete publicado es el SDK: el motor viaja como asset del release
 * v&lt;VERSION&gt; del crate, se verifica por SHA-256 contra el SHA256SUMS del
 * MISMO tag y se cachea. {@code B4N1_WEB_BIN} gana siempre (puerta offline):
 * no hay {@code bin/} empotrado ni adivinar por PATH.
 */
public final class Resolver {

    public static final String CRATE = "b4n1-web";
    public static final String VERSION = "0.16.10";
    public static final String BIN_ENV = "B4N1_WEB_BIN";
    public static final String LEGACY_ENV = "B4N1_WEB_BIN_PATH";
    public static final String CACHE_ENV = "B4N1_WEB_CACHE_DIR";
    public static final String BASE_ENV = "B4N1_WEB_RELEASE_BASE_URL";
    public static final String DEFAULT_BASE =
            "https://github.com/B4N1-com/b4n1-web/releases/download";
    public static final String ASSET = "b4n1web";
    private static final String[] PUBLISHED = {
        "linux-amd64", "linux-arm64", "linux-ia32",
        "macos-x64", "macos-arm64", "windows-amd64", "windows-ia32"
    };
    private static volatile Function<String, String> envLookup = System::getenv;

    private Resolver() {
    }

    /** Test seam: replaces the process environment lookup; null restores System.getenv. */
    static void setEnvLookup(Function<String, String> lookup) {
        envLookup = lookup == null ? System::getenv : lookup;
    }

    /** Fallo tipado: el prefijo del mensaje ES el codigo. */
    public static final class ResolverException extends RuntimeException {
        private static final long serialVersionUID = 1L;
        private final String code;

        public ResolverException(String code, String message) {
            super(code + ": " + message);
            this.code = code;
        }

        public String code() {
            return code;
        }
    }

    /** Plataforma publicada para esta JVM, o null. */
    public static String platformKey() {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        String arch = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
        String a = arch.equals("aarch64") || arch.equals("arm64") ? "arm64"
                : arch.equals("x86") || arch.equals("i386") || arch.equals("i686") ? "ia32"
                : arch.equals("amd64") || arch.equals("x86_64") ? "amd64" : null;
        if (a == null) {
            return null;
        }
        String plat;
        if (os.contains("linux")) {
            plat = "linux-" + a;
        } else if (os.contains("mac") || os.contains("darwin")) {
            // macOS publishes x64/arm64, never "amd64".
            plat = "macos-" + ("arm64".equals(a) ? "arm64" : "amd64".equals(a) ? "x64" : a);
        } else if (os.contains("win")) {
            plat = "windows-" + a;
        } else {
            return null;
        }
        for (String p : PUBLISHED) {
            if (p.equals(plat)) {
                return plat;
            }
        }
        return null;
    }

    public static String assetName(String plat) {
        return plat.startsWith("windows-") ? ASSET + "-" + plat + ".exe" : ASSET + "-" + plat;
    }

    public static Path cacheRoot() {
        String override = env(CACHE_ENV);
        if (!override.isEmpty()) {
            return Paths.get(override);
        }
        String xdg = env("XDG_CACHE_HOME");
        Path base = xdg.isEmpty()
                ? Paths.get(System.getProperty("user.home"), ".cache")
                : Paths.get(xdg);
        return base.resolve("b4n1").resolve(CRATE).resolve(VERSION);
    }

    private static String env(String name) {
        String v = envLookup.apply(name);
        return v == null ? "" : v.trim();
    }

    private static String sha256(Path file) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] digest = md.digest(Files.readAllBytes(file));
        // HexFormat is Java 17+ and this SDK targets 11: the loop keeps the
        // wrapper compiling on the oldest runtime we publish for (the b4n1-notary
        // wrapper hit exactly this and its EXEC check went red).
        StringBuilder hex = new StringBuilder(digest.length * 2);
        for (byte b : digest) {
            hex.append(Character.forDigit((b >> 4) & 0xF, 16));
            hex.append(Character.forDigit(b & 0xF, 16));
        }
        return hex.toString();
    }

    private static String readSums(String text, String asset) {
        for (String line : text.split("\\R")) {
            String[] parts = line.trim().split("\\s+");
            if (parts.length == 2 && parts[0].length() == 64
                    && Paths.get(parts[1].replaceFirst("^\\*", "")).getFileName().toString().equals(asset)) {
                return parts[0];
            }
        }
        return null;
    }

    private static void download(String url, Path dest) throws Exception {
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(30)).build();
        HttpRequest req = HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofSeconds(120)).GET().build();
        HttpResponse<byte[]> res = client.send(req, HttpResponse.BodyHandlers.ofByteArray());
        if (res.statusCode() != 200) {
            throw new IOException("HTTP " + res.statusCode());
        }
        Files.write(dest, res.body());
    }

    /** Ruta del motor, bajandolo y verificandolo si hace falta. */
    public static Path binaryPath() {
        String explicit = env(BIN_ENV);
        if (explicit.isEmpty()) {
            explicit = env(LEGACY_ENV);
        }
        if (!explicit.isEmpty()) {
            Path p = Paths.get(explicit);
            if (!Files.isRegularFile(p)) {
                throw new ResolverException("web-binary-not-found",
                        BIN_ENV + "=" + explicit + " no existe (la variable es la puerta offline)");
            }
            return p;
        }

        String plat = platformKey();
        if (plat == null) {
            throw new ResolverException("web-unsupported-platform",
                    System.getProperty("os.name") + "/" + System.getProperty("os.arch")
                            + " fuera de la matriz");
        }

        String asset = assetName(plat);
        Path dir = cacheRoot().resolve(plat);
        Path file = dir.resolve(asset);
        Path sums = dir.resolve("SHA256SUMS");
        String base = env(BASE_ENV);
        if (base.isEmpty()) {
            base = DEFAULT_BASE;
        }
        base = base.replaceAll("/$", "");

        try {
            if (Files.isRegularFile(file) && Files.isRegularFile(sums)) {
                String want = readSums(Files.readString(sums, StandardCharsets.UTF_8), asset);
                if (want != null && want.equals(sha256(file))) {
                    return file; // cache fiel: sin red
                }
            }
        } catch (Exception ignored) {
            // cache ilegible: se vuelve a descargar
        }

        String tag = base + "/v" + VERSION;
        try {
            Files.createDirectories(dir);
            download(tag + "/" + asset, file);
            download(tag + "/SHA256SUMS", sums);
        } catch (Exception e) {
            throw new ResolverException("web-download-failed",
                    "no se pudo descargar " + asset + " desde " + tag + " (" + e.getMessage()
                            + "). pon " + asset + " y SHA256SUMS en " + dir + " o define " + BIN_ENV);
        }

        try {
            String want = readSums(Files.readString(sums, StandardCharsets.UTF_8), asset);
            String got = sha256(file);
            if (want == null || !want.equals(got)) {
                Files.deleteIfExists(file);
                throw new ResolverException("web-checksum-mismatch",
                        asset + " esperado " + want + " y recibido " + got + "; NO se ejecuta");
            }
            file.toFile().setExecutable(true, false);
        } catch (ResolverException e) {
            throw e;
        } catch (Exception e) {
            throw new ResolverException("web-checksum-mismatch",
                    "no se pudo verificar " + asset + ": " + e.getMessage());
        }
        return file;
    }

    /** Contrato publico: ruta del motor como texto. */
    public static String resolve() {
        return binaryPath().toString();
    }
}

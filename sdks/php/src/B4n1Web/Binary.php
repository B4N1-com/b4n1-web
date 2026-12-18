<?php

declare(strict_types=1);

namespace B4n1Web;

require_once __DIR__ . '/../Resolver.php';

use B4n1Web\Exception\BinaryNotFoundException;

/**
 * Resolves the b4n1web binary. Order mirrors the Python/JS/C#/Java/Ruby SDKs:
 *
 *   1. B4N1WEB_BIN_PATH (explicit override, must exist + be executable)
 *   2. the engine bundled in this package (bin/)
 *   3. well-known user/system locations
 *   4. PATH scan
 *
 * No silent fallback: resolveOrThrow() raises BinaryNotFoundException with an
 * actionable install hint when nothing resolves.
 */
final class Binary
{
    /** @var array<string, string> platform triple => bundled file name */
    public const PLATFORM_BINARIES = [
        'linux-x86_64' => 'b4n1web-linux-amd64',
        'linux-aarch64' => 'b4n1web-linux-arm64',
        'darwin-x86_64' => 'b4n1web-macos-x64',
        'darwin-arm64' => 'b4n1web-macos-arm64',
        'win-x64' => 'b4n1web-windows-amd64.exe',
    ];

    private const INSTALL_HINT = 'Install it (curl -sL https://raw.githubusercontent.com/'
        . 'B4N1-com/b4n1-web/master/scripts/install.sh | bash) or set B4N1WEB_BIN_PATH.';

    /**
     * @param string|null $packageDir raíz del paquete (por defecto, este mismo).
     *   Existe para poder probar el caso "no hay motor empaquetado" con un
     *   directorio vacío: el paquete real SIEMPRE trae el suyo.
     */
    /**
     * Ruta del motor: B4N1_WEB_BIN (o el alias) o el asset del release,
     * verificado y cacheado. Sin bin/ empotrado ni rutas del sistema.
     */
    public static function resolve(?string $packageDir = null): ?string
    {
        try {
            return \B4n1\Web\Resolver::binaryPath();
        } catch (\Throwable $e) {
            return null;
        }
    }

    /** Ruta del motor empaquetado en este paquete, o null en una plataforma sin
     *  build. `__DIR__` es src/B4n1Web, así que bin/ está dos niveles arriba. */
    private static function bundledBinary(?string $packageDir = null): ?string
    {
        $os = strtolower(PHP_OS_FAMILY);
        $arch = strtolower(php_uname('m'));
        $arm = $arch === 'aarch64' || $arch === 'arm64';
        $key = match (true) {
            $os === 'linux' => $arm ? 'linux-aarch64' : 'linux-x86_64',
            $os === 'darwin' => $arm ? 'darwin-arm64' : 'darwin-x86_64',
            $os === 'windows' => 'win-x64',
            default => null,
        };
        $name = $key === null ? null : (self::PLATFORM_BINARIES[$key] ?? null);

        $root = $packageDir ?? (__DIR__ . '/../..');

        return $name === null ? null : $root . '/bin/' . $name;
    }

    /**
     * @throws BinaryNotFoundException when nothing resolves
     */
    public static function resolveOrThrow(?string $packageDir = null): string
    {
        $path = self::resolve($packageDir);
        if ($path === null) {
            throw new BinaryNotFoundException('b4n1web binary not found. ' . self::INSTALL_HINT);
        }

        return $path;
    }

    private static function isRunnable(string $path): bool
    {
        return is_file($path) && is_executable($path);
    }
}

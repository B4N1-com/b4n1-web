<?php
/**
 * Resolver — de donde sale el motor cuando el paquete no lo lleva dentro.
 *
 * El paquete publicado es el SDK: el motor viaja como asset del release
 * v0.16.10 del crate, se verifica por SHA-256 contra el SHA256SUMS del MISMO tag
 * y se cachea. B4N1_WEB_BIN gana siempre (puerta offline); no hay bin/
 * empotrado ni adivinar por PATH.
 */
declare(strict_types=1);

namespace B4n1\Web;

final class Resolver
{
    public const CRATE = 'b4n1-web';
    public const VERSION = '0.16.10';
    public const BIN_ENV = 'B4N1_WEB_BIN';
    public const LEGACY_ENV = 'B4N1_WEB_BIN_PATH';
    public const CACHE_ENV = 'B4N1_WEB_CACHE_DIR';
    public const BASE_ENV = 'B4N1_WEB_RELEASE_BASE_URL';
    public const DEFAULT_BASE = 'https://github.com/B4N1-com/b4n1-web/releases/download';
    public const ASSET = 'b4n1web';
    public const PUBLISHED = ['linux-amd64', 'linux-arm64', 'linux-ia32',
                              'macos-x64', 'macos-arm64', 'windows-amd64', 'windows-ia32'];

    /** Plataforma publicada para este PHP, o null. */
    public static function platformKey(): ?string
    {
        $arch = match (strtolower(php_uname('m'))) {
            'x86_64', 'amd64' => 'amd64',
            'aarch64', 'arm64' => 'arm64',
            'i386', 'i686', 'x86' => 'ia32',
            default => null,
        };
        if ($arch === null) {
            return null;
        }
        $plat = match (strtolower(PHP_OS_FAMILY)) {
            'linux' => "linux-$arch",
            'darwin' => "macos-$arch",
            'windows' => "windows-$arch",
            default => null,
        };

        return $plat !== null && in_array($plat, self::PUBLISHED, true) ? $plat : null;
    }

    public static function assetName(string $plat): string
    {
        return str_starts_with($plat, 'windows-') ? self::ASSET . "-$plat.exe" : self::ASSET . "-$plat";
    }

    public static function cacheRoot(): string
    {
        $override = trim((string) (getenv(self::CACHE_ENV) ?: ''));
        if ($override !== '') {
            return $override;
        }
        $base = getenv('XDG_CACHE_HOME') ?: (getenv('HOME') ?: sys_get_temp_dir()) . '/.cache';

        return $base . '/b4n1/' . self::CRATE . '/' . self::VERSION;
    }

    /** Ruta del motor, bajandolo y verificandolo si hace falta. */
    public static function binaryPath(): string
    {
        $explicit = trim((string) (getenv(self::BIN_ENV) ?: getenv(self::LEGACY_ENV) ?: ''));
        if ($explicit !== '') {
            if (!is_file($explicit)) {
                throw new ResolverError(
                    'web-binary-not-found',
                    self::BIN_ENV . "=$explicit no existe (la variable es la puerta offline)"
                );
            }

            return $explicit;
        }

        $plat = self::platformKey();
        if ($plat === null) {
            throw new ResolverError(
                'web-unsupported-platform',
                PHP_OS_FAMILY . '/' . php_uname('m') . ' fuera de la matriz (' . implode(' ', self::PUBLISHED) . ')'
            );
        }

        $asset = self::assetName($plat);
        $dir = self::cacheRoot() . "/$plat";
        $file = "$dir/$asset";
        $sums = "$dir/SHA256SUMS";
        $base = rtrim((string) (getenv(self::BASE_ENV) ?: self::DEFAULT_BASE), '/');

        if (is_file($file) && is_file($sums)) {
            $want = self::readSums((string) file_get_contents($sums), $asset);
            if ($want !== null && hash_equals($want, (string) hash_file('sha256', $file))) {
                return $file; // cache fiel: sin red
            }
        }

        if (!is_dir($dir) && !mkdir($dir, 0775, true) && !is_dir($dir)) {
            throw new ResolverError('web-download-failed', "no se pudo crear $dir");
        }
        $tag = $base . '/v' . self::VERSION;
        try {
            self::download("$tag/$asset", $file);
            self::download("$tag/SHA256SUMS", $sums);
        } catch (\Throwable $e) {
            throw new ResolverError(
                'web-download-failed',
                "no se pudo descargar $asset desde $tag ({$e->getMessage()}). "
                . "pon $asset y SHA256SUMS en $dir o define " . self::BIN_ENV
            );
        }

        $want = self::readSums((string) file_get_contents($sums), $asset);
        $got = (string) hash_file('sha256', $file);
        if ($want === null || !hash_equals($want, $got)) {
            @unlink($file);
            throw new ResolverError(
                'web-checksum-mismatch',
                "$asset esperado " . ($want ?? '<sin linea>') . " y recibido $got; NO se ejecuta"
            );
        }
        @chmod($file, 0755);

        return $file;
    }

    private static function download(string $url, string $dest): void
    {
        $ctx = stream_context_create(['http' => ['timeout' => 120, 'follow_location' => 1]]);
        $data = @file_get_contents($url, false, $ctx);
        if ($data === false) {
            throw new \RuntimeException('HTTP no respondio');
        }
        file_put_contents($dest, $data);
    }

    private static function readSums(string $text, string $asset): ?string
    {
        foreach (preg_split('/\R/', $text) as $line) {
            if (preg_match('/^([a-f0-9]{64})\s+\*?(.+)$/', trim($line), $m) && basename($m[2]) === $asset) {
                return $m[1];
            }
        }

        return null;
    }
}

/** Fallo tipado: el prefijo del codigo ES el codigo. */
final class ResolverError extends \RuntimeException
{
    public string $errorCode;

    public function __construct(string $code, string $message)
    {
        parent::__construct("$code: $message");
        $this->errorCode = $code;
    }
}

using System;
using System.Diagnostics;
using System.IO;
using System.Net.Http;
using System.Runtime.InteropServices;
using System.Security.Cryptography;

namespace B4N1Web
{
    /// <summary>
    /// Resolver — de donde sale el motor cuando el paquete no lo lleva dentro.
    ///
    /// El paquete publicado es el SDK: el motor viaja como asset del release
    /// v&lt;VERSION&gt; del crate, se verifica por SHA-256 contra el SHA256SUMS del
    /// MISMO tag y se cachea. B4N1_WEB_BIN gana siempre (puerta offline): no hay
    /// bin/ empotrado ni adivinar por PATH.
    /// </summary>
    public static class Resolver
    {
        public const string Crate = "b4n1-web";
        public const string Version = "0.16.10";
        public const string BinEnv = "B4N1_WEB_BIN";
        public const string LegacyEnv = "B4N1_WEB_BIN_PATH";
        public const string CacheEnv = "B4N1_WEB_CACHE_DIR";
        public const string BaseEnv = "B4N1_WEB_RELEASE_BASE_URL";
        public const string DefaultBase = "https://github.com/B4N1-com/b4n1-web/releases/download";
        public const string Asset = "b4n1web";

        private static readonly string[] Published =
        {
            "linux-amd64", "linux-arm64", "linux-ia32",
            "macos-x64", "macos-arm64", "windows-amd64", "windows-ia32"
        };

        /// <summary>Fallo tipado: el prefijo del mensaje ES el codigo.</summary>
        public sealed class ResolverException : Exception
        {
            public ResolverException(string code, string message) : base(code + ": " + message)
            {
                Code = code;
            }

            public string Code { get; }
        }

        /// <summary>Plataforma publicada para este runtime, o null.</summary>
        public static string PlatformKey()
        {
            string arch;
            switch (RuntimeInformation.ProcessArchitecture)
            {
                case Architecture.X64: arch = "amd64"; break;
                case Architecture.Arm64: arch = "arm64"; break;
                case Architecture.X86: arch = "ia32"; break;
                default: return null;
            }
            if (RuntimeInformation.IsOSPlatform(OSPlatform.Linux)) return "linux-" + arch;
            if (RuntimeInformation.IsOSPlatform(OSPlatform.OSX)) return "macos-" + arch;
            if (RuntimeInformation.IsOSPlatform(OSPlatform.Windows)) return "windows-" + arch;
            return null;
        }

        public static string AssetName(string platform)
        {
            return platform.StartsWith("windows-", StringComparison.Ordinal)
                ? Asset + "-" + platform + ".exe"
                : Asset + "-" + platform;
        }

        public static string CacheRoot()
        {
            var over = Environment.GetEnvironmentVariable(CacheEnv);
            if (!string.IsNullOrWhiteSpace(over)) return over.Trim();

            var xdg = Environment.GetEnvironmentVariable("XDG_CACHE_HOME");
            var baseDir = string.IsNullOrWhiteSpace(xdg)
                ? Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.UserProfile), ".cache")
                : xdg;
            return Path.Combine(baseDir, "b4n1", Crate, Version);
        }

        private static string Sha256(string path)
        {
            using (var sha = SHA256.Create())
            using (var stream = File.OpenRead(path))
            {
                return BitConverter.ToString(sha.ComputeHash(stream)).Replace("-", string.Empty).ToLowerInvariant();
            }
        }

        private static string ReadSums(string text, string asset)
        {
            foreach (var raw in text.Split('\n'))
            {
                var parts = raw.Trim().Split(new[] { ' ', '\t' }, StringSplitOptions.RemoveEmptyEntries);
                if (parts.Length == 2 && parts[0].Length == 64 &&
                    Path.GetFileName(parts[1].TrimStart('*')) == asset)
                {
                    return parts[0];
                }
            }
            return null;
        }

        private static void Download(string url, string dest)
        {
            using (var client = new HttpClient { Timeout = TimeSpan.FromSeconds(120) })
            {
                var bytes = client.GetByteArrayAsync(url).GetAwaiter().GetResult();
                File.WriteAllBytes(dest, bytes);
            }
        }

        /// <summary>Ruta del motor, bajandolo y verificandolo si hace falta.</summary>
        public static string Resolve()
        {
            var explicitBin = Environment.GetEnvironmentVariable(BinEnv);
            if (string.IsNullOrWhiteSpace(explicitBin))
            {
                explicitBin = Environment.GetEnvironmentVariable(LegacyEnv);
            }
            if (!string.IsNullOrWhiteSpace(explicitBin))
            {
                if (!File.Exists(explicitBin.Trim()))
                {
                    throw new ResolverException("web-binary-not-found",
                        BinEnv + "=" + explicitBin + " no existe (la variable es la puerta offline)");
                }
                return explicitBin.Trim();
            }

            var platform = PlatformKey();
            if (platform == null || Array.IndexOf(Published, platform) < 0)
            {
                throw new ResolverException("web-unsupported-platform",
                    RuntimeInformation.OSDescription + "/" + RuntimeInformation.ProcessArchitecture
                    + " fuera de la matriz");
            }

            var asset = AssetName(platform);
            var dir = Path.Combine(CacheRoot(), platform);
            var file = Path.Combine(dir, asset);
            var sums = Path.Combine(dir, "SHA256SUMS");
            var baseUrl = Environment.GetEnvironmentVariable(BaseEnv);
            if (string.IsNullOrWhiteSpace(baseUrl)) baseUrl = DefaultBase;
            baseUrl = baseUrl.TrimEnd('/');

            if (File.Exists(file) && File.Exists(sums))
            {
                var want = ReadSums(File.ReadAllText(sums), asset);
                if (want != null && want == Sha256(file)) return file; // cache fiel: sin red
            }

            var tag = baseUrl + "/v" + Version;
            try
            {
                Directory.CreateDirectory(dir);
                Download(tag + "/" + asset, file);
                Download(tag + "/SHA256SUMS", sums);
            }
            catch (Exception e)
            {
                throw new ResolverException("web-download-failed",
                    "no se pudo descargar " + asset + " desde " + tag + " (" + e.Message +
                    "). pon " + asset + " y SHA256SUMS en " + dir + " o define " + BinEnv);
            }

            var expected = ReadSums(File.ReadAllText(sums), asset);
            var got = Sha256(file);
            if (expected == null || expected != got)
            {
                File.Delete(file);
                throw new ResolverException("web-checksum-mismatch",
                    asset + " esperado " + (expected ?? "<sin linea>") + " y recibido " + got
                    + "; NO se ejecuta");
            }

            // netstandard2.0 no tiene File.SetUnixFileMode: sin el bit de
            // ejecucion, Process.Start falla aunque el binario sea correcto.
            if (!RuntimeInformation.IsOSPlatform(OSPlatform.Windows))
            {
                try
                {
                    var chmod = Process.Start(new ProcessStartInfo
                    {
                        FileName = "/bin/chmod",
                        Arguments = "755 \"" + file + "\"",
                        UseShellExecute = false,
                        CreateNoWindow = true,
                        RedirectStandardOutput = true,
                        RedirectStandardError = true
                    });
                    chmod?.WaitForExit(5000);
                }
                catch
                {
                    // si no hay chmod, el error de arranque dira por que
                }
            }
            return file;
        }
    }
}

require "digest"
require "fileutils"
require "net/http"
require "timeout"
require "uri"

# Resolver del motor (entrega sin binario, AGENTS.md §10m).
# El paquete es el SDK: el motor viaja como asset del release v<SDK_VERSION>,
# se verifica por SHA-256 y se cachea. B4N1_WEB_BIN gana siempre.
module B4n1WebResolver
  SDK_VERSION = "0.16.10"
  BIN_ENV = "B4N1_WEB_BIN"
  CACHE_ENV = "B4N1_WEB_CACHE_DIR"
  BASE_ENV = "B4N1_WEB_RELEASE_BASE_URL"
  CRATE = "b4n1-web"
  DEFAULT_BASE = "https://github.com/B4N1-com/b4n1-web/releases/download"
  PUBLISHED = %w[
    linux-amd64 linux-arm64 linux-ia32 macos-x64 macos-arm64
    windows-amd64 windows-ia32
  ].freeze

  # Fallo tipado: el prefijo del mensaje ES el código (net-*).
  class Error < RuntimeError; end

  class << self
    # Plataforma publicada para este Ruby; nil si no está soportada.
    def platform_key
      arch =
        case RUBY_PLATFORM
        when /x86_64|amd64/ then "amd64"
        when /aarch64|arm64/ then "arm64"
        when /i386|i686/ then "ia32"
        end
      return nil unless arch

      case RUBY_PLATFORM
      when /linux/ then "linux-#{arch}"
      when /darwin/ then "macos-#{arch == 'arm64' ? 'arm64' : 'x64'}"
      when /mingw|mswin/ then "windows-#{arch}"
      end
    end

    def asset_name(plat)
      plat.start_with?("windows-") ? "b4n1web-#{plat}.exe" : "b4n1web-#{plat}"
    end

    def cache_root
      override = ENV.fetch(CACHE_ENV, "").strip
      return File.expand_path(override) unless override.empty?

      case RUBY_PLATFORM
      when /mingw|mswin/
        ENV["LOCALAPPDATA"] || File.join(Dir.home, "AppData", "Local")
      when /darwin/
        File.join(Dir.home, "Library", "Caches")
      else
        ENV["XDG_CACHE_HOME"] || File.join(Dir.home, ".cache")
      end
    end

    def parse_sums(text)
      text.lines.each_with_object({}) do |line, out|
        parts = line.strip.split(/\s+/)
        next unless parts.length == 2

        out[parts[1].delete_prefix("*")] = parts[0].downcase
      end
    end

    def instructions(plat, asset)
      shown = plat || "<plataforma no publicada>"
      "descarga el fichero #{asset} y SHA256SUMS desde v#{SDK_VERSION} " \
        "(#{DEFAULT_BASE}/v#{SDK_VERSION}/), colócalos en " \
        "#{File.join(cache_root, 'b4n1', CRATE, SDK_VERSION, shown)}/ " \
        "o define #{BIN_ENV} con la ruta al binario"
    end

    # GET con redirects (GitHub manda a objects.githubusercontent.com).
    def http_get(url, dest, redirects = 5)
      raise Error, "demasiados redirects en #{url}" if redirects.negative?

      uri = URI.parse(url)
      res = Net::HTTP.start(uri.host, uri.port, use_ssl: uri.scheme == "https",
                            open_timeout: 30, read_timeout: 120) do |http|
        http.request(Net::HTTP::Get.new(uri))
      end
      case res
      when Net::HTTPSuccess
        File.binwrite(dest, res.body)
      when Net::HTTPRedirection
        http_get(URI.join(url, res["location"]).to_s, dest, redirects - 1)
      else
        raise Error, "HTTP #{res.code} en #{url}"
      end
    end

    # Ruta ejecutable del motor, descargándolo si hace falta.
    def binary_path
      env = ENV.fetch(BIN_ENV, "").strip
      unless env.empty?
        path = File.expand_path(env)
        return path if File.file?(path)

        raise Error, "web-binary-not-found: #{BIN_ENV}=#{env} no existe " \
                     "(la variable es la puerta offline y no cae a otra ruta)"
      end

      plat = platform_key
      unless plat
        raise Error, "web-unsupported-platform: #{RUBY_PLATFORM} no está " \
                     "publicada; plataformas del release: #{PUBLISHED.join(', ')}"
      end

      asset = asset_name(plat)
      dir = File.join(cache_root, "b4n1", CRATE, SDK_VERSION, plat)
      binary = File.join(dir, asset)
      sums_file = File.join(dir, "SHA256SUMS")

      if File.file?(binary) && File.file?(sums_file)
        expected = parse_sums(File.read(sums_file))[asset]
        return binary if expected && Digest::SHA256.file(binary).hexdigest == expected

        FileUtils.rm_f(binary) # caché corrupto: se descarta y se rebaja
      end

      base = ENV.fetch(BASE_ENV, DEFAULT_BASE).sub(%r{/+\z}, "")
      tag = "#{base}/v#{SDK_VERSION}"
      begin
        FileUtils.mkdir_p(dir)
      rescue SystemCallError => e
        raise Error, "web-download-failed: no se pudo crear el caché #{dir}: " \
                     "#{e.message}. #{instructions(plat, asset)}"
      end

      tmp_bin = File.join(dir, ".#{asset}.part")
      tmp_sums = File.join(dir, ".SHA256SUMS.part")
      begin
        http_get("#{tag}/SHA256SUMS", tmp_sums)
        http_get("#{tag}/#{asset}", tmp_bin)
      rescue Error, SystemCallError, SocketError, Timeout::Error => e
        FileUtils.rm_f([tmp_bin, tmp_sums])
        raise Error, "web-download-failed: no se pudo descargar #{asset} " \
                     "desde #{tag} (sin red o el release aún no existe): " \
                     "#{e.message}. #{instructions(plat, asset)}"
      end

      expected = parse_sums(File.read(tmp_sums))[asset]
      unless expected
        FileUtils.rm_f([tmp_bin, tmp_sums])
        raise Error, "web-checksum-missing: SHA256SUMS de v#{SDK_VERSION} no " \
                     "lista #{asset}. #{instructions(plat, asset)}"
      end
      got = Digest::SHA256.file(tmp_bin).hexdigest
      unless got == expected
        FileUtils.rm_f([tmp_bin, tmp_sums])
        raise Error, "web-checksum-mismatch: #{asset} esperado #{expected} y " \
                     "recibido #{got}; NO se ejecuta (descárgalo otra vez del " \
                     "release oficial)"
      end

      FileUtils.chmod(0o755, tmp_bin)
      FileUtils.mv(tmp_sums, sums_file)
      FileUtils.mv(tmp_bin, binary)
      binary
    end
  end
end

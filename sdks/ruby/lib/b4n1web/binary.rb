# frozen_string_literal: true

require "rbconfig"
require_relative "errors"

require_relative "../resolver"

module B4n1Web
  # Resolves the b4n1web binary. Order mirrors the Python/JS/C#/Java SDKs:
  #   1. B4N1WEB_BIN_PATH (explicit override, must exist + be executable)
  #   2. bundled binary shipped inside the gem (lib/b4n1web/bin/*)
  #   well-known user/system locations
  #   4. PATH scan
  module Binary
    PLATFORM_BINARIES = {
      ["linux", "x86_64"]  => "b4n1web-linux-amd64",
      ["linux", "aarch64"] => "b4n1web-linux-arm64",
      ["linux", "i686"]    => "b4n1web-linux-ia32",
      ["darwin", "x86_64"] => "b4n1web-macos-x64",
      ["darwin", "arm64"]  => "b4n1web-macos-arm64",
      ["mingw", "x64"]     => "b4n1web-windows-amd64.exe",
      ["mswin", "x64"]     => "b4n1web-windows-amd64.exe"
    }.freeze

    module_function

    def platform_binary_name
      os = RbConfig::CONFIG["host_os"]
      arch = RbConfig::CONFIG["host_cpu"]
      arch = "x86_64" if arch == "amd64"
      arch = "i686" if arch == "i386"
      plat = case os
             when /linux/ then "linux"
             when /darwin|mac os/ then "darwin"
             when /mingw|cygwin/ then "mingw"
             when /mswin|windows/ then "mswin"
             end
      return nil unless plat
      PLATFORM_BINARIES[[plat, arch]]
    end

    # Returns the absolute path of a runnable b4n1web binary or nil.
    #
    # package_dir es la raíz del paquete y existe para poder probar el caso
    # "no hay motor empaquetado" con un directorio vacío: la gema real siempre
    # trae el suyo en lib/b4n1web/bin.
    # El motor sale de B4N1_WEB_BIN (o el alias B4N1WEB_BIN_PATH) o del asset
    # del release, verificado por SHA-256 y cacheado. Ya no hay bin/ empotrado
    # ni busqueda por rutas del sistema: un motor que nadie verifico no se usa.
    def resolve(package_dir: __dir__)
      B4n1WebResolver.binary_path
    rescue StandardError
      nil
    end

    # Same as resolve but raises loudly (no silent nil).
    def resolve!(**opts)
      resolve(**opts) || raise(BinaryNotFoundError,
                       "b4n1web binary not found. Install it (curl -sL " \
                       "https://raw.githubusercontent.com/B4N1-com/b4n1-web/" \
                       "master/scripts/install.sh | bash) or set B4N1WEB_BIN_PATH.")
    end
  end
end

"""_resolve — localizar el motor ``b4n1-web`` sin empotrarlo (§10m, 2026-12-14).

Contrato único, replicado en los 7 wrappers:

1. ``B4N1_WEB_BIN`` explícito GANA siempre. Si la ruta no existe se falla
   loud: es la puerta offline, no una sugerencia.
2. Caché ``<cache>/b4n1/b4n1-web/<version>/<platform>/<asset>`` junto a su
   ``SHA256SUMS``. Un segundo uso no toca la red, pero SÍ re-verifica el
   SHA-256 local (un caché corrupto no se ejecuta).
3. Primer uso: descarga ``<base>/v<version>/<asset>`` y ``SHA256SUMS`` del
   MISMO tag, verifica el SHA-256 ANTES de ejecutar y cachea.
4. Sin red → error tipado ``audit-download-failed`` que dice el fichero exacto
   a descargar, dónde ponerlo y qué ``B4N1_WEB_BIN`` usar.
5. Plataforma no publicada → ``audit-unsupported-platform`` con la lista.

``B4N1_WEB_CACHE_DIR`` sobreescribe la RAÍZ del caché (como XDG_CACHE_HOME).
``B4N1_WEB_RELEASE_BASE_URL`` sobreescribe la base del release (tests).
"""

from __future__ import annotations

import hashlib
import os
import platform
import sys
import urllib.error
import urllib.request
from pathlib import Path
from typing import Dict, Optional

BIN_ENV = "B4N1_WEB_BIN"
CACHE_ENV = "B4N1_WEB_CACHE_DIR"
BASE_ENV = "B4N1_WEB_RELEASE_BASE_URL"
CRATE = "b4n1-web"
ASSET_PREFIX = "b4n1web"
DEFAULT_BASE = "https://github.com/B4N1-com/b4n1-web/releases/download"
PUBLISHED = (
    "linux-amd64",
    "linux-arm64",
    "linux-ia32",
    "macos-x64",
    "macos-arm64",
    "windows-amd64",
    "windows-ia32",
)


class ResolveError(RuntimeError):
    """Fallo tipado de resolución (el prefijo del mensaje es el código)."""


def platform_key() -> Optional[str]:
    """(so, arquitectura) → plataforma publicada; None si no está soportada."""
    so = sys.platform
    mach = platform.machine().lower()
    arch = {
        "x86_64": "amd64",
        "amd64": "amd64",
        "aarch64": "arm64",
        "arm64": "arm64",
        "i386": "ia32",
        "i686": "ia32",
        "x86": "ia32",
    }.get(mach)
    if arch is None:
        return None
    if so.startswith("linux"):
        return f"linux-{arch}"
    if so == "darwin":
        # macOS publica x64/arm64, nunca "amd64".
        return f"macos-{'arm64' if arch == 'arm64' else 'x64'}"
    if so == "win32":
        return f"windows-{arch}"
    return None


def asset_name(plat: str) -> str:
    """Plataforma → nombre del asset del release (Windows lleva .exe)."""
    return f"{ASSET_PREFIX}-{plat}.exe" if plat.startswith("windows-") else f"{ASSET_PREFIX}-{plat}"


def cache_root() -> Path:
    """Raíz del caché: env > XDG/OS por defecto (nunca dentro del paquete)."""
    override = os.environ.get(CACHE_ENV, "").strip()
    if override:
        return Path(override).expanduser()
    if sys.platform == "win32":
        base = os.environ.get("LOCALAPPDATA") or str(Path.home() / "AppData" / "Local")
    elif sys.platform == "darwin":
        base = str(Path.home() / "Library" / "Caches")
    else:
        base = os.environ.get("XDG_CACHE_HOME") or str(Path.home() / ".cache")
    return Path(base)


def sha256_of(path: Path) -> str:
    h = hashlib.sha256()
    with path.open("rb") as fh:
        for chunk in iter(lambda: fh.read(1 << 20), b""):
            h.update(chunk)
    return h.hexdigest()


def parse_sums(text: str) -> Dict[str, str]:
    """``sha256sum`` format → {nombre: hex}. Líneas raras se ignoran."""
    out: Dict[str, str] = {}
    for line in text.splitlines():
        parts = line.strip().split()
        if len(parts) != 2:
            continue
        digest, name = parts
        out[name.lstrip("*")] = digest.lower()
    return out


def _download(url: str, dest: Path) -> None:
    """Descarga completa a ``dest`` (el llamante verifica antes de instalar)."""
    try:
        with urllib.request.urlopen(url, timeout=60) as resp:
            with dest.open("wb") as fh:
                for chunk in iter(lambda: resp.read(1 << 20), b""):
                    fh.write(chunk)
    except (urllib.error.URLError, OSError) as exc:
        dest.unlink(missing_ok=True)
        raise ResolveError(f"download-error:{exc}") from exc


def _instructions(plat: Optional[str], version: str, asset: str) -> str:
    shown = plat or "<plataforma no publicada>"
    return (
        "descarga el fichero "
        f"{asset} y SHA256SUMS desde v{version} "
        f"({DEFAULT_BASE}/v{version}/), colócalos en "
        f"{cache_root()}/b4n1/{CRATE}/{version}/{shown}/ "
        f"o define {BIN_ENV} con la ruta al binario"
    )


def resolve(version: str) -> str:
    """Devuelve la ruta ejecutable del motor, descargándolo si hace falta."""
    env_bin = os.environ.get(BIN_ENV, "").strip()
    if env_bin:
        path = Path(env_bin).expanduser()
        if path.is_file():
            return str(path)
        raise ResolveError(
            f"web-binary-not-found: {BIN_ENV}={env_bin} no existe "
            "(la variable es la puerta offline y no cae a otra ruta)"
        )

    plat = platform_key()
    if plat is None:
        raise ResolveError(
            "web-unsupported-platform: " + platform.platform()
            + " no está publicada; plataformas del release: " + ", ".join(PUBLISHED)
        )

    asset = asset_name(plat)
    target_dir = cache_root() / "b4n1" / CRATE / version / plat
    binary = target_dir / asset
    sums_file = target_dir / "SHA256SUMS"

    if binary.is_file() and sums_file.is_file():
        sums = parse_sums(sums_file.read_text(encoding="utf-8", errors="replace"))
        expected = sums.get(asset)
        if expected and sha256_of(binary) == expected:
            return str(binary)
        # Caché corrupto o sin huella: se descarta y se vuelve a descargar.
        binary.unlink(missing_ok=True)

    base = os.environ.get(BASE_ENV, DEFAULT_BASE).rstrip("/")
    tag = f"{base}/v{version}"
    try:
        target_dir.mkdir(parents=True, exist_ok=True)
    except OSError as exc:
        raise ResolveError(
            f"web-download-failed: no se pudo crear el caché {target_dir}: {exc}. "
            + _instructions(plat, version, asset)
        ) from exc

    tmp_bin = target_dir / f".{asset}.part"
    tmp_sums = target_dir / ".SHA256SUMS.part"
    try:
        _download(f"{tag}/SHA256SUMS", tmp_sums)
        _download(f"{tag}/{asset}", tmp_bin)
    except ResolveError:
        raise ResolveError(
            f"web-download-failed: no se pudo descargar {asset} desde {tag} "
            "(sin red o el release aún no existe). " + _instructions(plat, version, asset)
        )

    sums = parse_sums(tmp_sums.read_text(encoding="utf-8", errors="replace"))
    expected = sums.get(asset)
    if not expected:
        tmp_bin.unlink(missing_ok=True)
        tmp_sums.unlink(missing_ok=True)
        raise ResolveError(
            f"web-checksum-missing: SHA256SUMS de v{version} no lista {asset}. "
            + _instructions(plat, version, asset)
        )
    got = sha256_of(tmp_bin)
    if got != expected:
        tmp_bin.unlink(missing_ok=True)
        tmp_sums.unlink(missing_ok=True)
        raise ResolveError(
            "web-checksum-mismatch: "
            f"{asset} esperado {expected} y recibido {got}; NO se ejecuta "
            "(descárgalo otra vez del release oficial)"
        )

    os.chmod(tmp_bin, 0o755)
    tmp_sums.replace(sums_file)
    tmp_bin.replace(binary)
    return str(binary)

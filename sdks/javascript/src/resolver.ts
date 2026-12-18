/**
 * resolver.ts — de donde sale el motor cuando el paquete NO lo lleva dentro.
 *
 * El paquete publicado es el SDK: `b4n1web` viaja como asset del release
 * `v<version>` del crate, se verifica por SHA-256 contra el SHA256SUMS del
 * MISMO tag y se cachea. `npm install` nunca depende de la red; el motor se
 * resuelve al primer uso.
 *
 * Contrato: `B4N1_WEB_BIN` (o el alias viejo `B4N1WEB_BIN_PATH`) gana SIEMPRE
 * (puerta offline), luego caché verificado, y solo entonces descarga. Errores
 * tipados: web-unsupported-platform, web-download-failed, web-checksum-mismatch,
 * web-binary-not-found.
 */
import * as crypto from 'crypto';
import * as fs from 'fs';
import * as os from 'os';
import * as path from 'path';
import { execFileSync } from 'child_process';

const CRATE = 'b4n1-web';
const ASSET_PREFIX = 'b4n1web';
const BIN_ENV = 'B4N1_WEB_BIN';
const LEGACY_ENV = 'B4N1WEB_BIN_PATH';
const CACHE_ENV = 'B4N1_WEB_CACHE_DIR';
const BASE_ENV = 'B4N1_WEB_RELEASE_BASE_URL';
const DEFAULT_BASE = 'https://github.com/B4N1-com/b4n1-web/releases/download';
const PUBLISHED = [
  'linux-amd64', 'linux-arm64', 'linux-ia32',
  'macos-x64', 'macos-arm64',
  'windows-amd64', 'windows-ia32',
];

export class ResolveError extends Error {
  public readonly code: string;

  constructor(code: string, message: string) {
    super(`${code}: ${message}`);
    this.code = code;
  }
}

export function version(): string {
  if (process.env.B4N1_WEB_VERSION) return process.env.B4N1_WEB_VERSION;
  // package.json vive en la raiz del SDK; en dist/ hay un nivel mas
  const candidates = [path.join(__dirname, '..', 'package.json'), path.join(__dirname, '..', '..', 'package.json')];
  for (const c of candidates) {
    try {
      return JSON.parse(fs.readFileSync(c, 'utf8')).version as string;
    } catch {
      /* sigue */
    }
  }
  return '0.0.0';
}

export function platformKey(): string | null {
  const arch = ({ x64: 'amd64', arm64: 'arm64', ia32: 'ia32' } as Record<string, string>)[os.arch()];
  const plat = ({ linux: 'linux', darwin: 'macos', win32: 'windows' } as Record<string, string>)[os.platform()];
  if (!arch || !plat) return null;
  const key = `${plat}-${arch}`;
  return PUBLISHED.includes(key) ? key : null;
}

export function assetName(plat: string): string {
  return plat.startsWith('windows-') ? `${ASSET_PREFIX}-${plat}.exe` : `${ASSET_PREFIX}-${plat}`;
}

export function cacheRoot(): string {
  const override = (process.env[CACHE_ENV] || '').trim();
  if (override) return override;
  const base = process.env.XDG_CACHE_HOME || path.join(os.homedir(), '.cache');
  return path.join(base, 'b4n1', CRATE, version());
}

function sha256(file: string): string {
  return crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex');
}

function readSums(text: string, asset: string): string | null {
  for (const line of text.split(/\r?\n/)) {
    const m = /^([a-f0-9]{64})\s+\*?(.+)$/.exec(line.trim());
    if (m && path.basename(m[2]) === asset) return m[1];
  }
  return null;
}

async function download(url: string, dest: string): Promise<void> {
  const res = await fetch(url, { redirect: 'follow' });
  if (!res.ok) throw new Error(`HTTP ${res.status}`);
  fs.writeFileSync(dest, Buffer.from(await res.arrayBuffer()));
}

/** Ruta del motor; resuelve con error tipado (asincrona). */
export async function resolveAsync(): Promise<string> {
  const explicit = (process.env[BIN_ENV] || process.env[LEGACY_ENV] || '').trim();
  if (explicit) {
    if (!fs.existsSync(explicit)) {
      throw new ResolveError('web-binary-not-found', `${BIN_ENV}=${explicit} no existe (es la puerta offline)`);
    }
    return explicit;
  }

  const plat = platformKey();
  if (!plat) {
    throw new ResolveError(
      'web-unsupported-platform',
      `${os.platform()}/${os.arch()} fuera de la matriz (${PUBLISHED.join(' ')})`,
    );
  }

  const asset = assetName(plat);
  const dir = path.join(cacheRoot(), plat);
  const file = path.join(dir, asset);
  const sums = path.join(dir, 'SHA256SUMS');
  const base = (process.env[BASE_ENV] || DEFAULT_BASE).replace(/\/$/, '');
  const v = version();

  if (fs.existsSync(file) && fs.existsSync(sums)) {
    const want = readSums(fs.readFileSync(sums, 'utf8'), asset);
    if (want && want === sha256(file)) return file; // cache fiel: sin red
  }

  fs.mkdirSync(dir, { recursive: true });
  try {
    await download(`${base}/v${v}/${asset}`, file);
    await download(`${base}/v${v}/SHA256SUMS`, sums);
  } catch (e) {
    throw new ResolveError(
      'web-download-failed',
      `no se pudo descargar ${asset} desde ${base}/v${v} (${(e as Error).message}). ` +
        `pon ${asset} y SHA256SUMS en ${dir} o define ${BIN_ENV}`,
    );
  }

  const want = readSums(fs.readFileSync(sums, 'utf8'), asset);
  const got = sha256(file);
  if (!want || want !== got) {
    try { fs.unlinkSync(file); } catch { /* el error que importa es el de abajo */ }
    throw new ResolveError('web-checksum-mismatch', `${asset} esperado ${want || '<sin linea>'} y recibido ${got}; NO se ejecuta`);
  }
  fs.chmodSync(file, 0o755);
  return file;
}

/**
 * Ruta del motor (sincrona): el SDK resuelve en linea, asi que la descarga
 * corre en un hijo que ejecuta resolveAsync() sobre este mismo modulo ya
 * compilado y devuelve la ruta; si falla, el mensaje tipado viaja por stderr.
 */
export function resolveSync(): string {
  const self = path.join(__dirname, 'resolver.js');
  const script =
    `require(${JSON.stringify(self)}).resolveAsync()` +
    `.then((p) => process.stdout.write(p))` +
    `.catch((e) => { process.stderr.write(String(e && e.message ? e.message : e)); process.exit(1); });`;
  try {
    return execFileSync(process.execPath, ['-e', script], { encoding: 'utf8' }).trim();
  } catch (e) {
    const anyErr = e as { stderr?: string; message?: string };
    throw new Error(String(anyErr.stderr || anyErr.message || e).trim());
  }
}

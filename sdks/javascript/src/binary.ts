import * as os from 'os';
import * as fs from 'fs';
import * as path from 'path';
import { execSync } from 'child_process';
import { resolveSync } from './resolver';

const PLATFORM_BINARIES: Record<string, string> = {
  'linux-x64': 'b4n1web-linux-amd64',
  'linux-arm64': 'b4n1web-linux-arm64',
  'linux-ia32': 'b4n1web-linux-ia32',
  'darwin-x64': 'b4n1web-macos-x64',
  'darwin-arm64': 'b4n1web-macos-arm64',
  'win32-x64': 'b4n1web-windows-amd64.exe',
};

function getPlatformBinaryName(): string | null {
  const plat = os.platform();
  const arch = os.arch();
  return PLATFORM_BINARIES[`${plat}-${arch}`] ?? null;
}

export function getB4n1webBinary(): string | null {
  // El paquete es el SDK, no el motor: sale de B4N1_WEB_BIN (puerta offline) o
  // del asset del release, verificado por SHA-256 y cacheado. Sin bin/
  // empotrado y sin adivinar por rutas de PATH.
  try {
    return resolveSync();
  } catch {
    return null;
  }
}

export function getB4n1webVersion(): string | null {
  const binaryPath = getB4n1webBinary();
  if (!binaryPath) {
    return null;
  }
  try {
    const version = execSync(`${binaryPath} --version`, { timeout: 5000 }).toString().trim();
    const parts = version.split(' ');
    if (parts.length >= 2 && parts[0] === 'b4n1web') {
      return parts[1];
    }
    return null;
  } catch {
    return null;
  }
}

const SDK_VERSION = '0.16.10';

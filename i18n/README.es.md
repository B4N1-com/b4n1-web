<div align="center">

<img src="../b4n1web_presentation.png" alt="B4n1Web" width="100%">

# 🌐 B4n1Web: motor de navegador agente

[English](../README.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português (BR)](README.pt-BR.md) · [Русский](README.ru.md) · [العربية](README.ar.md) · [हिन्दी](README.hi.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [中文](README.zh-CN.md)

**Navegador ultraligero y sin cabeza para agentes de IA.**

[![License](https://img.shields.io/badge/license-BUSL--1.1-blue.svg)](../LICENSE)
[![PyPI](https://img.shields.io/pypi/v/b4n1-web.svg)](https://pypi.org/project/b4n1-web/)
[![PyPI downloads](https://img.shields.io/pypi/dm/b4n1-web.svg)](https://pypi.org/project/b4n1-web/)
[![Pepy downloads](https://img.shields.io/pepy/dt/b4n1-web.svg)](https://pepy.tech/project/b4n1-web)
[![npm](https://img.shields.io/npm/v/b4n1-web.svg)](https://www.npmjs.com/package/b4n1-web)
[![npm downloads](https://img.shields.io/npm/dm/b4n1-web.svg)](https://www.npmjs.com/package/b4n1-web)
[![NuGet](https://img.shields.io/nuget/v/B4n1Web.svg)](https://www.nuget.org/packages/B4n1Web)
[![NuGet downloads](https://img.shields.io/nuget/dt/B4n1Web.svg)](https://www.nuget.org/packages/B4n1Web)
[![RubyGems](https://img.shields.io/gem/v/b4n1-web.svg)](https://rubygems.org/gems/b4n1-web)
[![Packagist](https://img.shields.io/packagist/v/b4n1/b4n1-web.svg)](https://packagist.org/packages/b4n1/b4n1-web)
[![Go Reference](https://pkg.go.dev/badge/github.com/B4N1-com/b4n1-web/sdks/go.svg)](https://pkg.go.dev/github.com/B4N1-com/b4n1-web/sdks/go)

> **📖 Manual completo — [b4n1-com.github.io/b4n1-web](https://b4n1-com.github.io/b4n1-web/)**

Binario autónomo único · SDK de 7 idiomas · 35 MCP herramientas.
Navegue por URL, extraiga contenido estructurado (rebajas, enlaces, capturas de pantalla) y cree flujos de trabajo de agentes autónomos.

📖 **Documentación completa**: https://B4N1-com.github.io/b4n1-web/book/

</div>

---

## 🌍 Idiomas / Idiomas / 语言

| ​ | ​ | ​ | ​ | ​ | ​ |
|--|--|--|--|--|--|
| 🇬🇧 [inglés](../README.md) | 🇪🇸 [Español](README.es.md) | 🇫🇷 [Francés](README.fr.md) | 🇩🇪 [alemán](README.de.md) | 🇵🇹 [Portugués](README.pt-BR.md) | 🇮🇹 [Italiano](README.it.md) |
| 🇨🇳 [简体中文](README.zh-CN.md) | 🇯🇵 [日本語]](README.ja.md) | 🇰🇷 [한국어](README.ko.md) | 🇷🇺 [Русский](README.ru.md) | 🇸🇦 [العربية](README.ar.md) | 🇮🇳 [हिन्दी](README.hi.md) |

---

## 🖥 Soporte de plataforma

7 binarios precompilados: funciona en todas partes:

| Plataforma | Arquitecturas | Binario |
|----------|---------------|--------|
| **Linux** | x86_64, aarch64, i686 | estático (sin bibliotecas del sistema) |
| **macOS** | x86_64, arm64 | uno por arquitectura |
| **Windows** | x86_64, x86 | nativo |

Windows ARM64 no tiene local SDK en el host de compilación, por lo que no se envía
(`win-arm64` necesitaría un verdadero Windows Cadena de herramientas ARM, no una suposición cruzada).

## Instalar

```bash
# Install the binary
curl -sL https://raw.githubusercontent.com/B4N1-com/b4n1-web/master/scripts/install.sh | bash

# Or use your preferred package manager
pip install b4n1-web
npm install b4n1-web
dotnet add package B4n1Web
gem install b4n1-web
composer require b4n1/b4n1-web
go get github.com/B4N1-com/b4n1-web/sdks/go
```

## Inicio rápido

```python
from b4n1web import AgentBrowser

browser = AgentBrowser()
page = browser.goto("https://example.com")
print(page.markdown)
browser.close()
```

### MCP Servidor

```bash
# stdio mode (default)
b4n1web mcp
npx b4n1-web mcp
uvx b4n1-web mcp
```

## SDK Matriz

| Idioma | Paquete | Versión | Binario |
|----------|---------|---------|--------|
| Python | `b4n1-web` | 0.16.10 | solucionador (GitHub lanzamiento/env/sistema/RUTA) |
| TypeScript/JavaScript | `b4n1-web` | 0.16.10 | solucionador (GitHub lanzamiento/env/sistema/RUTA) |
| Java | `com.b4n1:b4n1-web` | 0.16.10 | solucionador (GitHub lanzamiento/env/sistema/RUTA) |
| C# (.NET) | `B4n1Web` | 0.16.10 | solucionador (GitHub lanzamiento/env/sistema/RUTA) |
| Ruby | `b4n1-web` | 0.16.10 | Resolución (entorno/sistema/RUTA) |
| PHP | `b4n1/b4n1-web` | 0.16.10 | Resolución (entorno/sistema/RUTA) |
| Go | `b4n1-web/sdks/go` | 0.16.10 | Resolución (entorno/sistema/RUTA) |

### Paridad de capacidad

Cada método cada SDK expone se prueba (ver cobertura). La superficie difiere por
diseño: Python además envía un completo MCP cliente (`b4n1web.mcp`), por lo que
cubre toda la superficie de la herramienta; js/Go/Ruby/Java/PHP/C# envolver el CLI binario
(flujos centrales). Las celdas a continuación se miden entre sí. SDKla fuente real
(b4n1-web 0.16.10), no aspiracional: redondeo explícito — `✓` implementado ·
`·` no implementado · `mcp` disponible a través del paquete MCP servidor.

| Capacidad | Python | JS/TS | Go | Ruby | Java | PHP | C# |
|---|:--:|:--:|:--:|:--:|:--:|:--:|:--:|
| goto (light/js/render) + captura de pantalla de la página | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| esperar (`--wait-for` /esperarSelector) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| haga clic / escriba texto | ✓ | ✓ | ✓ | ✓ | · | · | · |
| enlaces (Página) + buscar-enlaces-por-texto | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| getLinks (navegador) / búsqueda única | mcp | ✓ | ✓ | · | · | · | · |
| evaluar (ejecución JS) | ✓ | · | · | · | ✓ | ✓ | ✓ |
| ventana gráfica / agente de usuario / emular dispositivo | ✓ | ✓ | · | · | · | · | · |
| subir/descargar/marcos/cookies | ✓ | · | · | · | · | · | · |
| consulta de versión binaria (paquete == SDK) | ✓ | ✓ | ✓ | ✓ | · | · | · |

Paridad total = uno SDK cliente por MCP (JS/CS/Java) — rastreadas como tareas;
el Ruby/PHP/Go brechas de interacción (hacer clic/escribir, emulación de dispositivo,
transferencia de archivos, cookies/frames) son sus propias tareas de paridad.

## Modos de navegador

| Modo | Descripción | RAM | Puesta en marcha |
|------|-------------|-----|---------|
| Luz | HTTP buscar + análisis HTML | ~15 MB | Instante |
| js | Luz + JavaScript extracción | ~15 MB | Instante |
| Prestar | Lleno Chromium + capturas de pantalla | ~100MB | ~2s |

## Características

- **35 MCP herramientas** para la integración de agentes de IA
- **SDK de 7 idiomas** (Python, TypeScript/JavaScript, Ruby, Go, Java, PHP, C#)
- **Binario autónomo** ~12 MB, sin dependencias
- **Completamente estático**: funciona en cualquier Linux, no se requieren bibliotecas del sistema
- **Tres modos**: Light (instantáneo), JS (scripts), Render (Chromium)
- **Escudo de seguridad**: filtrado de dominios, navegación segura
- **Interceptación de red**: bloquear recursos, simular respuestas
- **MCP Servidor**: transporte stdio, no se necesita puerto
- **Extracción de enlaces**: get_links SDK herramientas + getLinks() en cada MCP (búsqueda única sin una instancia de navegador)
- **--marca de licencias**: imprime la licencia incluida + avisos de terceros, no se requiere clave

## Documentación

- [📖 Documentación completa](https://B4N1-com.github.io/b4n1-web/book/) — mdLibro
- [MCP Herramientas](https://mcp.so/server/b4n1web/B4N1-com) — MCP registro

## Campo de golf

- Sitio web: https://b4n1.com
- GitHub: https://github.com/B4N1-com/b4n1-web
- PyPI: https://pypi.org/project/b4n1-web
- npm: https://www.npmjs.com/package/b4n1-web
- NuGet: https://www.nuget.org/packages/B4n1Web
- Maven Central: https://central.sonatype.com/artifact/com.b4n1/b4n1-web

## Términos comerciales y de licencia

- **Código fuente original**: 100% propietario y de código cerrado (**Todos los derechos reservados** por Bani Montoya).
- **Binarios y SDK Herramientas**: Provistas bajo la **Licencia Business Source 1.1 (BUSL-1.1)**.
  - **Nivel gratuito**: 100% gratis para desarrollo, evaluación, pruebas, proyectos personales y startups con ingresos brutos anuales **< $100,000 USD**.
  - **Licencia empresarial B2B obligatoria**: requerida para agencias gubernamentales, proyectos de licitación pública y empresas con ingresos brutos anuales **>= $100,000 USD**.

Para consultas sobre licencias Enterprise B2B, visite https://b4n1.com/licensing o correo electrónico `b4n1@b4n1.com`.


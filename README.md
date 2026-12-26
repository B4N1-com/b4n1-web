<div align="center">

<img src="b4n1web_presentation.png" alt="B4n1Web" width="100%">

# 🌐 B4n1Web — Agentic Browser Engine

[English](README.md) · [Español](i18n/README.es.md) · [Deutsch](i18n/README.de.md) · [Français](i18n/README.fr.md) · [Italiano](i18n/README.it.md) · [Português (BR)](i18n/README.pt-BR.md) · [Русский](i18n/README.ru.md) · [العربية](i18n/README.ar.md) · [हिन्दी](i18n/README.hi.md) · [日本語](i18n/README.ja.md) · [한국어](i18n/README.ko.md) · [中文](i18n/README.zh-CN.md)

**Ultra-lightweight headless browser for AI agents.**

[![License](https://img.shields.io/badge/license-BUSL--1.1-blue.svg)](LICENSE)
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

> **📖 Full manual — [b4n1-com.github.io/b4n1-web](https://b4n1-com.github.io/b4n1-web/)**

Single self-contained binary · 7 language SDKs · 35 MCP tools.
Navigate URLs, extract structured content (markdown, links, screenshots), and build autonomous agent workflows.

📖 **Full documentation**: https://B4N1-com.github.io/b4n1-web/book/

</div>

---

## 🌍 Languages / Idiomas / 语言

|  |  |  |  |  |  |
|--|--|--|--|--|--|
| 🇬🇧 [English](README.md) | 🇪🇸 [Español](i18n/README.es.md) | 🇫🇷 [Français](i18n/README.fr.md) | 🇩🇪 [Deutsch](i18n/README.de.md) | 🇵🇹 [Português](i18n/README.pt-BR.md) | 🇮🇹 [Italiano](i18n/README.it.md) |
| 🇨🇳 [简体中文](i18n/README.zh-CN.md) | 🇯🇵 [日本語](i18n/README.ja.md) | 🇰🇷 [한국어](i18n/README.ko.md) | 🇷🇺 [Русский](i18n/README.ru.md) | 🇸🇦 [العربية](i18n/README.ar.md) | 🇮🇳 [हिन्दी](i18n/README.hi.md) |

---

## 🖥 Platform Support

6 pre-compiled binaries — works everywhere:

| Platform | Architectures | Binary |
|----------|---------------|--------|
| **Linux** | x86_64, aarch64, i686 | static (no system libraries) |
| **macOS** | x86_64, arm64 | one per architecture |
| **Windows** | x86_64 | native |

Windows ARM64 has no local SDK on the build host, so it is not shipped
(`win-arm64` would need a real Windows ARM toolchain, not a cross guess).

## Install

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

## Quick Start

```python
from b4n1web import AgentBrowser

browser = AgentBrowser()
page = browser.goto("https://example.com")
print(page.markdown)
browser.close()
```

### MCP Server

```bash
# stdio mode (default)
b4n1web mcp
npx b4n1-web mcp
uvx b4n1-web mcp
```

## SDK Matrix

| Language | Package | Version | Binary |
|----------|---------|---------|--------|
| Python | `b4n1-web` | 0.16.10 | Resolver (GitHub release / env / system / PATH) |
| JavaScript/TypeScript | `b4n1-web` | 0.16.10 | Resolver (GitHub release / env / system / PATH) |
| Java | `com.b4n1:b4n1-web` | 0.16.10 | Resolver (GitHub release / env / system / PATH) |
| C# (.NET) | `B4n1Web` | 0.16.10 | Resolver (GitHub release / env / system / PATH) |
| Ruby | `b4n1-web` | 0.16.10 | Resolver (env/system/PATH) |
| PHP | `b4n1/b4n1-web` | 0.16.10 | Resolver (env/system/PATH) |
| Go | `b4n1-web/sdks/go` | 0.16.10 | Resolver (env/system/PATH) |

### Capability parity

Every method each SDK exposes is tested (see coverage). Surface differs by
design: Python additionally ships a full MCP client (`b4n1web.mcp`), so it
covers the whole tool surface; JS/C#/Java/Ruby/PHP/Go wrap the CLI binary
(core flows). Cells below are measured against each SDK's actual source
(b4n1-web 0.16.10), not aspirational: explicit rounding — `✓` implemented ·
`·` not implemented · `mcp` available through the bundled MCP server.

| Capability | Python | JS/TS | C# | Java | Ruby | PHP | Go |
|---|:--:|:--:|:--:|:--:|:--:|:--:|:--:|
| goto (light / js / render) + page screenshot | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| wait (`--wait-for` / waitForSelector) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| click / typeText | ✓ | ✓ | ✓ | ✓ | · | · | · |
| links (Page) + find-links-by-text | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| getLinks (browser) / one-shot fetch | mcp | ✓ | ✓ | · | · | · | · |
| evaluate (JS execution) | ✓ | · | · | · | ✓ | ✓ | ✓ |
| viewport / user-agent / emulate-device | ✓ | ✓ | · | · | · | · | · |
| upload / download / frames / cookies | ✓ | · | · | · | · | · | · |
| binary version query (bundle == SDK) | ✓ | ✓ | ✓ | ✓ | · | · | · |

Full parity = one MCP client per SDK (JS/CS/Java) — tracked as tasks;
the Ruby/PHP/Go interaction gaps (click/type, device emulation,
file transfer, cookies/frames) are their own parity tasks.

## Browser Modes

| Mode | Description | RAM | Startup |
|------|-------------|-----|---------|
| Light | HTTP fetch + HTML parsing | ~15MB | Instant |
| JS | Light + JavaScript extraction | ~15MB | Instant |
| Render | Full Chromium + screenshots | ~100MB | ~2s |

## Features

- **35 MCP tools** for AI agent integration
- **7 language SDKs** (Python, JavaScript/TypeScript, Java, C#, Ruby, PHP, Go)
- **Self-contained binary** ~12MB, no dependencies
- **Fully static** — works on any Linux, no system libraries required
- **Three modes**: Light (instant), JS (scripts), Render (Chromium)
- **Security shield**: domain filtering, safe browsing
- **Network interception**: block resources, mock responses
- **MCP Server**: stdio transport, no port needed
- **Link extraction**: get_links MCP tools + getLinks() in every SDK (one-shot fetch without a browser instance)
- **--licenses flag**: prints the bundled license + third-party notices, no key required

## Documentation

- [📖 Full documentation](https://B4N1-com.github.io/b4n1-web/book/) — mdBook
- [Agent Reference](docs/AGENTS.md) — AI agent integration
- [MCP Tools](https://mcp.so/server/b4n1web/B4N1-com) — MCP registry

## Links

- Website: https://b4n1.com
- GitHub: https://github.com/B4N1-com/b4n1-web
- PyPI: https://pypi.org/project/b4n1-web
- npm: https://www.npmjs.com/package/b4n1-web
- NuGet: https://www.nuget.org/packages/B4n1Web
- Maven Central: https://central.sonatype.com/artifact/com.b4n1/b4n1-web

## License & Commercial Terms

- **Original Source Code**: 100% Proprietary and Closed Source (**All Rights Reserved** by Bani Montoya).
- **Binaries & SDK Tools**: Provided under the **Business Source License 1.1 (BUSL-1.1)**.
  - **Free Tier**: 100% free for development, evaluation, testing, personal projects, and startups with gross annual revenue **< $100,000 USD**.
  - **Mandatory Enterprise B2B License**: Required for government agencies, public bidding projects, and enterprises with gross annual revenue **>= $100,000 USD**.

For Enterprise B2B licensing inquiries, visit https://b4n1.com/licensing or email `b4n1@b4n1.com`.


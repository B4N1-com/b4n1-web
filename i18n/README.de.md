<div align="center">

<img src="../b4n1web_presentation.png" alt="B4n1Web" width="100%">

# 🌐 B4n1Web – Agentische Browser-Engine

[English](../README.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português (BR)](README.pt-BR.md) · [Русский](README.ru.md) · [العربية](README.ar.md) · [हिन्दी](README.hi.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [中文](README.zh-CN.md)

**Ultraleichter Headless-Browser für KI-Agenten.**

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

> **📖 Vollständiges Handbuch — [b4n1-com.github.io/b4n1-web](https://b4n1-com.github.io/b4n1-web/)**

Einzelne eigenständige Binärdatei · 7 Sprach-SDKs · 35 MCP Werkzeuge.
Navigieren Sie durch URLs, extrahieren Sie strukturierte Inhalte (Markdown, Links, Screenshots) und erstellen Sie autonome Agenten-Workflows.

📖 **Vollständige Dokumentation**: https://B4N1-com.github.io/b4n1-web/book/

</div>

---

## 🌍 Sprachen / Redewendungen / 语言

| ​ | ​ | ​ | ​ | ​ | ​ |
|--|--|--|--|--|--|
| 🇬🇧 [Englisch](../README.md) | 🇪🇸 [Español](README.es.md) | 🇫🇷 [Français](README.fr.md) | 🇩🇪 [Deutsch](README.de.md) | 🇵🇹 [Português](README.pt-BR.md) | 🇮🇹 [Italienisch](README.it.md) |
| 🇨🇳 [简体中文](README.zh-CN.md) | 🇯🇵 [日本語](README.ja.md) | 🇰🇷 [한국어](README.ko.md) | 🇷🇺 [Russisch](README.ru.md) | 🇸🇦 [العربية](README.ar.md) | 🇮🇳 [हिन्दी](README.hi.md) |

---

## 🖥 Plattformunterstützung

7 vorkompilierte Binärdateien – funktioniert überall:

| Plattform | Architekturen | Binär |
|----------|---------------|--------|
| **Linux** | x86_64, aarch64, i686 | statisch (keine Systembibliotheken) |
| **macOS** | x86_64, arm64 | eine pro Architektur |
| **Windows** | x86_64, x86 | einheimisch |

Windows ARM64 hat kein lokales SDK auf dem Build-Host, daher wird es nicht versendet
(`win-arm64` bräuchte ein echtes Windows ARM-Toolchain, keine Vermutung).

## Installieren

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

## Schnellstart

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

| Sprache | Paket | Version | Binär |
|----------|---------|---------|--------|
| Python | `b4n1-web` | 0.16.10 | Resolver (GitHub release / env / system / PATH) |
| TypeScript/JavaScript | `b4n1-web` | 0.16.10 | Resolver (GitHub release / env / system / PATH) |
| Java | `com.b4n1:b4n1-web` | 0.16.10 | Resolver (GitHub release / env / system / PATH) |
| C# (.NET) | `B4n1Web` | 0.16.10 | Resolver (GitHub release / env / system / PATH) |
| Ruby | `b4n1-web` | 0.16.10 | Resolver (env/system/PATH) |
| PHP | `b4n1/b4n1-web` | 0.16.10 | Resolver (env/system/PATH) |
| Go | `b4n1-web/sdks/go` | 0.16.10 | Resolver (env/system/PATH) |

### Fähigkeitsparität

Jede Methode SDK wird getestet (siehe Abdeckung). Oberfläche unterscheidet sich um
Design: Python Zusätzlich wird eine volle Lieferung geliefert MCP Kunde (`b4n1web.mcp`), also
deckt die gesamte Werkzeugoberfläche ab; JS/Go/Ruby/Java/PHP/C# wickeln Sie die CLI binär
(Kernströme). Die folgenden Zellen werden gegeneinander gemessen SDKist die eigentliche Quelle
(b4n1-web 0,16,10), nicht angestrebt: explizite Rundung – `✓` umgesetzt ·
`·` nicht implementiert · `mcp` erhältlich im Bundle MCP Server.

| Fähigkeit | Python | JS/TS | Go | Ruby | Java | PHP | C# |
|---|:--:|:--:|:--:|:--:|:--:|:--:|:--:|
| gehe zu (light / js / render) + Seiten-Screenshot | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| Warten (`--wait-for` /waitForSelector) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| Klicken/Text eingeben | ✓ | ✓ | ✓ | ✓ | · | · | · |
| Links (Seite) + Links nach Text suchen | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| getLinks (Browser) / One-Shot-Abruf | mcp | ✓ | ✓ | · | · | · | · |
| auswerten (JS-Ausführung) | ✓ | · | · | · | ✓ | ✓ | ✓ |
| Ansichtsfenster / Benutzeragent / Gerät emulieren | ✓ | ✓ | · | · | · | · | · |
| Hochladen / Herunterladen / Frames / Cookies | ✓ | · | · | · | · | · | · |
| Binärversionsabfrage (Bundle == SDK) | ✓ | ✓ | ✓ | ✓ | · | · | · |

Volle Parität = eins SDK Kunde pro MCP (JS/CS/Java) – als Aufgaben verfolgt;
Die Ruby/PHP/Go Interaktionslücken (Klick/Typ, Geräteemulation,
Dateiübertragung, Cookies/Frames) sind eigene Paritätsaufgaben.

## Browsermodi

| Modus | Beschreibung | RAM | Start-up |
|------|-------------|-----|---------|
| Licht | HTTP Abrufen + HTML-Analyse | ~15 MB | Sofort |
| JS | Licht + JavaScript Extraktion | ~15 MB | Sofort |
| Machen | Voll Chromium + Screenshots | ~100 MB | ~2s |

## Merkmale

- **35 MCP Tools** für die KI-Agent-Integration
- **7 Sprach-SDKs** (Python, TypeScript/JavaScript, Ruby, Go, Java, PHP, C#)
- **Eigenständige Binärdatei** ~12 MB, keine Abhängigkeiten
- **Vollständig statisch** – funktioniert auf jedem Linux, keine Systembibliotheken erforderlich
- **Drei Modi**: Light (sofort), JS (Skripte), Render (Chromium)
- **Sicherheitsschild**: Domänenfilterung, sicheres Surfen
- **Netzwerkabfangen**: Ressourcen blockieren, Antworten vortäuschen
- **MCP Server**: stdio-Transport, kein Port erforderlich
- **Link-Extraktion**: get_links SDK tools + getLinks() in jedem MCP (One-Shot-Abruf ohne Browserinstanz)
- **--licenses Flag**: druckt die gebündelte Lizenz + Hinweise von Drittanbietern, kein Schlüssel erforderlich

## Dokumentation

- [📖 Vollständige Dokumentation](https://B4N1-com.github.io/b4n1-web/book/) – mdBook
- [MCP Werkzeuge](https://mcp.so/server/b4n1web/B4N1-com) — MCP Registrierung

## Links

- Website: https://b4n1.com
- GitHub: https://github.com/B4N1-com/b4n1-web
- PyPI: https://pypi.org/project/b4n1-web
- npm: https://www.npmjs.com/package/b4n1-web
- NuGet: https://www.nuget.org/packages/B4n1Web
- Maven Zentral: https://central.sonatype.com/artifact/com.b4n1/b4n1-web

## Lizenz- und Geschäftsbedingungen

- **Original-Quellcode**: 100 % proprietäre und geschlossene Quelle (**Alle Rechte vorbehalten** von Bani Montoya).
- **Binärdateien & SDK Tools**: Bereitgestellt unter der **Business Source License 1.1 (BUSL-1.1)**.
  - **Kostenloses Kontingent**: 100 % kostenlos für Entwicklung, Evaluierung, Tests, persönliche Projekte und Startups mit einem Bruttojahresumsatz **< 100.000 USD**.
  - **Obligatorische Unternehmens-B2B-Lizenz**: Erforderlich für Regierungsbehörden, öffentliche Ausschreibungsprojekte und Unternehmen mit einem Bruttojahresumsatz **>= 100.000 USD**.

Für Anfragen zu Unternehmens-B2B-Lizenzen besuchen Sie bitte https://b4n1.com/licensing oder E-Mail `b4n1@b4n1.com`.


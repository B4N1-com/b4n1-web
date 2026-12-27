<div align="center">

<img src="../b4n1web_presentation.png" alt="B4n1Web" width="100%">

# 🌐 B4n1Web: motore del browser agente

[English](../README.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português (BR)](README.pt-BR.md) · [Русский](README.ru.md) · [العربية](README.ar.md) · [हिन्दी](README.hi.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [中文](README.zh-CN.md)

**Browser headless ultraleggero per agenti IA.**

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

> **📖 Manuale completo — [b4n1-com.github.io/b4n1-web](https://b4n1-com.github.io/b4n1-web/)**

Singolo binario autonomo · 7 SDK per lingue · 35 MCP utensili.
Esplora gli URL, estrai contenuti strutturati (markdown, collegamenti, screenshot) e crea flussi di lavoro per agenti autonomi.

📖 **Documentazione completa**: https://B4N1-com.github.io/b4n1-web/book/

</div>

---

## 🌍 Lingue / Idiomi / 语言

| ​ | ​ | ​ | ​ | ​ | ​ |
|--|--|--|--|--|--|
| 🇬🇧 [Inglese](../README.md) | 🇪🇸 [Spagnolo](README.es.md) | 🇫🇷 [Français](README.fr.md) | 🇩🇪 [Deutsch](README.de.md) | 🇵🇹 [Português](README.pt-BR.md) | 🇮🇹 [Italiano](README.it.md) |
| 🇨🇳 [简体中文](README.zh-CN.md) | 🇯🇵 [日本語](README.ja.md) | 🇰🇷 [한국어](README.ko.md) | 🇷🇺 [Русский](README.ru.md) | 🇸🇦 [العربية](README.ar.md) | 🇮🇳 [हिन्दी](README.hi.md) |

---

## 🖥 Supporto piattaforma

7 binari precompilati: funzionano ovunque:

| Piattaforma | Architetture | Binario |
|----------|---------------|--------|
| **Linux** | x86_64, aarch64, i686 | statico (nessuna libreria di sistema) |
| **macOS** | x86_64, arm64 | uno per architettura |
| **Windows** | x86_64, x86 | nativo |

Windows ARM64 non ha locale SDK sull'host di compilazione, quindi non viene spedito
(`win-arm64` ci vorrebbe un vero Windows toolchain ARM, non un'ipotesi incrociata).

## Installare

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

## Avvio rapido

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

## SDK Matrice

| Lingua | Pacchetto | Versione | Binario |
|----------|---------|---------|--------|
| Python | `b4n1-web` | 0.16.10 | Risolutore (GitHub release/env/sistema/PERCORSO) |
| TypeScript/JavaScript | `b4n1-web` | 0.16.10 | Risolutore (GitHub release/env/sistema/PERCORSO) |
| Java | `com.b4n1:b4n1-web` | 0.16.10 | Risolutore (GitHub release/env/sistema/PERCORSO) |
| C# (.NET) | `B4n1Web` | 0.16.10 | Risolutore (GitHub release/env/sistema/PERCORSO) |
| Ruby | `b4n1-web` | 0.16.10 | Risolutore (ambiente/sistema/PATH) |
| PHP | `b4n1/b4n1-web` | 0.16.10 | Risolutore (ambiente/sistema/PATH) |
| Go | `b4n1-web/sdks/go` | 0.16.10 | Risolutore (ambiente/sistema/PATH) |

### Parità di capacità

Ogni metodo ciascuno SDK espone è testato (vedi copertura). La superficie differisce da
progetto: Python inoltre spedisce un pieno MCP cliente (`b4n1web.mcp`), quindi
copre l'intera superficie dell'utensile; JS/Go/Ruby/Java/PHP/C# avvolgere il CLI binario
(flussi principali). Le celle sottostanti vengono misurate rispetto a ciascuna SDKè la vera fonte
(b4n1-web 0.16.10), non aspirazionale: arrotondamento esplicito — `✓` implementato ·
`·` non implementato · `mcp` disponibile tramite il bundle MCP server.

| Capacità | Python | JS/TS | Go | Ruby | Java | PHP | C# |
|---|:--:|:--:|:--:|:--:|:--:|:--:|:--:|
| vai a (light/js/render) + screenshot della pagina | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| Aspettare (`--wait-for` / waitForSelector) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| fare clic su / digitare Testo | ✓ | ✓ | ✓ | ✓ | · | · | · |
| collegamenti (Pagina) + trova collegamenti per testo | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| getLinks (browser)/recupero one-shot | mcp | ✓ | ✓ | · | · | · | · |
| valutare (esecuzione JS) | ✓ | · | · | · | ✓ | ✓ | ✓ |
| viewport / agente utente / dispositivo di emulazione | ✓ | ✓ | · | · | · | · | · |
| caricare/scaricare/frame/cookie | ✓ | · | · | · | · | · | · |
| query sulla versione binaria (bundle == SDK) | ✓ | ✓ | ✓ | ✓ | · | · | · |

Parità completa = uno SDK cliente per MCP (JS/CS/Java) — tracciato come attività;
IL Ruby/PHP/Go lacune di interazione (clic/tipo, emulazione del dispositivo,
trasferimento file, cookie/frame) sono compiti di parità propri.

## Modalità del browser

| Modalità | Descrizione | RAM | Avvio |
|------|-------------|-----|---------|
| Leggero | HTTP fetch + analisi HTML | ~15 MB | Istantaneo |
| JS | Luce + JavaScript estrazione | ~15 MB | Istantaneo |
| Render | Pieno Chromium + screenshot | ~100 MB | ~2 secondi |

## Caratteristiche

-**35 MCP strumenti** per l'integrazione degli agenti AI
- **SDK per 7 lingue** (Python, TypeScript/JavaScript, Ruby, Go, Java, PHP, C#)
- **Binario autonomo** ~12MB, nessuna dipendenza
- **Completamente statico**: funziona su qualsiasi Linux, non sono richieste librerie di sistema
- **Tre modalità**: Light (istantaneo), JS (script), Render (Chromium)
- **Scudo di sicurezza**: filtraggio domini, navigazione sicura
- **Intercettazione della rete**: blocco delle risorse, risposte fittizie
- **MCP Server**: trasporto stdio, nessuna porta necessaria
- **Estrazione link**: get_links SDK tools + getLinks() in ogni MCP (recupero one-shot senza un'istanza del browser)
- **--licenses flag**: stampa la licenza in bundle + avvisi di terze parti, non è richiesta alcuna chiave

## Documentazione

- [📖 Documentazione completa](https://B4N1-com.github.io/b4n1-web/book/) — MDBook
- [MCP Utensili](https://mcp.so/server/b4n1web/B4N1-com) — MCP registro

## Collegamenti

- Sito web: https://b4n1.com
- GitHub: https://github.com/B4N1-com/b4n1-web
- PyPI: https://pypi.org/project/b4n1-web
- npm: https://www.npmjs.com/package/b4n1-web
- NuGet: https://www.nuget.org/packages/B4n1Web
- Maven Centrale: https://central.sonatype.com/artifact/com.b4n1/b4n1-web

## Licenza e termini commerciali

- **Codice sorgente originale**: 100% proprietario e closed source (**Tutti i diritti riservati** di Bani Montoya).
- **Binari e SDK Strumenti**: forniti ai sensi della **Business Source License 1.1 (BUSL-1.1)**.
  - **Livello gratuito**: 100% gratuito per sviluppo, valutazione, test, progetti personali e startup con entrate annue lorde **< $ 100.000 USD**.
  - **Licenza Enterprise B2B obbligatoria**: richiesta per agenzie governative, progetti di appalti pubblici e imprese con fatturato annuo lordo **>= $ 100.000 USD**.

Per domande sulle licenze Enterprise B2B, visitare https://b4n1.com/licensing o e-mail `b4n1@b4n1.com`.


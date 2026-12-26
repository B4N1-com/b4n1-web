<div align="center">

<img src="../b4n1web_presentation.png" alt="B4n1Web" width="100%">

# 🌐 B4n1Web — एजेंटिक ब्राउज़र इंजन

**AI एजेंटों के लिए अल्ट्रा-लाइटवेट हेडलेस ब्राउज़र।**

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


एकल बाइनरी · 7 भाषा SDK · 35 MCP टूल।
URL नेविगेट करें, संरचित सामग्री (मार्कडाउन, लिंक, स्क्रीनशॉट) निकालें, और एजेंटों के लिए स्वायत्त वर्कफ़्लो बनाएं।

</div>

---

## 🌍 Languages / Idiomas / 语言

|  |  |  |  |  |  |
|--|--|--|--|--|--|
| 🇬🇧 [English](../README.md) | 🇪🇸 [Español](i18n/README.es.md) | 🇫🇷 [Français](i18n/README.fr.md) | 🇩🇪 [Deutsch](i18n/README.de.md) | 🇵🇹 [Português](i18n/README.pt-BR.md) | 🇮🇹 [Italiano](i18n/README.it.md) |
| 🇨🇳 [简体中文](i18n/README.zh-CN.md) | 🇯🇵 [日本語](i18n/README.ja.md) | 🇰🇷 [한국어](i18n/README.ko.md) | 🇷🇺 [Русский](i18n/README.ru.md) | 🇸🇦 [العربية](i18n/README.ar.md) | 🇮🇳 [हिन्दी](i18n/README.hi.md) |

---

## 🖥 Platform Support

6 pre-compiled binaries — works everywhere:

| Platform | Architectures | Binary |
|----------|---------------|--------|
| **Linux** | x86_64, aarch64, i686 | static (no system libraries) |
| **macOS** | x86_64, arm64 | one per architecture |
| **Windows** | x86_64 | native |

## विशेषताएँ

- **35 MCP tools** — AI एजेंट एकीकरण
- **Single self-contained binary** ~11MB, no runtime dependencies
- **7 language SDKs** (Python, JavaScript/TypeScript, Java, C#, Ruby, PHP, Go) with binary downloaded from the GitHub release
- **Fully static** — works on any Linux, no system libraries required
- **Three modes**: Light (instant), JS (scripts), Render (Chromium)
- **Security shield**: domain filtering, safe browsing
- **Network interception**: block resources, mock responses
- **MCP Server**: stdio transport, no port needed
- **लिंक निष्कर्षण**: get_links MCP टूल + प्रत्येक SDK में getLinks() (ब्राउज़र इंस्टेंस के बिना सीधी प्राप्ति)
- **--licenses फ़्लैग**: शामिल लाइसेंस + तृतीय-पक्ष सूचनाएं प्रिंट करता है, बिना कुंजी

## ब्राउज़र मोड

| मोड | विवरण | RAM | स्टार्टअप |
|------|-------------|-----|---------|
| Light | HTTP फ़ेच + HTML पार्सिंग | ~15MB | Instant |
| JS | Light + JavaScript निष्कर्षण | ~15MB | Instant |
| Render | पूर्ण Chromium + स्क्रीनशॉट | ~100MB | ~2s |

## त्वरित आरंभ

बाइनरी इंस्टॉल करें या अपना पसंदीदा पैकेज मैनेजर उपयोग करें:

```bash
# बाइनरी (Linux, macOS, Windows — बिना निर्भरता)
curl -sL https://raw.githubusercontent.com/B4N1-com/b4n1-web/master/scripts/install.sh | bash

# या पैकेज मैनेजर के माध्यम से
pip install b4n1-web
npm install b4n1-web
dotnet add package B4n1Web
# Java: Maven Central से निर्भरता जोड़ें
```

मूल उपयोग:

```python
from b4n1web import AgentBrowser

browser = AgentBrowser()
page = browser.goto("https://example.com")
print(page.markdown)
browser.close()
```

### MCP सर्वर

```bash
# stdio मोड (डिफ़ॉल्ट)
b4n1web mcp
npx b4n1-web mcp
uvx b4n1-web mcp
```

## SDK मैट्रिक्स

| भाषा | Package | Version | बाइनरी |
|----------|---------|---------|--------|
| Python | `b4n1-web` | 0.16.10 | Resolver (GitHub release / env / system / PATH) |
| JavaScript/TypeScript | `b4n1-web` | 0.16.10 | Resolver (GitHub release / env / system / PATH) |
| Java | `com.b4n1:b4n1-web` | 0.16.10 | Resolver (GitHub release / env / system / PATH) |
| C# (.NET) | `B4n1Web` | 0.16.10 | Resolver (GitHub release / env / system / PATH) |

## दस्तावेज़ीकरण

- [📖 पूर्ण दस्तावेज़ीकरण](https://B4N1-com.github.io/b4n1-web/book/) — mdBook
- [MCP टूल](https://mcp.so/server/b4n1web/B4N1-com) — MCP registry

## Links

- Website: https://b4n1.com
- GitHub: https://github.com/B4N1-com/b4n1-web
- PyPI: https://pypi.org/project/b4n1-web
- npm: https://www.npmjs.com/package/b4n1-web
- NuGet: https://www.nuget.org/packages/B4n1Web
- Maven Central: https://central.sonatype.com/artifact/com.b4n1/b4n1-web

## License

Business Source License 1.1 (BUSL-1.1)

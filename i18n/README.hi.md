<div align="center">

<img src="../b4n1web_presentation.png" alt="B4n1Web" width="100%">

# 🌐 B4n1वेब - एजेंटिक ब्राउज़र इंजन

[English](../README.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português (BR)](README.pt-BR.md) · [Русский](README.ru.md) · [العربية](README.ar.md) · [हिन्दी](README.hi.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [中文](README.zh-CN.md)

**एआई एजेंटों के लिए अल्ट्रा-लाइटवेट हेडलेस ब्राउज़र।**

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

> **📖 पूर्ण मैनुअल — [b4n1-com.github.io/b4n1-web](https://b4n1-com.github.io/b4n1-web/)**

एकल स्व-निहित बाइनरी · 7 भाषा एसडीके · 35 MCP औजार।
यूआरएल नेविगेट करें, संरचित सामग्री (मार्कडाउन, लिंक, स्क्रीनशॉट) निकालें और स्वायत्त एजेंट वर्कफ़्लो बनाएं।

📖 **पूर्ण दस्तावेज़**: https://B4N1-com.github.io/b4n1-web/book/

</div>

---

## 🌍 भाषाएँ / मुहावरे / 语言

| ​ | ​ | ​ | ​ | ​ | ​ |
|--|--|--|--|--|--|
| 🇬🇧 [अंग्रेज़ी](../README.md) | 🇪🇸 [स्पेनिश](README.es.md) | 🇫🇷 [फ्रांसीसी](README.fr.md) | 🇩🇪 [जर्मन](README.de.md) | 🇵🇹[पुर्तगाली](README.pt-BR.md) | 🇮🇹 [इतालवी](README.it.md) |
| 🇨🇳 [简体中文](README.zh-CN.md) | 🇯🇵 [日本語](README.ja.md) | 🇰🇷[한국어](README.ko.md) | 🇷🇺[Русский](README.ru.md) | 🇸🇦 [العربية](README.ar.md) | 🇮🇳 [हिन्दी](README.hi.md) |

---

## 🖥 प्लेटफार्म समर्थन

7 पूर्व-संकलित बायनेरिज़ - हर जगह काम करता है:

| प्लैटफ़ॉर्म | वास्तुकला | द्विआधारी |
|----------|---------------|--------|
| **Linux** | x86_64, aarch64, i686 | स्थिर (कोई सिस्टम लाइब्रेरी नहीं) |
| **macOS** | x86_64, आर्म64 | प्रति वास्तुकला एक |
| **Windows** | x86_64, x86 | देशी |

Windows ARM64 में कोई लोकल नहीं है SDK बिल्ड होस्ट पर, इसलिए इसे शिप नहीं किया गया है
(`win-arm64` एक वास्तविक की आवश्यकता होगी Windows एआरएम टूलचेन, एक क्रॉस अनुमान नहीं)।

## स्थापित करना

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

## त्वरित शुरुआत

```python
from b4n1web import AgentBrowser

browser = AgentBrowser()
page = browser.goto("https://example.com")
print(page.markdown)
browser.close()
```

### MCP सर्वर

```bash
# stdio mode (default)
b4n1web mcp
npx b4n1-web mcp
uvx b4n1-web mcp
```

## SDK मैट्रिक्स

| भाषा | पैकेट | संस्करण | द्विआधारी |
|----------|---------|---------|--------|
| Python | `b4n1-web` | 0.16.10 | रिज़ॉल्वर (GitHub रिलीज / एनवी / सिस्टम / पाथ) |
| JavaScript/TypeScript | `b4n1-web` | 0.16.10 | रिज़ॉल्वर (GitHub रिलीज / एनवी / सिस्टम / पाथ) |
| Java | `com.b4n1:b4n1-web` | 0.16.10 | रिज़ॉल्वर (GitHub रिलीज / एनवी / सिस्टम / पाथ) |
| C# (.NET) | `B4n1Web` | 0.16.10 | रिज़ॉल्वर (GitHub रिलीज / एनवी / सिस्टम / पाथ) |
| Ruby | `b4n1-web` | 0.16.10 | रिज़ॉल्वर (env/system/PATH) |
| PHP | `b4n1/b4n1-web` | 0.16.10 | रिज़ॉल्वर (env/system/PATH) |
| Go | `b4n1-web/sdks/go` | 0.16.10 | रिज़ॉल्वर (env/system/PATH) |

### क्षमता समता

प्रत्येक विधि प्रत्येक SDK एक्सपोज़ का परीक्षण किया जाता है (कवरेज देखें)। सतह भिन्न होती है
डिज़ाइन: Python इसके अतिरिक्त पूरा सामान भेजता है MCP ग्राहक (`b4n1web.mcp`), इसलिए यह
संपूर्ण उपकरण सतह को कवर करता है; जेएस/C#/Java/Ruby/PHP/Go लपेटना  CLI द्विआधारी
(कोर प्रवाह)। नीचे दी गई कोशिकाओं को प्रत्येक के विरुद्ध मापा जाता है SDKवास्तविक स्रोत है
(b4n1-web 0.16.10), आकांक्षी नहीं: स्पष्ट पूर्णांकन - `✓` कार्यान्वित ·
`·` लागू नहीं किया गया · `mcp` बंडल के माध्यम से उपलब्ध है MCP सर्वर.

| क्षमता | Python | जेएस/टीएस | C# | Java | Ruby | PHP | Go |
|---|:--:|:--:|:--:|:--:|:--:|:--:|:--:|
| गोटो (लाइट / जेएस / रेंडर) + पेज स्क्रीनशॉट | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| इंतज़ार (`--wait-for` / प्रतीक्षा करें चयनकर्ता) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| टेक्स्ट पर क्लिक/टाइप करें | ✓ | ✓ | ✓ | ✓ | · | · | · |
| लिंक (पेज) + टेक्स्ट द्वारा लिंक ढूंढें | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| गेटलिंक्स (ब्राउज़र) / वन-शॉट फ़ेच | एमसीपी | ✓ | ✓ | · | · | · | · |
| मूल्यांकन करें (जेएस निष्पादन) | ✓ | · | · | · | ✓ | ✓ | ✓ |
| व्यूपोर्ट / उपयोगकर्ता-एजेंट / अनुकरण-डिवाइस | ✓ | ✓ | · | · | · | · | · |
| अपलोड/डाउनलोड/फ़्रेम/कुकीज़ | ✓ | · | · | · | · | · | · |
| बाइनरी संस्करण क्वेरी (बंडल == SDK) | ✓ | ✓ | ✓ | ✓ | · | · | · |

पूर्ण समता = एक MCP ग्राहक प्रति SDK (जेएस/सीएस/Java) - कार्यों के रूप में ट्रैक किया गया;
 Ruby/PHP/Go इंटरेक्शन अंतराल (क्लिक/प्रकार, डिवाइस अनुकरण,
फ़ाइल स्थानांतरण, कुकीज़/फ़्रेम) उनके स्वयं के समता कार्य हैं।

## ब्राउज़र मोड

| तरीका | विवरण | टक्कर मारना | चालू होना |
|------|-------------|-----|---------|
| रोशनी | HTTP फ़ेच + HTML पार्सिंग | ~15एमबी | तुरंत |
| जे एस | प्रकाश+ JavaScript निष्कर्षण | ~15एमबी | तुरंत |
| प्रदान करना | भरा हुआ Chromium + स्क्रीनशॉट | ~100एमबी | ~2s |

## विशेषताएँ

- **35 MCP एआई एजेंट एकीकरण के लिए उपकरण**
- **7 भाषा एसडीके** (Python, JavaScript/TypeScript, Java, C#, Ruby, PHP, Go)
- **स्वयं निहित बाइनरी** ~12एमबी, कोई निर्भरता नहीं
- **पूरी तरह से स्थिर** - किसी पर भी काम करता है Linux, किसी सिस्टम लाइब्रेरी की आवश्यकता नहीं है
- **तीन मोड**: लाइट (तत्काल), जेएस (स्क्रिप्ट), रेंडर (Chromium)
- **सुरक्षा कवच**: डोमेन फ़िल्टरिंग, सुरक्षित ब्राउज़िंग
- **नेटवर्क अवरोधन**: संसाधनों को अवरुद्ध करें, नकली प्रतिक्रियाएँ
- **MCP सर्वर**: stdio परिवहन, किसी पोर्ट की आवश्यकता नहीं
- **लिंक निष्कर्षण**: get_links MCP प्रत्येक में उपकरण + getLinks() SDK (ब्राउज़र इंस्टेंस के बिना एक-शॉट फ़ेच)
- **--लाइसेंस ध्वज**: बंडल किए गए लाइसेंस + तृतीय-पक्ष नोटिस को प्रिंट करता है, किसी कुंजी की आवश्यकता नहीं है

## प्रलेखन

- [📖 पूर्ण दस्तावेज](https://B4N1-com.github.io/b4n1-web/book/) - एमडीबुक
- [MCP औजार](https://mcp.so/server/b4n1web/B4N1-com) — MCP रजिस्ट्री

## लिंक

- वेबसाइट: https://b4n1.com
- GitHub: https://github.com/B4N1-com/b4n1-web
- PyPI: https://pypi.org/project/b4n1-web
- npm: https://www.npmjs.com/package/b4n1-web
- NuGet: https://www.nuget.org/packages/B4n1Web
- Maven केंद्रीय: https://central.sonatype.com/artifact/com.b4n1/b4n1-web

## लाइसेंस एवं वाणिज्यिक शर्तें

- **मूल स्रोत कोड**: 100% मालिकाना और बंद स्रोत (**सर्वाधिकार सुरक्षित** बानी मोंटोया द्वारा)।
- **बाइनरिज़ और SDK उपकरण**: **बिजनेस सोर्स लाइसेंस 1.1 के तहत प्रदान किया गया (BUSL-1.1)**.
  - **निःशुल्क स्तर**: विकास, मूल्यांकन, परीक्षण, व्यक्तिगत परियोजनाओं और सकल वार्षिक राजस्व वाले स्टार्टअप के लिए 100% निःशुल्क **<$100,000 USD**।
  - **अनिवार्य एंटरप्राइज बी2बी लाइसेंस**: सरकारी एजेंसियों, सार्वजनिक बोली परियोजनाओं और सकल वार्षिक राजस्व वाले उद्यमों के लिए आवश्यक **>= $100,000 USD**।

एंटरप्राइज़ B2B लाइसेंसिंग पूछताछ के लिए, पर जाएँ https://b4n1.com/licensing या ईमेल `b4n1@b4n1.com`.


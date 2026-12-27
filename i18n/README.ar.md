<div align="center">

<img src="../b4n1web_presentation.png" alt="B4n1Web" width="100%">

# 🌐 B4n1الويب - محرك المتصفح الوكيل

[English](../README.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português (BR)](README.pt-BR.md) · [Русский](README.ru.md) · [العربية](README.ar.md) · [हिन्दी](README.hi.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [中文](README.zh-CN.md)

**متصفح بدون رأس خفيف الوزن للغاية لعملاء الذكاء الاصطناعي.**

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

> **📖 الدليل كاملاً — [b4n1-com.github.io/b4n1-web](https://b4n1-com.github.io/b4n1-web/)**

ثنائي واحد مستقل · 7 لغات SDK · 35 MCP أدوات.
انتقل عبر عناوين URL، واستخرج المحتوى المنظم (تخفيض السعر، والروابط، ولقطات الشاشة)، وقم ببناء سير عمل الوكيل المستقل.

📖 **التوثيق الكامل**: https://B4N1-com.github.io/b4n1-web/book/

</div>

---

## 🌍 اللغات / التعابير / 语言

| ​ | ​ | ​ | ​ | ​ | ​ |
|--|--|--|--|--|--|
| 🇬🇧 [إنجليزي](../README.md) | 🇪🇸 [الإسبانية](README.es.md) | 🇫🇷 [بالفرنسية](README.fr.md) | 🇩🇪 [الألمانية](README.de.md) | 🇵🇹 [البرتغالية](README.pt-BR.md) | 🇮🇹 [الإيطالية](README.it.md) |
| 🇨🇳 [简体中文](README.zh-CN.md) | 🇯🇵 [日本語](README.ja.md) | 🇰🇷 [한국어](README.ko.md) | 🇷🇺 [Русский](README.ru.md) | 🇸🇦 [العربية](README.ar.md) | 🇮🇳 [هندي](README.hi.md) |

---

## 🖥 دعم المنصة

7 ثنائيات مجمعة مسبقًا - تعمل في كل مكان:

| منصة | أبنية | ثنائي |
|----------|---------------|--------|
| **Linux** | x86_64, aarch64, i686 | ثابت (لا توجد مكتبات النظام) |
| **macOS** | x86_64, الذراع64 | واحد لكل العمارة |
| **Windows** | x86_64, x86 | محلي |

Windows ARM64 ليس لديه محلي SDK على مضيف البناء، لذلك لا يتم شحنه
(`win-arm64` سوف تحتاج إلى حقيقي Windows سلسلة أدوات ARM، وليس تخمينًا متقاطعًا).

## ثَبَّتَ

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

## بداية سريعة

```python
from b4n1web import AgentBrowser

browser = AgentBrowser()
page = browser.goto("https://example.com")
print(page.markdown)
browser.close()
```

### MCP الخادم

```bash
# stdio mode (default)
b4n1web mcp
npx b4n1-web mcp
uvx b4n1-web mcp
```

## SDK مصفوفة

| لغة | طَرد | إصدار | ثنائي |
|----------|---------|---------|--------|
| Python | `b4n1-web` | 0.16.10 | المحلل (GitHub الإصدار / البيئة / النظام / المسار) |
| TypeScript/JavaScript | `b4n1-web` | 0.16.10 | المحلل (GitHub الإصدار / البيئة / النظام / المسار) |
| Java | `com.b4n1:b4n1-web` | 0.16.10 | المحلل (GitHub الإصدار / البيئة / النظام / المسار) |
| C# (.NET) | `B4n1Web` | 0.16.10 | المحلل (GitHub الإصدار / البيئة / النظام / المسار) |
| Ruby | `b4n1-web` | 0.16.10 | المحلل (البيئة/النظام/المسار) |
| PHP | `b4n1/b4n1-web` | 0.16.10 | المحلل (البيئة/النظام/المسار) |
| Go | `b4n1-web/sdks/go` | 0.16.10 | المحلل (البيئة/النظام/المسار) |

### تكافؤ القدرة

كل طريقة لكل SDK يتم اختبار التعرض (انظر التغطية). السطح يختلف ب
تصميم: Python بالإضافة إلى السفن كاملة MCP عميل (`b4n1web.mcp`)، هكذا
يغطي سطح الأداة بالكامل؛ شبيبة/Go/Ruby/Java/PHP/C# التفاف CLI ثنائي
(التدفقات الأساسية). يتم قياس الخلايا أدناه مقابل كل منها SDKالمصدر الفعلي
(b4n1-web 0.16.10)، غير طموح: التقريب الصريح - `✓` مُنفّذ ·
`·` لم ينفذ · `mcp` متاح من خلال المجمعة MCP الخادم.

| القدرة | Python | شبيبة/TS | Go | Ruby | Java | PHP | C# |
|---|:--:|:--:|:--:|:--:|:--:|:--:|:--:|
| انتقل إلى (light / js / render) + لقطة شاشة للصفحة | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| انتظر (`--wait-for` / الانتظار للمحدد) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| انقر / اكتب نصًا | ✓ | ✓ | ✓ | ✓ | · | · | · |
| الروابط (الصفحة) + البحث عن الروابط حسب النص | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| getLinks (المتصفح) / جلب لقطة واحدة | mcp | ✓ | ✓ | · | · | · | · |
| تقييم (تنفيذ JS) | ✓ | · | · | · | ✓ | ✓ | ✓ |
| منفذ العرض / وكيل المستخدم / جهاز المحاكاة | ✓ | ✓ | · | · | · | · | · |
| تحميل / تنزيل / إطارات / ملفات تعريف الارتباط | ✓ | · | · | · | · | · | · |
| استعلام الإصدار الثنائي (الحزمة == SDK) | ✓ | ✓ | ✓ | ✓ | · | · | · |

التكافؤ الكامل = واحد SDK العميل لكل MCP (شبيبة/CS/Java) - يتم تعقبها كمهام؛
ال Ruby/PHP/Go فجوات التفاعل (النقر/الكتابة، محاكاة الجهاز،
نقل الملفات، ملفات تعريف الارتباط/الإطارات) هي مهام التكافؤ الخاصة بهم.

## أوضاع المتصفح

| وضع | وصف | كبش | بدء |
|------|-------------|-----|---------|
| ضوء | HTTP جلب + تحليل HTML | ~15 ميغابايت | فوري |
| شبيبة | ضوء + JavaScript اِستِخلاص | ~15 ميغابايت | فوري |
| يجعل | ممتلىء Chromium + لقطات | ~100 ميجابايت | ~ 2 ثانية |

## سمات

- **35 MCP الأدوات ** لتكامل وكيل الذكاء الاصطناعي
- **حزم تطوير البرامج (SDK) المكونة من 7 لغات** (Python, TypeScript/JavaScript, Ruby, Go, Java, PHP, C#)
- **ثنائي قائم بذاته** ~12 ميجابايت، بدون تبعيات
- **ثابت بالكامل** — يعمل على أي جهاز Linuxلا توجد مكتبات النظام المطلوبة
- **ثلاثة أوضاع**: الضوء (الفوري)، JS (البرامج النصية)، العرض (Chromium)
- **الدرع الأمني**: تصفية النطاق، والتصفح الآمن
- **اعتراض الشبكة**: حظر الموارد والاستجابات الوهمية
- **MCP الخادم**: نقل stdio، لا حاجة إلى منفذ
- **استخراج الارتباط**: get_links SDK أدوات + getLinks () في كل MCP (جلب لقطة واحدة بدون مثيل متصفح)
- **--علامة التراخيص**: لطباعة الترخيص المجمع + إشعارات الطرف الثالث، دون الحاجة إلى مفتاح

## التوثيق

- [📖 التوثيق الكامل](https://B4N1-com.github.io/b4n1-web/book/) - مدبوك
- [MCP أدوات](https://mcp.so/server/b4n1web/B4N1-com) — MCP التسجيل

## روابط

- موقع إلكتروني: https://b4n1.com
- GitHub: https://github.com/B4N1-com/b4n1-web
- PyPI: https://pypi.org/project/b4n1-web
- npm: https://www.npmjs.com/package/b4n1-web
- NuGet: https://www.nuget.org/packages/B4n1Web
- Maven المركزية: https://central.sonatype.com/artifact/com.b4n1/b4n1-web

## الترخيص والشروط التجارية

- **شفرة المصدر الأصلية**: ملكية خاصة ومصدر مغلق بنسبة 100% (**جميع الحقوق محفوظة** بواسطة Bani Montoya).
- **الثنائيات & SDK الأدوات**: متوفرة بموجب ترخيص **Business Source 1.1 (BUSL-1.1)**.
  - **الطبقة المجانية**: مجانية 100% للتطوير والتقييم والاختبار والمشاريع الشخصية والشركات الناشئة بإجمالي إيرادات سنوية **< 100000 دولار أمريكي**.
  - **ترخيص B2B للمؤسسات الإلزامي**: مطلوب للوكالات الحكومية ومشاريع المناقصات العامة والمؤسسات التي يبلغ إجمالي إيراداتها السنوية **>= 100000 دولار أمريكي**.

للاستفسارات المتعلقة بترخيص Enterprise B2B، تفضل بزيارة https://b4n1.com/licensing أو البريد الإلكتروني `b4n1@b4n1.com`.


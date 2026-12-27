<div align="center">

<img src="../b4n1web_presentation.png" alt="B4n1Web" width="100%">

# 🌐 B4n1Интернет — агентный браузерный движок

[English](../README.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português (BR)](README.pt-BR.md) · [Русский](README.ru.md) · [العربية](README.ar.md) · [हिन्दी](README.hi.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [中文](README.zh-CN.md)

**Сверхлегкий автономный браузер для агентов ИИ.**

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

> **📖 Полное руководство — [b4n1-com.github.io/b4n1-web](https://b4n1-com.github.io/b4n1-web/)**

Один автономный двоичный файл · 7 языковых SDK · 35 MCP инструменты.
Перемещайтесь по URL-адресам, извлекайте структурированный контент (уценки, ссылки, снимки экрана) и создавайте автономные рабочие процессы агентов.

📖 **Полная документация**: https://B4N1-com.github.io/b4n1-web/book/

</div>

---

## 🌍 Языки / Идиомы / 语言

| ​ | ​ | ​ | ​ | ​ | ​ |
|--|--|--|--|--|--|
| 🇬🇧 [английский](../README.md) | 🇪🇸 [испанский](README.es.md) | 🇫🇷 [Франсэ](README.fr.md) | 🇩🇪 [нем.](README.de.md) | 🇵🇹 [Португальский](README.pt-BR.md) | 🇮🇹 [итальянский](README.it.md) |
| 🇨🇳 [简体中文](README.zh-CN.md) | 🇯🇵 [日本語](README.ja.md) | 🇰🇷 [한국어](README.ko.md) | 🇷🇺 [Русский](README.ru.md) | 🇸🇦 [العربية](README.ar.md) | 🇮🇳 [हिन्दी](README.hi.md) |

---

## 🖥 Поддержка платформы

7 предварительно скомпилированных двоичных файлов — работает везде:

| Платформа | Архитектуры | Двоичный |
|----------|---------------|--------|
| **Linux** | x86_64, аарх64, i686 | статический (без системных библиотек) |
| **macOS** | x86_64, arm64 | по одному на архитектуру |
| **Windows** | х86_64, х86 | родной |

Windows ARM64 не имеет локального SDK на хосте сборки, поэтому он не поставляется
(`win-arm64` понадобится настоящий Windows Инструментальная цепочка ARM, не перекрестное предположение).

## Установить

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

## Быстрый старт

```python
from b4n1web import AgentBrowser

browser = AgentBrowser()
page = browser.goto("https://example.com")
print(page.markdown)
browser.close()
```

### MCP Сервер

```bash
# stdio mode (default)
b4n1web mcp
npx b4n1-web mcp
uvx b4n1-web mcp
```

## SDK Матрица

| Язык | Упаковка | Версия | Двоичный |
|----------|---------|---------|--------|
| Python | `b4n1-web` | 0.16.10 | Резольвер (GitHub релиз/env/system/PATH) |
| JavaScript/TypeScript | `b4n1-web` | 0.16.10 | Резольвер (GitHub релиз/env/system/PATH) |
| Java | `com.b4n1:b4n1-web` | 0.16.10 | Резольвер (GitHub релиз/env/system/PATH) |
| C# (.NET) | `B4n1Web` | 0.16.10 | Резольвер (GitHub релиз/env/system/PATH) |
| Ruby | `b4n1-web` | 0.16.10 | Резолвер (окр/система/ПУТЬ) |
| PHP | `b4n1/b4n1-web` | 0.16.10 | Резолвер (окр/система/ПУТЬ) |
| Go | `b4n1-web/sdks/go` | 0.16.10 | Резолвер (окр/система/ПУТЬ) |

### Паритет возможностей

Каждый метод каждый SDK подвергается тестированию (см. покрытие). Поверхность отличается
дизайн: Python дополнительно поставляется полный MCP клиент (`b4n1web.mcp`), так что
покрывает всю поверхность инструмента; JS/C#/Java/Ruby/PHP/Go сворачивать  CLI двоичный
(основные потоки). Ячейки ниже измеряются по каждому SDKреальный источник
(b4n1-web 0.16.10), нежелательно: явное округление — `✓` реализовано ·
`·` не реализовано · `mcp` доступен через комплект поставки MCP сервер.

| Возможность | Python | JS/TS | C# | Java | Ruby | PHP | Go |
|---|:--:|:--:|:--:|:--:|:--:|:--:|:--:|
| goto (light/js/render) + скриншот страницы | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| ждать (`--wait-for` /ждуДляселектора) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| нажмите / введите Текст | ✓ | ✓ | ✓ | ✓ | · | · | · |
| ссылки (страница) + поиск ссылок по тексту | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| getLinks (браузер) / однократное получение | мкп | ✓ | ✓ | · | · | · | · |
| оценить (выполнение JS) | ✓ | · | · | · | ✓ | ✓ | ✓ |
| область просмотра/пользовательский агент/эмулировать-устройство | ✓ | ✓ | · | · | · | · | · |
| загрузить/скачать/фреймы/куки | ✓ | · | · | · | · | · | · |
| запрос двоичной версии (пакет == SDK) | ✓ | ✓ | ✓ | ✓ | · | · | · |

Полная четность = один MCP клиент за SDK (JS/CS/Java) — отслеживаются как задачи;
 Ruby/PHP/Go пробелы во взаимодействии (нажмите/напечатайте, эмуляция устройства,
передача файлов, файлы cookie/фреймы) являются их собственными задачами по четности.

## Режимы браузера

| Режим | Описание | БАРАН | Запускать |
|------|-------------|-----|---------|
| Свет | HTTP выборка + анализ HTML | ~15 МБ | Мгновенный |
| JS | Свет + JavaScript добыча | ~15 МБ | Мгновенный |
| Оказывать | Полный Chromium + скриншоты | ~100 МБ | ~2 с |

## Функции

- **35 MCP инструменты** для интеграции AI-агента
- **7 языковых SDK** (Python, JavaScript/TypeScript, Java, C#, Ruby, PHP, Go)
- **Автономный двоичный файл** ~12 МБ, без зависимостей.
- **Полностью статический** — работает на любом Linux, системные библиотеки не требуются
- **Три режима**: Light (мгновенный), JS (скрипты), Render (Chromium)
- **Защита**: фильтрация доменов, безопасный просмотр.
- **Сетевой перехват**: блокировка ресурсов, ложные ответы.
- **MCP Сервер**: транспорт stdio, порт не требуется.
- **Извлечение ссылок**: get_links MCP инструменты + getLinks() в каждом SDK (однократная выборка без экземпляра браузера)
- **--флаг лицензий**: печатает связанную лицензию + сторонние уведомления, ключ не требуется.

## Документация

- [📖 Полная документация](https://B4N1-com.github.io/b4n1-web/book/) — мдбук
- [MCP Инструменты](https://mcp.so/server/b4n1web/B4N1-com) — MCP реестр

## Ссылки

- Веб-сайт: https://b4n1.com
- GitHub: https://github.com/B4N1-com/b4n1-web
- PyPI: https://pypi.org/project/b4n1-web
- npm: https://www.npmjs.com/package/b4n1-web
- NuGet: https://www.nuget.org/packages/B4n1Web
- Maven Центральный: https://central.sonatype.com/artifact/com.b4n1/b4n1-web

## Лицензия и коммерческие условия

- **Оригинальный исходный код**: 100% собственность и закрытый исходный код (**Все права защищены**, Bani Montoya).
- **Двоичные файлы и SDK Инструменты**: предоставляются по **Business Source License 1.1 (BUSL-1.1)**.
  - **Уровень бесплатного пользования**: 100 % бесплатно для разработки, оценки, тестирования, личных проектов и стартапов с валовым годовым доходом **< 100 000 долларов США**.
  - **Обязательная лицензия Enterprise B2B**: требуется для государственных учреждений, проектов публичных торгов и предприятий с валовым годовым доходом **>= 100 000 долларов США**.

По вопросам лицензирования Enterprise B2B посетите https://b4n1.com/licensing или по электронной почте `b4n1@b4n1.com`.


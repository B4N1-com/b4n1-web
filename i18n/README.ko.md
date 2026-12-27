<div align="center">

<img src="../b4n1web_presentation.png" alt="B4n1Web" width="100%">

# 🌐 B4n1웹 — Agentic 브라우저 엔진

[English](../README.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português (BR)](README.pt-BR.md) · [Русский](README.ru.md) · [العربية](README.ar.md) · [हिन्दी](README.hi.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [中文](README.zh-CN.md)

**AI 에이전트를 위한 초경량 헤드리스 브라우저.**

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

> **📖 전체 매뉴얼 — [b4n1-com.github.io/b4n1-web](https://b4n1-com.github.io/b4n1-web/)**

단일 독립형 바이너리 · 7개 언어 SDK · 35개 MCP 도구.
URL을 탐색하고, 구조화된 콘텐츠(마크다운, 링크, 스크린샷)를 추출하고, 자율 에이전트 워크플로를 구축하세요.

📖 **전체 문서**: https://B4N1-com.github.io/b4n1-web/book/

</div>

---

## 🌍 언어 / 숙어 / 语言

| ​ | ​ | ​ | ​ | ​ | ​ |
|--|--|--|--|--|--|
| 🇬🇧 [영어](../README.md) | 🇪🇸 [스페인어](README.es.md) | 🇫🇷 [프랑스어](README.fr.md) | 🇩🇪 [독일어](README.de.md) | 🇵🇹 [포르투갈어](README.pt-BR.md) | 🇮🇹 [이탈리아노](README.it.md) |
| 🇨🇳 [简体中文]](README.zh-CN.md) | 🇯🇵 [일본어](README.ja.md) | 🇰🇷 [한국어](README.ko.md) | 🇷🇺 [Русский](README.ru.md) | 🇸🇦 [العربية](README.ar.md) | 🇮🇳 [힌디어]](README.hi.md) |

---

## 🖥 플랫폼 지원

7개의 사전 컴파일된 바이너리 — 어디에서나 작동:

| 플랫폼 | 아키텍처 | 바이너리 |
|----------|---------------|--------|
| **Linux** | x86_64, aarch64, i686 | 정적(시스템 라이브러리 없음) |
| **macOS** | x86_64, arm64 | 아키텍처당 하나씩 |
| **Windows** | x86_64, x86 | 토종의 |

Windows ARM64에는 로컬이 없습니다. SDK 빌드 호스트에 있으므로 배송되지 않습니다.
(`win-arm64` 진짜가 필요할 거야 Windows 교차 추측이 아닌 ARM 툴체인).

## 설치하다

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

## 빠른 시작

```python
from b4n1web import AgentBrowser

browser = AgentBrowser()
page = browser.goto("https://example.com")
print(page.markdown)
browser.close()
```

### MCP 섬기는 사람

```bash
# stdio mode (default)
b4n1web mcp
npx b4n1-web mcp
uvx b4n1-web mcp
```

## SDK 행렬

| 언어 | 패키지 | 버전 | 바이너리 |
|----------|---------|---------|--------|
| Python | `b4n1-web` | 0.16.10 | 리졸버(GitHub 릴리스 / 환경 / 시스템 / PATH) |
| TypeScript/JavaScript | `b4n1-web` | 0.16.10 | 리졸버(GitHub 릴리스 / 환경 / 시스템 / PATH) |
| Java | `com.b4n1:b4n1-web` | 0.16.10 | 리졸버(GitHub 릴리스 / 환경 / 시스템 / PATH) |
| C# (.NET) | `B4n1Web` | 0.16.10 | 리졸버(GitHub 릴리스 / 환경 / 시스템 / PATH) |
| Ruby | `b4n1-web` | 0.16.10 | 확인자(env/system/PATH) |
| PHP | `b4n1/b4n1-web` | 0.16.10 | 확인자(env/system/PATH) |
| Go | `b4n1-web/sdks/go` | 0.16.10 | 확인자(env/system/PATH) |

### 능력 패리티

모든 방법은 각각 SDK 노출이 테스트되었습니다(범위 참조). 표면은 다음과 같이 다릅니다.
설계: Python 추가로 전체 배송 MCP 고객 (`b4n1web.mcp`) 그렇군요.
전체 도구 표면을 덮습니다. JS/Go/Ruby/Java/PHP/C# 감싸다 CLI 바이너리
(핵심 흐름). 아래 셀은 각각에 대해 측정됩니다. SDK님의 실제 출처
(b4n1-web 0.16.10), 목표가 아님: 명시적 반올림 — `✓` 구현 ·
`·` 구현되지 않음 · `mcp` 번들을 통해 사용 가능 MCP 섬기는 사람.

| 능력 | Python | JS/TS | Go | Ruby | Java | PHP | C# |
|---|:--:|:--:|:--:|:--:|:--:|:--:|:--:|
| goto (light / js / render) + 페이지 스크린샷 | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| 기다리다 (`--wait-for` / waitForSelector) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| 클릭/입력텍스트 | ✓ | ✓ | ✓ | ✓ | · | · | · |
| 링크(페이지) + 텍스트별 링크 찾기 | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| getLinks(브라우저) / 원샷 가져오기 | mcp | ✓ | ✓ | · | · | · | · |
| 평가(JS 실행) | ✓ | · | · | · | ✓ | ✓ | ✓ |
| 뷰포트/사용자 에이전트/에뮬레이트 장치 | ✓ | ✓ | · | · | · | · | · |
| 업로드/다운로드/프레임/쿠키 | ✓ | · | · | · | · | · | · |
| 바이너리 버전 쿼리(번들 == SDK) | ✓ | ✓ | ✓ | ✓ | · | · | · |

전체 패리티 = 1 SDK 클라이언트 당 MCP (JS/CS/Java) — 작업으로 추적됩니다.
그만큼 Ruby/PHP/Go 상호작용 격차(클릭/유형, 장치 에뮬레이션,
파일 전송, 쿠키/프레임)은 자체 패리티 작업입니다.

## 브라우저 모드

| 방법 | 설명 | 숫양 | 시작 |
|------|-------------|-----|---------|
| 빛 | HTTP 가져오기 + HTML 구문 분석 | ~15MB | 즉각적인 |
| JS | 빛 + JavaScript 추출 | ~15MB | 즉각적인 |
| 세우다 | 가득한 Chromium + 스크린샷 | ~100MB | ~2초 |

## 특징

- **35 MCP AI 에이전트 통합을 위한 도구**
- **7개 언어 SDK**(Python, TypeScript/JavaScript, Ruby, Go, Java, PHP, C#)
- **자체 포함 바이너리** ~12MB, 종속성 없음
- **완전 정적** — 어떤 환경에서도 작동 Linux, 시스템 라이브러리가 필요하지 않습니다
- **세 가지 모드**: Light(인스턴트), JS(스크립트), Render(Chromium)
- **보안 방패**: 도메인 필터링, 세이프 브라우징
- **네트워크 차단**: 리소스 차단, 모의 응답
- **MCP 서버**: stdio 전송, 포트가 필요하지 않음
- **링크 추출**: get_links SDK 모든 도구 + getLinks() MCP (브라우저 인스턴스 없이 원샷 가져오기)
- **--licenses 플래그**: 번들 라이센스 + 제3자 공지를 인쇄합니다. 키는 필요하지 않습니다.

## 선적 서류 비치

- [📖 전체 문서](https://B4N1-com.github.io/b4n1-web/book/) — mdBook
- [MCP 도구](https://mcp.so/server/b4n1web/B4N1-com) — MCP 기재

## 모래밭

- 웹사이트: https://b4n1.com
- GitHub: https://github.com/B4N1-com/b4n1-web
- PyPI: https://pypi.org/project/b4n1-web
- npm: https://www.npmjs.com/package/b4n1-web
- NuGet: https://www.nuget.org/packages/B4n1Web
- Maven 본부: https://central.sonatype.com/artifact/com.b4n1/b4n1-web

## 라이센스 및 상업 약관

- **원본 소스 코드**: 100% 독점 및 비공개 소스(**모든 권리 보유** Bani Montoya).
- **바이너리 및 SDK 도구**: **Business Source License 1.1(BUSL-1.1)**.
  - **무료 등급**: 개발, 평가, 테스트, 개인 프로젝트 및 연간 총 수익이 **< $100,000 USD**인 스타트업의 경우 100% 무료입니다.
  - **필수 기업 B2B 라이센스**: 정부 기관, 공공 입찰 프로젝트 및 연간 총 수익 **>= $100,000 USD**를 달성하는 기업에 필요합니다.

Enterprise B2B 라이선스 문의는 다음을 방문하세요. https://b4n1.com/licensing 또는 이메일 `b4n1@b4n1.com`.


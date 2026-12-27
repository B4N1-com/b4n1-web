<div align="center">

<img src="../b4n1web_presentation.png" alt="B4n1Web" width="100%">

# 🌐 B4n1Web — 代理浏览器引擎

[English](../README.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português (BR)](README.pt-BR.md) · [Русский](README.ru.md) · [العربية](README.ar.md) · [हिन्दी](README.hi.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [中文](README.zh-CN.md)

**适用于人工智能代理的超轻量级无头浏览器。**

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

> **📖 完整手册 — [b4n1-com.github.io/b4n1-web](https://b4n1-com.github.io/b4n1-web/)**

单一独立二进制文件 · 7 种语言 SDK · 35 MCP 工具。
导航 URL、提取结构化内容（markdown、链接、屏幕截图）并构建自主代理工作流程。

📖 **完整文档**： https://B4N1-com.github.io/b4n1-web/book/

</div>

---

## 🌍 语言/习语/语言

| ​ | ​ | ​ | ​ | ​ | ​ |
|--|--|--|--|--|--|
| 🇬🇧 [英语](../README.md) | 🇪🇸 [西班牙语](README.es.md) | 🇫🇷 [法语](README.fr.md) | 🇩🇪 [德语](README.de.md) | 🇵🇹 [葡萄牙语](README.pt-BR.md) | 🇮🇹 [意大利语](README.it.md) |
| 🇨🇳 [简体中文](README.zh-CN.md) | 🇯🇵 [日本语](README.ja.md) | 🇰🇷 [한국어](README.ko.md) | 🇷🇺 [Русский](README.ru.md) | 🇸🇦 [ ]](README.ar.md) | 🇮🇳 [हिन्दी](README.hi.md) |

---

## 🖥 平台支持

7 个预编译的二进制文件 — 随处可用：

| 平台 | 架构 | 二进制 |
|----------|---------------|--------|
| **Linux** | x86_64、aarch64、i686 | 静态（无系统库） |
| **macOS** | x86_64、arm64 | 每个架构一个 |
| **Windows** | x86_64, x86 | 本国的 |

Windows ARM64没有本地 SDK 在构建主机上，因此未发货
（`win-arm64` 需要一个真正的 Windows ARM 工具链，不是交叉猜测）。

## 安装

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

## 快速入门

```python
from b4n1web import AgentBrowser

browser = AgentBrowser()
page = browser.goto("https://example.com")
print(page.markdown)
browser.close()
```

### MCP 服务器

```bash
# stdio mode (default)
b4n1web mcp
npx b4n1-web mcp
uvx b4n1-web mcp
```

## SDK 矩阵

| 语言 | 包裹 | 版本 | 二进制 |
|----------|---------|---------|--------|
| Python | `b4n1-web` | 0.16.10 | 旋转变压器 (GitHub 发布/环境/系统/路径） |
| JavaScript/TypeScript | `b4n1-web` | 0.16.10 | 旋转变压器 (GitHub 发布/环境/系统/路径） |
| Java | `com.b4n1:b4n1-web` | 0.16.10 | 旋转变压器 (GitHub 发布/环境/系统/路径） |
| C# （.NET） | `B4n1Web` | 0.16.10 | 旋转变压器 (GitHub 发布/环境/系统/路径） |
| Ruby | `b4n1-web` | 0.16.10 | 解析器（env/system/PATH） |
| PHP | `b4n1/b4n1-web` | 0.16.10 | 解析器（env/system/PATH） |
| Go | `b4n1-web/sdks/go` | 0.16.10 | 解析器（env/system/PATH） |

### 能力对等

每种方法每种 SDK 暴露经过测试（参见覆盖率）。表面差异在于
设计： Python 另外还运送一个完整的 MCP 客户 （`b4n1web.mcp`），所以它
覆盖整个工具表面； JS/C#/Java/Ruby/PHP/Go 裹  CLI 二进制
（核心流程）。下面的单元格是针对每个单元格进行测量的 SDK的实际来源
（b4n1-web 0.16.10)，不理想：显式舍入 — `✓` 实施的 ·
`·` 未实施· `mcp` 通过捆绑提供 MCP 服务器。

| 能力 | Python | JS/TS | C# | Java | Ruby | PHP | Go |
|---|:--:|:--:|:--:|:--:|:--:|:--:|:--:|
| goto（灯光/js/渲染）+页面截图 | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| 等待 （`--wait-for` /等待选择器） | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| 单击/输入文本 | ✓ | ✓ | ✓ | ✓ | · | · | · |
| 链接（页面）+按文本查找链接 | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| getLinks（浏览器）/一次性获取 | MCP | ✓ | ✓ | · | · | · | · |
| 评估（JS执行） | ✓ | · | · | · | ✓ | ✓ | ✓ |
| 视口/用户代理/模拟设备 | ✓ | ✓ | · | · | · | · | · |
| 上传/下载/框架/cookies | ✓ | · | · | · | · | · | · |
| 二进制版本查询（bundle == SDK） | ✓ | ✓ | ✓ | ✓ | · | · | · |

完全奇偶校验 = 1 MCP 客户每 SDK （JS/CS/Java) — 作为任务进行跟踪；
 Ruby/PHP/Go 交互间隙（点击/键入、设备模拟、
文件传输、cookies/帧）是它们自己的奇偶校验任务。

## 浏览器模式

| 模式 | 描述 | 内存 | 启动 |
|------|-------------|-----|---------|
| 光 | HTTP 获取+HTML解析 | 〜15MB | 立即的 |
| JS | 光+ JavaScript 萃取 | 〜15MB | 立即的 |
| 使成为 | 满的 Chromium + 截图 | 〜100MB | 〜2秒 |

## 特征

- **35 MCP 用于 AI 代理集成的工具**
- **7 种语言 SDK** (Python, JavaScript/TypeScript, Java, C#, Ruby, PHP, Go）
- **独立的二进制文件** ~12MB，无依赖项
- **完全静态** — 适用于任何 Linux，不需要系统库
- **三种模式**：Light（即时）、JS（脚本）、Render（Chromium）
- **安全盾**：域名过滤，安全浏览
- **网络拦截**：阻止资源、模拟响应
- **MCP 服务器**：stdio 传输，无需端口
- **链接提取**：get_links MCP 工具 + getLinks() 在每个 SDK （无需浏览器实例的一次性获取）
- **--licenses flag**：打印捆绑的许可证+第三方通知，不需要密钥

## 文档

- [📖 完整文档](https://B4N1-com.github.io/b4n1-web/book/) — mdBook
- [MCP 工具](https://mcp.so/server/b4n1web/B4N1-com) — MCP 注册表

## 链接

- 网站： https://b4n1.com
- GitHub: https://github.com/B4N1-com/b4n1-web
- PyPI: https://pypi.org/project/b4n1-web
- npm: https://www.npmjs.com/package/b4n1-web
- NuGet: https://www.nuget.org/packages/B4n1Web
- Maven 中央： https://central.sonatype.com/artifact/com.b4n1/b4n1-web

## 许可和商业条款

- **原始源代码**：100% 专有和闭源（**Bani Montoya 保留所有权利**）。
- **二进制文件& SDK 工具**：根据 **商业源许可证 1.1 提供（BUSL-1.1）**。
  - **免费套餐**：100% 免费用于开发、评估、测试、个人项目以及年总收入 **< 100,000 美元**的初创公司。
  - **强制性企业 B2B 许可证**：政府机构、公开招标项目以及年总收入 **>= 100,000 美元**的企业需要。

有关企业 B2B 许可查询，请访问 https://b4n1.com/licensing 或电子邮件 `b4n1@b4n1.com`。


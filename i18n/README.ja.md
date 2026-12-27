<div align="center">

<img src="../b4n1web_presentation.png" alt="B4n1Web" width="100%">

# 🌐 B4n1Web — エージェントティックブラウザエンジン

[English](../README.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português (BR)](README.pt-BR.md) · [Русский](README.ru.md) · [العربية](README.ar.md) · [हिन्दी](README.hi.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [中文](README.zh-CN.md)

**AI エージェント用の超軽量ヘッドレス ブラウザ**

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

> **📖 完全なマニュアル — [b4n1-com.github.io/b4n1-web](https://b4n1-com.github.io/b4n1-web/)**

単一の自己完結型バイナリ · 7 言語 SDK · 35 MCP ツール。
URL に移動し、構造化コンテンツ (マークダウン、リンク、スクリーンショット) を抽出し、自律エージェントのワークフローを構築します。

📖 **完全なドキュメント**: https://B4N1-com.github.io/b4n1-web/book/

</div>

---

## 🌍 言語 / イディオマ / 语言

| ​ | ​ | ​ | ​ | ​ | ​ |
|--|--|--|--|--|--|
| 🇬🇧 [英語]](../README.md) | 🇪🇸 [スペイン語]](README.es.md) | 🇫🇷 [フランセ]](README.fr.md) | 🇩🇪 [ドイツ語]](README.de.md) | 🇵🇹 [ポルトガル語]](README.pt-BR.md) | 🇮🇹 [イタリア語]](README.it.md) |
| 🇨🇳 [简体中文]](README.zh-CN.md) | 🇯🇵 [日本語](README.ja.md) | 🇰🇷 [한국어]](README.ko.md) | 🇷🇺 [Русский]](README.ru.md) | 🇸🇦 [アライアンス]](README.ar.md) | 🇮🇳 [हिन्दी]](README.hi.md) |

---

## 🖥 プラットフォームのサポート

7 つのコンパイル済みバイナリ — どこでも機能:

| プラットフォーム | アーキテクチャ | バイナリ |
|----------|---------------|--------|
| **Linux** | x86_64、aarch64、i686 | 静的 (システム ライブラリなし) |
| **macOS** | x86_64、arm64 | アーキテクチャごとに 1 つ |
| **Windows** | x86_64、x86 | ネイティブ |

Windows ARM64にはローカルがありません SDK ビルドホスト上にあるため、出荷されません
(`win-arm64` 本物が必要だろう Windows ARM ツールチェーン。クロス推測ではありません)。

## インストール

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

## クイックスタート

```python
from b4n1web import AgentBrowser

browser = AgentBrowser()
page = browser.goto("https://example.com")
print(page.markdown)
browser.close()
```

### MCP サーバ

```bash
# stdio mode (default)
b4n1web mcp
npx b4n1-web mcp
uvx b4n1-web mcp
```

## SDK マトリックス

| 言語 | パッケージ | バージョン | バイナリ |
|----------|---------|---------|--------|
| Python | `b4n1-web` | 0.16.10 | リゾルバー (GitHub リリース/環境/システム/PATH) |
| TypeScript/JavaScript | `b4n1-web` | 0.16.10 | リゾルバー (GitHub リリース/環境/システム/PATH) |
| Java | `com.b4n1:b4n1-web` | 0.16.10 | リゾルバー (GitHub リリース/環境/システム/PATH) |
| C# (.NET) | `B4n1Web` | 0.16.10 | リゾルバー (GitHub リリース/環境/システム/PATH) |
| Ruby | `b4n1-web` | 0.16.10 | リゾルバー (環境/システム/PATH) |
| PHP | `b4n1/b4n1-web` | 0.16.10 | リゾルバー (環境/システム/PATH) |
| Go | `b4n1-web/sdks/go` | 0.16.10 | リゾルバー (環境/システム/PATH) |

### 能力同等性

それぞれの方法 SDK 公開はテストされています (カバレッジを参照)。表面は次のように異なります
デザイン： Python さらに完全版を発送します MCP クライアント （`b4n1web.mcp`)、それで、
工具表面全体をカバーします。 JS/Go/Ruby/Java/PHP/C# 包む CLI バイナリ
(コアフロー)。以下のセルはそれぞれに対して測定されます。 SDKの実際のソース
(b4n1-web 0.16.10)、願望的ではありません: 明示的な丸め — `✓` 実装されました ·
`·` 未実装・ `mcp` バンドルを通じて利用可能 MCP サーバ。

| 能力 | Python | JS/TS | Go | Ruby | Java | PHP | C# |
|---|:--:|:--:|:--:|:--:|:--:|:--:|:--:|
| goto (light / js / render) + ページのスクリーンショット | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| 待って （`--wait-for` /waitForSelector) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| クリック/テキストを入力 | ✓ | ✓ | ✓ | ✓ | · | · | · |
| リンク (ページ) + テキストによるリンクの検索 | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| getLinks (ブラウザ) / ワンショットフェッチ | mcp | ✓ | ✓ | · | · | · | · |
| 評価（JS実行） | ✓ | · | · | · | ✓ | ✓ | ✓ |
| ビューポート / ユーザーエージェント / エミュレートデバイス | ✓ | ✓ | · | · | · | · | · |
| アップロード / ダウンロード / フレーム / クッキー | ✓ | · | · | · | · | · | · |
| バイナリ バージョン クエリ (バンドル == SDK) | ✓ | ✓ | ✓ | ✓ | · | · | · |

フルパリティ = 1 SDK クライアントごと MCP (JS/CS/Java) — タスクとして追跡されます。
の Ruby/PHP/Go インタラクション ギャップ (クリック/タイプ、デバイス エミュレーション、
ファイル転送、Cookie/フレームなど）は、それぞれ独自のパリティ タスクです。

## ブラウザモード

| モード | 説明 | ラム | 起動する |
|------|-------------|-----|---------|
| ライト | HTTP フェッチ + HTML 解析 | ～15MB | インスタント |
| JS | ライト+ JavaScript 抽出 | ～15MB | インスタント |
| 与える | 満杯 Chromium + スクリーンショット | ～100MB | ~2秒 |

## 特徴

- **35 MCP AI エージェント統合用ツール**
- **7 言語 SDK** (Python、 TypeScript/JavaScript、 Ruby、 Go、 Java、 PHP、 C#)
- **自己完結型バイナリ** ~12MB、依存関係なし
- **完全に静的** — あらゆる環境で動作します Linux、システム ライブラリは必要ありません
- **3 つのモード**: ライト (インスタント)、JS (スクリプト)、レンダリング (Chromium)
- **セキュリティ シールド**: ドメイン フィルタリング、セーフ ブラウジング
- **ネットワーク傍受**: リソースのブロック、応答の模擬
- **MCP サーバー**: stdio トランスポート、ポートは必要ありません
- **リンク抽出**: get_links SDK すべてのツール + getLinks() MCP (ブラウザインスタンスを使用しないワンショットフェッチ)
- **--licenses flag**: バンドルされたライセンスとサードパーティの通知を印刷します。キーは必要ありません。

## ドキュメント

- [📖 完全なドキュメント](https://B4N1-com.github.io/b4n1-web/book/) — mdブック
- [MCP ツール](https://mcp.so/server/b4n1web/B4N1-com) — MCP レジストリ

## リンク

- Webサイト： https://b4n1.com
- GitHub: https://github.com/B4N1-com/b4n1-web
- PyPI: https://pypi.org/project/b4n1-web
- npm: https://www.npmjs.com/package/b4n1-web
- NuGet: https://www.nuget.org/packages/B4n1Web
- Maven 中央: https://central.sonatype.com/artifact/com.b4n1/b4n1-web

## ライセンスと商業条件

- **オリジナルのソース コード**: 100% 独自のクローズド ソース (**全著作権所有** Bani Montoya)。
- **バイナリと SDK ツール**: **ビジネス ソース ライセンス 1.1 (BUSL-1.1)**。
  - **無料利用枠**: 開発、評価、テスト、個人プロジェクト、および年間総収益 **< 100,000 米ドル**のスタートアップの場合は完全に無料です。
  - **必須のエンタープライズ B2B ライセンス**: 政府機関、公共入札プロジェクト、年間総収益 **>= 100,000 米ドル**の企業に必要です。

Enterprise B2B ライセンスに関するお問い合わせについては、次のサイトをご覧ください。 https://b4n1.com/licensing またはメールで `b4n1@b4n1.com`。


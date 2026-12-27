<div align="center">

<img src="../b4n1web_presentation.png" alt="B4n1Web" width="100%">

# 🌐 B4n1Web — mecanismo de navegador agente

[English](../README.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português (BR)](README.pt-BR.md) · [Русский](README.ru.md) · [العربية](README.ar.md) · [हिन्दी](README.hi.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [中文](README.zh-CN.md)

**Navegador headless ultraleve para agentes de IA.**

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

> **📖 Manual completo — [b4n1-com.github.io/b4n1-web](https://b4n1-com.github.io/b4n1-web/)**

Binário independente único · SDKs de 7 idiomas · 35 MCP ferramentas.
Navegue por URLs, extraia conteúdo estruturado (remarcações, links, capturas de tela) e crie fluxos de trabalho de agentes autônomos.

📖 **Documentação completa**: https://B4N1-com.github.io/b4n1-web/book/

</div>

---

## 🌍 Idiomas / Idiomas / 语言

| ​ | ​ | ​ | ​ | ​ | ​ |
|--|--|--|--|--|--|
| 🇬🇧 [Inglês](../README.md) | 🇪🇸 [Espanhol](README.es.md) | 🇫🇷 [Francês](README.fr.md) | 🇩🇪 [Alemão](README.de.md) | 🇵🇹 [Português](README.pt-BR.md) | 🇮🇹 [Italiano](README.it.md) |
| 🇨🇳 [简体中文](README.zh-CN.md) | 🇯🇵 [日本語](README.ja.md) | 🇰🇷 [한국어](README.ko.md) | 🇷🇺 [Русский](README.ru.md) | 🇸🇦 [العربية](README.ar.md) | 🇮🇳 [हिन्दी](README.hi.md) |

---

## 🖥 Suporte de plataforma

7 binários pré-compilados — funciona em qualquer lugar:

| Plataforma | Arquiteturas | Binário |
|----------|---------------|--------|
| **Linux** | x86_64, aarch64, i686 | estático (sem bibliotecas de sistema) |
| **macOS** | x86_64, arm64 | um por arquitetura |
| **Windows** | x86_64, x86 | nativo |

Windows ARM64 não tem local SDK no host de compilação, portanto não é enviado
(`win-arm64` precisaria de um verdadeiro Windows Conjunto de ferramentas ARM, não uma suposição cruzada).

## Instalar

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

## Início rápido

```python
from b4n1web import AgentBrowser

browser = AgentBrowser()
page = browser.goto("https://example.com")
print(page.markdown)
browser.close()
```

### MCP Servidor

```bash
# stdio mode (default)
b4n1web mcp
npx b4n1-web mcp
uvx b4n1-web mcp
```

## SDK Matriz

| Linguagem | Pacote | Versão | Binário |
|----------|---------|---------|--------|
| Python | `b4n1-web` | 0.16.10 | Resolvedor (GitHub liberação/env/sistema/PATH) |
| TypeScript/JavaScript | `b4n1-web` | 0.16.10 | Resolvedor (GitHub liberação/env/sistema/PATH) |
| Java | `com.b4n1:b4n1-web` | 0.16.10 | Resolvedor (GitHub liberação/env/sistema/PATH) |
| C# (.NET) | `B4n1Web` | 0.16.10 | Resolvedor (GitHub liberação/env/sistema/PATH) |
| Ruby | `b4n1-web` | 0.16.10 | Resolvedor (ambiente/sistema/PATH) |
| PHP | `b4n1/b4n1-web` | 0.16.10 | Resolvedor (ambiente/sistema/PATH) |
| Go | `b4n1-web/sdks/go` | 0.16.10 | Resolvedor (ambiente/sistema/PATH) |

### Paridade de capacidade

Cada método cada SDK expõe é testado (veja a cobertura). A superfície difere por
projeto: Python além disso, envia um pacote completo MCP cliente (`b4n1web.mcp`), então
cobre toda a superfície da ferramenta; JS/Go/Ruby/Java/PHP/C# embrulhe o CLI binário
(fluxos principais). As células abaixo são medidas em relação a cada SDKa fonte real
(b4n1-web 0.16.10), não aspiracional: arredondamento explícito — `✓` implementado ·
`·` não implementado · `mcp` disponível através do pacote MCP servidor.

| Capacidade | Python | JS/TS | Go | Ruby | Java | PHP | C# |
|---|:--:|:--:|:--:|:--:|:--:|:--:|:--:|
| goto (light/js/render) + captura de tela da página | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| espere (`--wait-for` / waitForSelector) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| clique / digiteTexto | ✓ | ✓ | ✓ | ✓ | · | · | · |
| links (página) + localizar links por texto | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| getLinks (navegador) / busca única | MCP | ✓ | ✓ | · | · | · | · |
| avaliar (execução JS) | ✓ | · | · | · | ✓ | ✓ | ✓ |
| viewport / agente do usuário / dispositivo de emulação | ✓ | ✓ | · | · | · | · | · |
| upload/download/frames/cookies | ✓ | · | · | · | · | · | · |
| consulta de versão binária (pacote == SDK) | ✓ | ✓ | ✓ | ✓ | · | · | · |

Paridade total = um SDK cliente por MCP (JS/CS/Java) — rastreados como tarefas;
o Ruby/PHP/Go lacunas de interação (clique/digite, emulação de dispositivo,
transferência de arquivos, cookies/frames) são suas próprias tarefas de paridade.

## Modos de navegador

| Modo | Descrição | BATER | Comece |
|------|-------------|-----|---------|
| Luz | HTTP buscar + análise de HTML | ~15 MB | Instantâneo |
| JS | Luz + JavaScript extração | ~15 MB | Instantâneo |
| Renderizar | Completo Chromium + capturas de tela | ~100 MB | ~2s |

## Características

- **35 MCP ferramentas** para integração de agentes de IA
- **7 SDKs de idiomas** (Python, TypeScript/JavaScript, Ruby, Go, Java, PHP, C#)
- **Binário independente** ~12MB, sem dependências
- **Totalmente estático** — funciona em qualquer Linux, nenhuma biblioteca de sistema é necessária
- **Três modos**: Light (instantâneo), JS (scripts), Render (Chromium)
- **Escudo de segurança**: filtragem de domínio, navegação segura
- **Interceptação de rede**: recursos de bloqueio, respostas simuladas
- **MCP Servidor **: transporte stdio, sem necessidade de porta
- **Extração de link**: get_links SDK ferramentas + getLinks() em cada MCP (busca única sem uma instância do navegador)
- **--licenses flag**: imprime o pacote de licença + avisos de terceiros, sem necessidade de chave

## Documentação

- [📖 Documentação completa](https://B4N1-com.github.io/b4n1-web/book/) - mdLivro
- [MCP Ferramentas](https://mcp.so/server/b4n1web/B4N1-com) - MCP registro

## Ligações

- Site: https://b4n1.com
- GitHub: https://github.com/B4N1-com/b4n1-web
- PyPI: https://pypi.org/project/b4n1-web
- npm: https://www.npmjs.com/package/b4n1-web
- NuGet: https://www.nuget.org/packages/B4n1Web
- Maven Central: https://central.sonatype.com/artifact/com.b4n1/b4n1-web

## Licença e Termos Comerciais

- **Código Fonte Original**: 100% Proprietário e Fonte Fechada (**Todos os Direitos Reservados** por Bani Montoya).
- ** Binários e SDK Ferramentas**: Fornecidas sob a **Licença Business Source 1.1 (BUSL-1.1)**.
  - **Nível Gratuito**: 100% gratuito para desenvolvimento, avaliação, testes, projetos pessoais e startups com receita anual bruta **< US$ 100.000**.
  - **Licença Enterprise B2B obrigatória**: necessária para agências governamentais, projetos de licitação pública e empresas com receita anual bruta **>= US$ 100.000**.

Para consultas de licenciamento Enterprise B2B, visite https://b4n1.com/licensing ou e-mail `b4n1@b4n1.com`.


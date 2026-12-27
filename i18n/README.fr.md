<div align="center">

<img src="../b4n1web_presentation.png" alt="B4n1Web" width="100%">

# 🌐 B4n1Web — Moteur de navigateur agent

[English](../README.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português (BR)](README.pt-BR.md) · [Русский](README.ru.md) · [العربية](README.ar.md) · [हिन्दी](README.hi.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [中文](README.zh-CN.md)

**Navigateur sans tête ultra-léger pour les agents IA.**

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

> **📖 Manuel complet — [b4n1-com.github.io/b4n1-web](https://b4n1-com.github.io/b4n1-web/)**

Binaire unique autonome · 7 SDK linguistiques · 35 MCP outils.
Parcourez les URL, extrayez du contenu structuré (markdown, liens, captures d'écran) et créez des flux de travail d'agent autonomes.

📖 **Documentation complète** : https://B4N1-com.github.io/b4n1-web/book/

</div>

---

## 🌍 Langues / Idiomes / 语言

| ​ | ​ | ​ | ​ | ​ | ​ |
|--|--|--|--|--|--|
| 🇫🇷 [anglais](../README.md) | 🇪🇸 [Espagnol](README.es.md) | 🇫🇷 [English](README.fr.md) | 🇩🇪 [Allemand](README.de.md) | 🇵🇹 [Português](README.pt-BR.md) | 🇮🇹 [Italien](README.it.md) |
| 🇨🇳 [简体中文](README.zh-CN.md) | 🇯🇵 [日本語](README.ja.md) | 🇰🇷 [한국어](README.ko.md) | 🇷🇺 [Русский](README.ru.md) | 🇸🇦[العربية See More](README.ar.md) | 🇮🇳 [हिन्दी](README.hi.md) |

---

## 🖥 Prise en charge de la plateforme

7 binaires précompilés — fonctionnent partout :

| Plate-forme | Architectures | Binaire |
|----------|---------------|--------|
| **Linux** | x86_64, aarch64, i686 | statique (pas de bibliothèques système) |
| **macOS** | x86_64, bras64 | un par architecture |
| **Windows** | x86_64, x86 | indigène |

Windows ARM64 n'a pas de local SDK sur l'hôte de build, il n'est donc pas expédié
(`win-arm64` il faudrait un vrai Windows Chaîne d'outils ARM, pas une supposition croisée).

## Installer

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

## Démarrage rapide

```python
from b4n1web import AgentBrowser

browser = AgentBrowser()
page = browser.goto("https://example.com")
print(page.markdown)
browser.close()
```

### MCP Serveur

```bash
# stdio mode (default)
b4n1web mcp
npx b4n1-web mcp
uvx b4n1-web mcp
```

## SDK Matrice

| Langue | Emballer | Version | Binaire |
|----------|---------|---------|--------|
| Python | `b4n1-web` | 0.16.10 | Résolveur (GitHub version / env / système / PATH) |
| TypeScript/JavaScript | `b4n1-web` | 0.16.10 | Résolveur (GitHub version / env / système / PATH) |
| Java | `com.b4n1:b4n1-web` | 0.16.10 | Résolveur (GitHub version / env / système / PATH) |
| C# (.NET) | `B4n1Web` | 0.16.10 | Résolveur (GitHub version / env / système / PATH) |
| Ruby | `b4n1-web` | 0.16.10 | Résolveur (environnement/système/PATH) |
| PHP | `b4n1/b4n1-web` | 0.16.10 | Résolveur (environnement/système/PATH) |
| Go | `b4n1-web/sdks/go` | 0.16.10 | Résolveur (environnement/système/PATH) |

### Parité des capacités

Chaque méthode chacune SDK expose est testé (voir couverture). La surface diffère par
conception: Python expédie en outre un plein MCP client (`b4n1web.mcp`), donc ça
couvre toute la surface de l'outil ; JS/Go/Ruby/Java/PHP/C# envelopper le CLI binaire
(flux centraux). Les cellules ci-dessous sont mesurées les unes par rapport aux autres SDKla véritable source
(b4n1-web 0.16.10), non ambitieux : arrondi explicite – `✓` mis en œuvre ·
`·` non mis en œuvre · `mcp` disponible via le pack MCP serveur.

| Capacité | Python | JS/TS | Go | Ruby | Java | PHP | C# |
|---|:--:|:--:|:--:|:--:|:--:|:--:|:--:|
| goto (light / js / render) + capture d'écran de la page | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| attendez (`--wait-for` / attendrePourSélecteur) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| cliquez / tapezTexte | ✓ | ✓ | ✓ | ✓ | · | · | · |
| liens (Page) + recherche de liens par texte | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| getLinks (navigateur) / récupération unique | MCP | ✓ | ✓ | · | · | · | · |
| évaluer (exécution JS) | ✓ | · | · | · | ✓ | ✓ | ✓ |
| fenêtre d'affichage / agent utilisateur / émulation de périphérique | ✓ | ✓ | · | · | · | · | · |
| télécharger / télécharger / cadres / cookies | ✓ | · | · | · | · | · | · |
| requête de version binaire (bundle == SDK) | ✓ | ✓ | ✓ | ✓ | · | · | · |

Parité totale = un SDK client par MCP (JS/CS/Java) — suivis en tant que tâches ;
le Ruby/PHP/Go écarts d'interaction (clic/type, émulation d'appareil,
transfert de fichiers, cookies/frames) sont leurs propres tâches de parité.

## Modes du navigateur

| Mode | Description | BÉLIER | Démarrer |
|------|-------------|-----|---------|
| Lumière | HTTP récupérer + analyse HTML | ~15 Mo | Instantané |
| JS | Lumière + JavaScript extraction | ~15 Mo | Instantané |
| Rendre | Complet Chromium + captures d'écran | ~100 Mo | ~2s |

## Caractéristiques

- **35 MCP outils** pour l'intégration d'agents IA
- **7 SDK de langue** (Python, TypeScript/JavaScript, Ruby, Go, Java, PHP, C#)
- **Binaire autonome** ~12 Mo, aucune dépendance
- **Entièrement statique** — fonctionne sur n'importe quel Linux, aucune bibliothèque système requise
- **Trois modes** : Light (instantané), JS (scripts), Render (Chromium)
- **Bouclier de sécurité** : filtrage de domaines, navigation sécurisée
- **Interception de réseau** : bloquer les ressources, réponses simulées
- **MCP Serveur** : transport stdio, aucun port requis
- **Extraction de lien** : get_links SDK tools + getLinks() dans chaque MCP (récupération ponctuelle sans instance de navigateur)
- **--indicateur de licences** : imprime la licence groupée + les avis tiers, aucune clé requise

## Documentation

- [📖Documentation complète](https://B4N1-com.github.io/b4n1-web/book/) — mdBook
- [MCP Outils](https://mcp.so/server/b4n1web/B4N1-com) — MCP enregistrement

## Links

- Site web: https://b4n1.com
- GitHub: https://github.com/B4N1-com/b4n1-web
- PyPI: https://pypi.org/project/b4n1-web
- npm: https://www.npmjs.com/package/b4n1-web
- NuGet: https://www.nuget.org/packages/B4n1Web
- Maven Central: https://central.sonatype.com/artifact/com.b4n1/b4n1-web

## Licence et conditions commerciales

- **Code source original** : 100 % source exclusive et fermée (**Tous droits réservés** par Bani Montoya).
- **Binaires et SDK Outils** : fournis sous la **Business Source License 1.1 (BUSL-1.1)**.
  - **Niveau gratuit** : 100 % gratuit pour le développement, l'évaluation, les tests, les projets personnels et les startups dont le chiffre d'affaires annuel brut **< 100 000 USD**.
  - **Licence Entreprise B2B obligatoire** : requise pour les agences gouvernementales, les projets d'appels d'offres publics et les entreprises dont le chiffre d'affaires annuel brut **>= 100 000 USD**.

Pour les demandes de licences Enterprise B2B, visitez https://b4n1.com/licensing ou par email `b4n1@b4n1.com`.


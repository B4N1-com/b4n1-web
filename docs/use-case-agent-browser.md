# Caso de uso: un navegador para agentes

Un agente que "mira" una web necesita lo mismo que un navegador pero en datos:
ir a una URL, sacar el DOM, ejecutar JS, pulsar un botón. `b4n1-web` es eso como
librería: `goto` (light / js / render), `evaluate` (ejecución de JS),
`click`/`typeText`, y captura de pantalla donde el modo lo permite.

## Instalar

```bash
pip install b4n1-web
# o en tus registros: npm install b4n1-web · dotnet add package B4n1Web ·
# gem install b4n1-web · composer require b4n1/b4n1-web · go get ...
```

## Uso mínimo

```python
from b4n1web import AgentBrowser

browser = AgentBrowser()
page = browser.goto("https://example.com")
print(page.markdown)
browser.close()
```

`goto` devuelve la página ya convertida: el DOM medido, en markdown, listo para
que un agente lo lea (o el HTML/JSON según lo que pidas).

## Los 3 modos

| Modo | Qué hace | RAM | Arranque |
|---|---|---|---|
| Light | fetch HTTP + parseo del HTML | ~15 MB | instantáneo |
| JS | Light + extracción de JavaScript | ~15 MB | instantáneo |
| Render | navegador completo + capturas | ~100 MB | ~2 s |

La regla práctica: Light para leer, JS para páginas que pintan con script,
Render solo cuando necesitas lo que el navegador ve de verdad (o una captura).

## Interacción

`click` / `typeText` sobre la página cargada, y `evaluate` para ejecutar JS y
traerte su resultado. La matriz de qué método tiene cada lenguaje está en el
README del producto (no todos los registros cubren interacción: `goto` sí en
los siete).

## MCP

El README documenta además el modo servidor MCP, para que un agente use el
navegador como herramienta sin escribir código de SDK.

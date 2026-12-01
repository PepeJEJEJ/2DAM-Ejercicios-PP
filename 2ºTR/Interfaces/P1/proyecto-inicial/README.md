# Proyecto inicial · Episodio 1 · De Java al desarrollo web

LEGO Developer Studio · Desarrollo de Interfaces · 2.º DAM

Requisitos: Node.js LTS (24 o 26) y VS Code. Comprueba `node -v` y `npm -v` antes de empezar (ver la checklist de entorno).
Descomprime esta carpeta en una ruta corta, sin espacios ni tildes, por ejemplo `C:\DAM\proyecto-inicial`.

## 00-ventana-web · Reto 1

La ventana del Gestor de Piezas hecha solo con HTML, CSS y JavaScript. No necesita instalar nada.

- Para verla: doble clic en `ventana.html` (se abre en el navegador).
- Para editarla: ábrela en VS Code, guarda (Ctrl+S) y recarga el navegador (F5).
- Los comentarios `RETO 1a` y `RETO 1b` marcan dónde tocar.

## 01-node · Node.js fuera del navegador

```
cd 01-node
node hola.js
```

Escribe un saludo con la versión de Node, cuenta tres piezas y comprueba que en Node no existe `document`.

## brick-studio · Práctica B (Vite + React + TypeScript)

Se entrega **sin** `node_modules`: la primera vez hay que instalar las dependencias.

```
cd brick-studio
npm install
npm run dev
```

Abre http://localhost:5173. Los comentarios `RETO 1` … `RETO 6` del código indican qué cambiar en cada reto:

- `src/App.tsx`: RETO 1, 3 y 4 (y el Extra).
- `src/App.css`: RETO 2.
- `index.html`: RETO 6.
- El RETO 5 (romper el `</h1>` a propósito) se explica en la práctica guiada.

Otros comandos:

| Comando | Para qué |
|---|---|
| `npm run build` | Comprueba los tipos y genera la versión final en `dist/` |
| `npm run preview` | Sirve `dist/` en http://localhost:4173 |
| `npm run lint` | Revisa el código con Oxlint |

Para parar el servidor: **Ctrl+C** en la terminal.

Si PowerShell dice que «la ejecución de scripts está deshabilitada», usa `npm.cmd` en lugar de `npm`, o ejecuta una vez `Set-ExecutionPolicy -Scope CurrentUser RemoteSigned`.

**Comprobado** en Windows 11 con Node 24.13.0, npm 11.6.2 y Vite 8.4.0: `npm install` (29 paquetes), `npm run dev`, `npm run build`, `npm run preview` y `npm run lint`.

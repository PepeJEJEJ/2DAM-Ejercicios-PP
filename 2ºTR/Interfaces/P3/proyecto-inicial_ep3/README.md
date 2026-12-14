# Proyecto inicial · Episodio 3 · TypeScript II

LEGO Developer Studio · Desarrollo de Interfaces · 2.º DAM

Necesitas Node.js 22.18 o superior (el del episodio 1) y VS Code.

## Empezar

1. Descomprime el zip en una ruta corta, por ejemplo `C:\DAM`.
2. Abre la carpeta `ts-taller` en VS Code.
3. En la terminal (Ctrl+ñ): `node src/p1-filter-map.ts`. Tiene que salir `Con for: 2 azules`.

TypeScript ya va dentro, en `node_modules`, para Windows de 64 bits. En Mac o Linux, borra `node_modules` y ejecuta `npm install`.

## Los ficheros

| Fichero | Cuándo | Qué aprendes |
|---|---|---|
| `src/p1-filter-map.ts` | Lunes, 8:30 | `filter`, `map` y desestructurar |
| `src/p2-copias.ts` | Lunes, 9:30 | Copiar con *spread*, uniones y `typeof` |
| `src/p3-opcionales.ts` | Lunes, 10:30 | `?.` y `??` |
| `src/p3-reparar.ts` | Lunes, al final | Lo reparamos juntos |
| `src/p4-api.ts` | Se indica en clase | `fetch`, `async` y `await` |
| `src/entrega-ep03.ts` | Martes | **Ejercicio para entregar**, con lo del lunes |

Cada fichero tiene una parte **JUNTOS**, que hacemos a la vez, y una parte **TÚ**, con dos o tres pasos. «Si te sobra tiempo» es voluntario.

## Órdenes

| Orden | Qué hace |
|---|---|
| `node src/p1-filter-map.ts` | Ejecuta ese fichero |
| `npm run check` | Revisa los tipos de todos. Si no escribe errores, todo está bien |
| `npm run api` | Solo si no hay Internet: arranca una API de repuesto para la práctica 4. Se para con Ctrl+C |

## Si algo falla

- `Cannot find module`: escribe el nombre completo, con `.ts`, y comprueba que la terminal está en `ts-taller`.
- `npm : No se puede cargar el archivo … npm.ps1`: usa `npm.cmd run check`.
- `fetch failed`: no hay Internet. Usa `npm run api` y cambia `API` por la línea de `localhost`.

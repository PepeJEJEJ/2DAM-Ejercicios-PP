# Proyecto inicial · Episodio 2 · TypeScript I

LEGO Developer Studio · Desarrollo de Interfaces · 2.º DAM

Requisitos: Node.js 22.18 o superior (el LTS 24 o 26 que instalaste en el episodio 1) y VS Code.
Descomprime esta carpeta en una ruta corta, sin espacios ni tildes, por ejemplo `C:\DAM\proyecto-inicial`.

## Preparar el taller (una sola vez)

```
cd ts-taller
npm install
```

Instala TypeScript (el revisor de tipos) en `node_modules`. Si no hay red, **puedes trabajar igual**: `node` ejecuta los ficheros `.ts` sin instalar nada, y VS Code sigue subrayando los errores. Lo único que no funcionará es `npm run check`.

## Dos órdenes, dos trabajos

| Orden | Qué hace | Se parece a |
|---|---|---|
| `node src/01-tipos.ts` | **Ejecuta** el fichero. Node quita los tipos y lo ejecuta, sin revisarlos | `java` |
| `npm run check` | **Revisa los tipos** de todos los ficheros de `src/`, sin ejecutar nada. Si todo está bien, no escribe nada | `javac` |

Es lo mismo que en el episodio 1: `npm run dev` no comprobaba los tipos y `npm run build` sí.

Los mensajes de `npm run check` salen en español. Con `npx tsc` salen en inglés; el código del error (`TS2322`, `TS2588`…) es el mismo y sirve para buscarlo.

## Los ficheros

| Fichero | Bloque | Qué haces |
|---|---|---|
| `src/01-tipos.ts` | 12:00 | Ejercicio 1 · Parte A: constantes, `let`, tipos y template strings (RETO 1–4) |
| `src/02-funciones.ts` | 13:00 | Ejercicio 1 · Parte B: funciones flecha, `if`, `for` y `===` (RETO 5–9) |
| `src/03-lectura.ts` | 13:00 | Código ya resuelto y **sin comentarios**: predice la salida y coméntalo |
| `src/04-alumnos.ts` | 14:00 | Ejercicio 2 · Inicio: interfaz `Alumno`, arrays y propiedades opcionales (RETO 10–14 y Extra) |

Los comentarios `RETO n` dicen qué hacer y qué tiene que salir por pantalla.

## Si algo falla

- `Error: Cannot find module '…\src\01-tipos'`: falta la extensión. Es `node src/01-tipos.ts`.
- `npm error enoent Could not read package.json`: no estás en la carpeta `ts-taller`.
- `npm : No se puede cargar el archivo … npm.ps1`: usa `npm.cmd run check`, o ejecuta una vez `Set-ExecutionPolicy -Scope CurrentUser RemoteSigned` (episodio 1).

**Comprobado** en Windows 11 con Node 24.13.0, npm 11.6.2 y TypeScript 7.0.2: `npm install` (4 paquetes), `npm run check` y `node` con los cuatro ficheros.

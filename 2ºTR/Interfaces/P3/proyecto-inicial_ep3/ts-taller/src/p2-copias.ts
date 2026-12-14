// PRÁCTICA 2 · Copiar sin romper el original
// Ejecutar: node src/p2-copias.ts        Revisar los tipos: npm run check

// ════════════════ JUNTOS ════════════════
const caja = { nombre: "Caja 1", piezas: 10 };
const otra = caja; // ¿Es una copia?
otra.piezas = 99;
console.log(`caja: ${caja.piezas} · otra: ${otra.piezas}`);

// A · Arregla la línea de otra con spread. Después crea nueva: la misma caja, con 5 piezas


// B · Añadir a un array sin tocar el original


// C · Un tipo que admite número o texto, y typeof



// ════════════════ TÚ ════════════════
const original = { id: 1, nombre: "Ana", edad: 20 };

// PASO 1 · Con spread, crea modificado: un año más y una propiedad nueva, curso: "DAM".
//   Escribe los dos. El original no cambia:
//   { id: 1, nombre: 'Ana', edad: 20 }
//   { id: 1, nombre: 'Ana', edad: 21, curso: 'DAM' }


// PASO 2 · Crea const misma = original; y compara con ===
//   ¿misma es original? true
//   ¿modificado es original? false


// PASO 3 · Declara type Nota = number | string y una función describir(nota: Nota): string
//   Nota numérica: 7.5
//   Nota textual: Sobresaliente


// SI TE SOBRA TIEMPO · Con esta lista, sin push y sin cambiarla:
//   una lista nueva con "Lucía" al final, y otra sin "Luis" (pista: filter).
const clase: string[] = ["Ana", "Luis", "Marta"];

// PRÁCTICA 2 · Copiar sin romper el original
// Ejecutar: node src/p2-copias.ts        Revisar los tipos: npm run check

// ════════════════ JUNTOS ════════════════
const caja = { nombre: "Caja 1", piezas: 10 };
const otra = { ...caja };
otra.piezas = 99;
console.log(`caja: ${caja.piezas} · otra: ${otra.piezas}`);

// A · Arregla la línea de otra con spread. Después crea nueva: la misma caja, con 5 piezas
const nueva = { ...caja, piezas: 5 };
console.log(nueva);


// B · Añadir a un array sin tocar el original
const piezasIniciales: string[] = ["Ladrillo 2x4", "Rueda"];
const piezasAmpliadas = [...piezasIniciales, "Placa 4x4"];
console.log(piezasIniciales, piezasAmpliadas);


// C · Un tipo que admite número o texto, y typeof
type Dato = number | string;
const describirDato = (dato: Dato): string =>
  typeof dato === "number" ? `Número: ${dato}` : `Texto: ${dato}`;
console.log(describirDato(12), describirDato("doce"));



// ════════════════ TÚ ════════════════
const original = { id: 1, nombre: "Ana", edad: 20 };

// PASO 1 · Con spread, crea modificado: un año más y una propiedad nueva, curso: "DAM".
//   Escribe los dos. El original no cambia:
//   { id: 1, nombre: 'Ana', edad: 20 }
//   { id: 1, nombre: 'Ana', edad: 21, curso: 'DAM' }
const modificado = { ...original, edad: original.edad + 1, curso: "DAM" };
console.log(original);
console.log(modificado);


// PASO 2 · Crea const misma = original; y compara con ===
//   ¿misma es original? true
//   ¿modificado es original? false
const misma = original;
console.log(`¿misma es original? ${misma === original}`);
console.log(`¿modificado es original? ${modificado === original}`);


// PASO 3 · Declara type Nota = number | string y una función describir(nota: Nota): string
//   Nota numérica: 7.5
//   Nota textual: Sobresaliente
type Nota = number | string;
const describir = (nota: Nota): string =>
  typeof nota === "number"
    ? `Nota numérica: ${nota}`
    : `Nota textual: ${nota}`;
console.log(describir(7.5));
console.log(describir("Sobresaliente"));


// SI TE SOBRA TIEMPO · Con esta lista, sin push y sin cambiarla:
//   una lista nueva con "Lucía" al final, y otra sin "Luis" (pista: filter).
const clase: string[] = ["Ana", "Luis", "Marta"];
const claseConLucia = [...clase, "Lucía"];
const claseSinLuis = clase.filter((nombre) => nombre !== "Luis");
console.log(claseConLucia, claseSinLuis);

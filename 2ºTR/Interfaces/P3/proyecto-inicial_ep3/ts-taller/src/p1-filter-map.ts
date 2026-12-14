// PRÁCTICA 1 · filter y map
// Ejecutar: node src/p1-filter-map.ts

// ════════════════ JUNTOS ════════════════
interface Pieza {
  nombre: string;
  color: string;
  precio: number;
}
const piezas: Pieza[] = [
  { nombre: "Ladrillo 2x4", color: "rojo", precio: 10 },
  { nombre: "Placa 4x4", color: "azul", precio: 20 },
  { nombre: "Rueda", color: "negro", precio: 5 },
  { nombre: "Ventana", color: "azul", precio: 15 },
];

// Como en Java: un for con un if
const azulesFor: Pieza[] = [];
for (const p of piezas) {
  if (p.color === "azul") {
    azulesFor.push(p);
  }
}
console.log(`Con for: ${azulesFor.length} azules`);

// A · Lo mismo con filter, en una línea
const azulesFilter = piezas.filter((p) => p.color === "azul");
console.log(`Con filter: ${azulesFilter.length} azules`);


// B · Con map, solo los nombres
const nombresPiezas = piezas.map((p) => p.nombre);
console.log(nombresPiezas);


// C · Una función que recibe la pieza desestructurada
const descripcionPieza = ({ nombre, precio }: Pieza): string =>
  `${nombre}: ${precio} €`;
console.log(piezas.map(descripcionPieza));


// ════════════════ TÚ ════════════════
interface Alumno {
  id: number;
  nombre: string;
  edad: number;
  curso: string;
  notas?: number[];
}
const alumnos: Alumno[] = [
  { id: 1, nombre: "Ana", edad: 20, curso: "DAM", notas: [7, 8.5, 9] },
  { id: 2, nombre: "Luis", edad: 23, curso: "DAW" },
  { id: 3, nombre: "Marta", edad: 19, curso: "DAM", notas: [5, 6] },
  { id: 4, nombre: "Pedro", edad: 22, curso: "ASIR", notas: [4, 6.5] },
  { id: 5, nombre: "Lucía", edad: 24, curso: "DAM" },
];

// PASO 1 · Con filter, guarda los alumnos de DAM y, aparte, los mayores de 21.
//   Alumnos de DAM: 3
//   Mayores de 21: 3
const alumnosDAM = alumnos.filter((alumno) => alumno.curso === "DAM");
const alumnosMayores21 = alumnos.filter((alumno) => alumno.edad > 21);
console.log(`Alumnos de DAM: ${alumnosDAM.length}`);
console.log(`Mayores de 21: ${alumnosMayores21.length}`);


// PASO 2 · Con map, convierte cada alumno en una frase y escribe las cinco.
//   Ana tiene 20 años
//   Luis tiene 23 años ...
const frasesAlumnos = alumnos.map(
  ({ nombre, edad }) => `${nombre} tiene ${edad} años`,
);
console.log(frasesAlumnos);


// PASO 3 · Termina la función ficha: si notas es undefined, devuelve «Luis: sin notas»;
//   si no, «Ana: media 8.17». La función media ya está hecha.
const media = (notas: number[]): number => {
  let suma = 0;
  for (const nota of notas) {
    suma = suma + nota;
  }
  return suma / notas.length;
};

const ficha = ({ nombre, notas }: Alumno): string => {
  return notas === undefined
    ? `${nombre}: sin notas`
    : `${nombre}: media ${media(notas).toFixed(2)}`;
};
console.log(alumnos.map(ficha));


// SI TE SOBRA TIEMPO · Encadena filter y map para escribir: DAM: Ana, Marta, Lucía
//   Pista: un array de textos se une con .join(", ")
const nombresDAM = alumnos
  .filter((alumno) => alumno.curso === "DAM")
  .map((alumno) => alumno.nombre)
  .join(", ");
console.log(`DAM: ${nombresDAM}`);

// Ejercicio 1 · Parte A · Variables, tipos y template strings
// Ejecutar: node src/01-tipos.ts        Revisar los tipos: npm run check

console.log("── Ejercicio 1 · Parte A ──");

// RETO 1 · Declara tres constantes CON EL TIPO ESCRITO:
//   nombre (string), edad (number) y esEstudiante (boolean)
const nombre: string = "Ana";
const edad: number = 20;
const esEstudiante: boolean = true;

// RETO 2 · Escríbelas con console.log y un template string (comillas invertidas ` `):
//   Me llamo Ana, tengo 20 años. ¿Estudiante? true
console.log(`Me llamo ${nombre}, tengo ${edad} años. ¿Estudiante? ${esEstudiante}`);

// RETO 3 · Declara con let un contador de piezas que empiece en 0, súmale 3 y escríbelo:
//   Piezas montadas: 3
//   Después cambia let por const y ejecuta npm run check. ¿Qué error sale? Vuelve a dejar let.
let piezas: number = 0;
piezas += 3;
console.log(`Piezas montadas: ${piezas}`);

// RETO 4 · Inferencia: declara let ciudad = "Jaén" SIN escribir el tipo y cámbiala a "Granada".
//   Prueba también ciudad = 23 y ejecuta npm run check: ¿qué tipo ha deducido TypeScript?
//   Quita esa línea y termina escribiendo:
//   Ana estudia en Granada. Dentro de un año tendrá 21 años
let ciudad = "Jaén";
ciudad = "Granada";
console.log(`${nombre} estudia en ${ciudad}. Dentro de un año tendrá ${edad + 1} años`);

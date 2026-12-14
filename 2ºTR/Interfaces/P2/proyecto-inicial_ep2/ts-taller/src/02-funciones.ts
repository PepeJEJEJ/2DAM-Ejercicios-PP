// Ejercicio 1 · Parte B · Funciones flecha, if, for y ===
// Ejecutar: node src/02-funciones.ts    Revisar los tipos: npm run check

console.log("── Ejercicio 1 · Parte B ──");

// RETO 5 · Función flecha presentar(nombre: string, edad: number, esEstudiante: boolean): string
//   Si esEstudiante es true, devuelve «Soy Ana, tengo 20 años y estudio»; si no, «… y trabajo».
//   Pruébala con ("Ana", 20, true) y con ("Max", 58, false).
//   En Java sería: public String presentar(String nombre, int edad, boolean esEstudiante) { … }
const presentar = (nombre: string, edad: number, esEstudiante: boolean): string => {
  if (esEstudiante) {
    return `Soy ${nombre}, tengo ${edad} años y estudio`;
  } else {
    return `Soy ${nombre}, tengo ${edad} años y trabajo`;
  }
};
console.log(presentar("Ana", 20, true));
console.log(presentar("Max", 58, false));

// RETO 6 · Función flecha doble(n: number): number en UNA línea, sin llaves ni return:
//   El doble de 21 es 42
const doble = (n: number): number => n * 2;
console.log(`El doble de 21 es ${doble(21)}`);

// RETO 7 · Función flecha imprimirTabla(n: number): void
//   Si n es mayor que 10, escribe «La tabla del 12 no la hago: solo hasta el 10».
//   Si no, escribe «Tabla del 7:» y la tabla con un for: 7 x 1 = 7 … 7 x 10 = 70
//   Pruébala con 7 y con 12.
const imprimirTabla = (n: number): void => {
  if (n > 10) {
    console.log(`La tabla del ${n} no la hago: solo hasta el 10`);
    return;
  }
  console.log(`Tabla del ${n}:`);
  for (let i = 1; i <= 10; i++) {
    const resultado = n * i;
    const marcaPar = resultado % 2 === 0 ? "  <<<-Par" : "";
    console.log(`${n} x ${i} = ${resultado}${marcaPar}`);
  }
};
imprimirTabla(7);
imprimirTabla(12);

// RETO 8 · Dentro del for, con ===, añade «  <<<-Par» a los resultados pares (resultado % 2 === 0).


// RETO 9 · Rómpelo: llama a presentar("Ana", 20) y a imprimirTabla("7").
//   Ejecuta npm run check, lee los dos errores y vuelve a dejarlo bien.

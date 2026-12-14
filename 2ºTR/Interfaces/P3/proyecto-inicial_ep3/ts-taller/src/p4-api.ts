// PRÁCTICA 4 · Pedir datos con async y await
// Ejecutar: node src/p4-api.ts

const API = "https://jsonplaceholder.typicode.com/users";
// ¿Sin Internet? En otra terminal, ejecuta npm run api, y cambia la línea de arriba por esta:
// const API = "http://localhost:3000/users";

interface UsuarioApi {
  id: number;
  name: string;
  address: { city: string };
}

// ════════════════ JUNTOS ════════════════
const prueba = fetch(`${API}/1`);
console.log(prueba); // ¿Salen los datos?

// A · Una función async que espera los datos de un usuario



// ════════════════ TÚ ════════════════
// PASO 1 · Escribe la función async cargarUsuarios: pide API, convierte con .json()
//   y escribe cuántos han llegado. No olvides llamarla.
//   Han llegado 10 usuarios


// PASO 2 · Dentro de la misma función, escribe solo los nombres, con map.
//   Leanne Graham
//   Ervin Howell ...


// PASO 3 · Debajo de la llamada a cargarUsuarios(), escribe console.log("Última línea del fichero").
//   ¿Sale la última? ¿Por qué?


// SI TE SOBRA TIEMPO · Escribe también la ciudad: Leanne Graham vive en Gwenborough

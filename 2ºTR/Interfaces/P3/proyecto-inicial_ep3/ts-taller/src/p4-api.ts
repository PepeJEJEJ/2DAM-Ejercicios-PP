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
async function cargarUsuario(id: number): Promise<UsuarioApi> {
  const respuesta = await fetch(`${API}/${id}`);
  if (!respuesta.ok) {
    throw new Error(`Error al pedir el usuario ${id}: ${respuesta.status}`);
  }
  return await respuesta.json();
}
cargarUsuario(1)
  .then((usuario) => console.log(`Usuario cargado: ${usuario.name}`))
  .catch((error: unknown) => {
    console.error("No se pudo cargar el usuario:", error);
  });


// ════════════════ TÚ ════════════════
// PASO 1 · Escribe la función async cargarUsuarios: pide API, convierte con .json()
//   y escribe cuántos han llegado. No olvides llamarla.
//   Han llegado 10 usuarios
async function cargarUsuarios(): Promise<void> {
  const respuesta = await fetch(API);
  if (!respuesta.ok) {
    throw new Error(`Error al pedir usuarios: ${respuesta.status}`);
  }
  const usuarios: UsuarioApi[] = await respuesta.json();
  console.log(`Han llegado ${usuarios.length} usuarios`);

  // PASO 2 · Dentro de la misma función, escribe solo los nombres, con map.
  console.log(usuarios.map((usuario) => usuario.name));

  // SI TE SOBRA TIEMPO · Escribe también la ciudad.
  console.log(
    usuarios.map((usuario) => `${usuario.name} vive en ${usuario.address.city}`),
  );
}

cargarUsuarios().catch((error: unknown) => {
  console.error("No se pudieron cargar los usuarios:", error);
});
console.log("Última línea del fichero");

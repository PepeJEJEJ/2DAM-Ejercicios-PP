// PRÁCTICA 3 · Datos que pueden faltar
// Ejecutar: node src/p3-opcionales.ts    Revisar los tipos: npm run check

// ════════════════ JUNTOS ════════════════
interface Pieza {
  nombre: string;
  estante?: { pasillo: number; letra: string }; // no todas están colocadas
}
const rueda: Pieza = { nombre: "Rueda", estante: { pasillo: 3, letra: "B" } };
const ventana: Pieza = { nombre: "Ventana" };
console.log(rueda, ventana);

// A · ¿Qué pasa al leer ventana.estante.letra?
// Provoca un error: estante es undefined y no se puede leer su propiedad letra.


// B · Leer sin romper, con ?.
const letraVentana = ventana.estante?.letra;
console.log(letraVentana);


// C · Un valor por defecto, con ??
const ubicacionVentana = ventana.estante?.letra ?? "Sin colocar";
console.log(ubicacionVentana);



// ════════════════ TÚ ════════════════
// PASO 1 · Declara la interfaz Usuario: nombre (string) y domicilio, OPCIONAL, con calle y ciudad.
//   Crea dos usuarios: Laura, que vive en Jaén, e Iván, sin domicilio.
interface Usuario {
  nombre: string;
  domicilio?: { calle: string; ciudad: string };
}

const laura: Usuario = {
  nombre: "Laura",
  domicilio: { calle: "Calle Mayor", ciudad: "Jaén" },
};
const ivan: Usuario = { nombre: "Iván" };


// PASO 2 · Escribe la función ciudadDe(usuario: Usuario): string con ?. y ??
//   Laura vive en Jaén
//   Iván vive en Ciudad desconocida
const ciudadDe = (usuario: Usuario): string =>
  `${usuario.nombre} vive en ${usuario.domicilio?.ciudad ?? "Ciudad desconocida"}`;
console.log(ciudadDe(laura));
console.log(ciudadDe(ivan));


// SI TE SOBRA TIEMPO · Mete a los dos en un array y escribe las mismas frases con map.
const usuarios = [laura, ivan];
console.log(usuarios.map(ciudadDe));

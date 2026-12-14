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


// B · Leer sin romper, con ?.


// C · Un valor por defecto, con ??



// ════════════════ TÚ ════════════════
// PASO 1 · Declara la interfaz Usuario: nombre (string) y domicilio, OPCIONAL, con calle y ciudad.
//   Crea dos usuarios: Laura, que vive en Jaén, e Iván, sin domicilio.


// PASO 2 · Escribe la función ciudadDe(usuario: Usuario): string con ?. y ??
//   Laura vive en Jaén
//   Iván vive en Ciudad desconocida


// SI TE SOBRA TIEMPO · Mete a los dos en un array y escribe las mismas frases con map.

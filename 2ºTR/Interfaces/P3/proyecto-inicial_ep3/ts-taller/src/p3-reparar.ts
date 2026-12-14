// Ejecuta npm run check para comprobar los errores de tipos reparados.
//
// REPARAMOS JUNTOS · Hay 4 fallos: 2 los encuentra npm run check y 2 no.
// Ejecutar: node src/p3-reparar.ts
// Tiene que salir:
//   Colores: ROJO, SIN COLOR
//   En rebajas: Ladrillo 2x4 a 5 €
//   Pedido: 3 piezas
//   Almacén: 2 piezas. Ladrillo 2x4 a 10 €

interface Pieza {
  nombre: string;
  precio: number;
  color?: string;
}

const almacen: Pieza[] = [
  { nombre: "Ladrillo 2x4", precio: 10, color: "rojo" },
  { nombre: "Placa 4x4", precio: 20 },
];

const colores = almacen.map((p) => p.color?.toUpperCase() ?? "SIN COLOR");
console.log(`Colores: ${colores.join(", ")}`);

// En rebajas, el ladrillo cuesta la mitad (el del almacén, no)
const rebajado = { ...almacen[0] };
rebajado.precio = rebajado.precio / 2;
console.log(`En rebajas: ${rebajado.nombre} a ${rebajado.precio} €`);

// El pedido lleva todo el almacén y una rueda más
const pedido = [...almacen];
pedido.push({ nombre: "Rueda", precio: 5 });
console.log(`Pedido: ${pedido.length} piezas`);

console.log(`Almacén: ${almacen.length} piezas. ${almacen[0].nombre} a ${almacen[0].precio} €`);

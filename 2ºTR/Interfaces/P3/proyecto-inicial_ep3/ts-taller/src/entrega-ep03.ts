// ENTREGA · Episodio 3 · Los pedidos de Brick Studio
// Nombre y apellidos:
// Ejecutar: node src/entrega-ep03.ts     Revisar los tipos: npm run check

type Estado = "pendiente" | "enviado";

interface Pedido {
  id: number;
  cliente: string;
  piezas: number;
  estado: Estado;
  direccion?: { ciudad: string }; // no está si lo recogen en la tienda
}

const pedidos: Pedido[] = [
  { id: 1, cliente: "Ana", piezas: 120, estado: "pendiente", direccion: { ciudad: "Jaén" } },
  { id: 2, cliente: "Luis", piezas: 40, estado: "enviado", direccion: { ciudad: "Úbeda" } },
  { id: 3, cliente: "Marta", piezas: 300, estado: "pendiente" },
  { id: 4, cliente: "Pedro", piezas: 75, estado: "pendiente", direccion: { ciudad: "Linares" } },
];
console.log(`Hoy hay ${pedidos.length} pedidos`);

// PASO 1 · Con filter, guarda en pendientes los pedidos sin enviar. Escribe cuántos son.
//   Pendientes: 3
const pendientes = pedidos.filter((pedido) => pedido.estado === "pendiente");
console.log(`Pendientes: ${pendientes.length}`);

// PASO 2 · Escribe la función destino(pedido: Pedido): string, con ?. y ??
//   Devuelve la ciudad o, si no hay dirección, "Recogida en tienda". Todavía no escribe nada.
const destino = (pedido: Pedido): string =>
  pedido.direccion?.ciudad ?? "Recogida en tienda";

// PASO 3 · Con map y tu función destino, convierte pendientes en frases y escríbelas.
//   Ana: 120 piezas, Jaén
//   Marta: 300 piezas, Recogida en tienda
//   Pedro: 75 piezas, Linares
const frasesPendientes = pendientes.map(
  (pedido) => `${pedido.cliente}: ${pedido.piezas} piezas, ${destino(pedido)}`,
);
console.log(frasesPendientes);

// PASO 4 · El pedido de Ana ya ha salido. Con spread, crea copia: igual que pedidos[0],
//   pero con estado "enviado". Escribe el estado de los dos. El original no cambia:
//   Original: pendiente
//   Copia: enviado
const pedidoAnaEnviado: Pedido = { ...pedidos[0], estado: "enviado" };
console.log(`Original: ${pedidos[0].estado}`);
console.log(`Copia: ${pedidoAnaEnviado.estado}`);

// PREGUNTA · Si en el paso 4 escribes  const copia = pedidos[0];  copia.estado = "enviado";
//   ¿qué estado tiene entonces pedidos[0]? ¿Por qué?
// Respuesta: también sería "enviado", porque copia y pedidos[0] apuntarían al mismo objeto.


// SI TE SOBRA TIEMPO · Con map, crea una lista nueva con los cuatro pedidos, pero con el de Ana
//   ya enviado. La lista pedidos no cambia.
const pedidosActualizados = pedidos.map((pedido) =>
  pedido.id === pedidoAnaEnviado.id ? pedidoAnaEnviado : pedido,
);
console.log(pedidosActualizados);

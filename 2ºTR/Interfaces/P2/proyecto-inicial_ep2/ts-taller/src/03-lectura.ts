// Lectura · El inventario de Brick Studio
// 1. ANTES de ejecutarlo, apunta en una hoja qué crees que va a salir por pantalla.
// 2. Ejecútalo (node src/03-lectura.ts) y compara.
// 3. Encima de cada bloque, escribe un comentario // que diga qué hace y cómo sería en Java.

const almacen: string = "Brick Studio";
const piezasPorCaja: number = 24;
const hayPedido: boolean = true;

let cajas = 3;

const totalPiezas = (numCajas: number): number => numCajas * piezasPorCaja;

const estado = (total: number): string => {
  if (total === 0) {
    return "vacío";
  } else if (total < 100) {
    return "bajo mínimos";
  }
  return "correcto";
};

cajas = cajas + 2;

const total = totalPiezas(cajas);
console.log(`${almacen}: ${cajas} cajas, ${total} piezas (${estado(total)})`);

const colores: string[] = ["rojo", "azul", "amarillo"];
for (const color of colores) {
  console.log(`- Ladrillo ${color}`);
}

for (let i = 1; i <= cajas; i++) {
  if (i % 2 === 0) {
    console.log(`Caja ${i}: revisar`);
  }
}

if (hayPedido) {
  console.log("Hay un pedido pendiente");
}

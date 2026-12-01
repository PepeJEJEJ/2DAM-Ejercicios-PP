// Instala Node.js desde la terminal: winget install OpenJS.NodeJS.LTS

const nombre = "Jose";
console.log(`Hola, ${nombre}! Esto lo ejecuta Node${process.version}`);
for (let i = 0; i < 5; i++) {
    console.log(`Pieza: ${i} montada`);
}

console.log("hay Document?", typeof document);

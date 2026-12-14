// API de repuesto para la práctica 4: los mismos usuarios que jsonplaceholder, sin Internet.
// Arrancar: npm run api        Parar: Ctrl+C
import { createServer } from "node:http";
import { readFileSync } from "node:fs";

const usuarios = JSON.parse(readFileSync(new URL("./usuarios.json", import.meta.url), "utf8"));

createServer((peticion, respuesta) => {
  const [, recurso, id] = peticion.url.split("/");
  const datos = recurso !== "users" ? undefined : id ? usuarios.find((u) => u.id === Number(id)) : usuarios;
  // Espera un poco, como haría un servidor de verdad
  setTimeout(() => {
    respuesta.writeHead(datos ? 200 : 404, { "Content-Type": "application/json; charset=utf-8" });
    respuesta.end(JSON.stringify(datos ?? {}));
  }, 800);
}).listen(3000, "127.0.0.1", () => console.log("API de repuesto en http://localhost:3000/users  (Ctrl+C para parar)"));

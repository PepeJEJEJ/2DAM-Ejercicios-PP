import { useState } from 'react'
import './App.css'

// Gestor de Piezas 2.0 · la versión web del antiguo programa en Java Swing.
// En el episodio 1 solo se tocan este fichero, App.css e index.html.
// Busca los comentarios «RETO» y haz los cambios con el servidor (npm run dev) en marcha.

function App() {
  // Estado: el número de piezas montadas. Cómo funciona se verá en el episodio 3.
  const [piezas, setPiezas] = useState(0)

  return (
    <div className="estudio">
      <header className="cabecera">
        <span className="logo" aria-hidden="true"></span>
        {/* RETO 1: cambia el título y pon tu nombre: «Taller de ...» */}
        <h1>Taller de Pepe</h1>
        <span className="insignia">versión web</span>
      </header>

      <main className="contenido">
        <section className="tarjeta">
          <h2>Pieza del día</h2>
          <p className="pieza">Ladrillo 2×4 rojo</p>
          <p className="contador">
            Piezas montadas: <strong>{piezas}</strong>
          </p>

          {/* RETO 4: añade a esta barra los botones «Desmontar −1» y «Reiniciar» */}
          <div className="barra">
            <button onClick={() => setPiezas(piezas + 1)}>Montar +1</button>
            <button onClick={() => setPiezas(piezas - 1)} disabled={piezas === 0}>
              Desmontar -1
            </button>
            <button onClick={() => setPiezas(0)} disabled={piezas === 0}>
              Reiniciar
            </button>
          </div>
        </section>

        <section className="tarjeta">
          <h2>Hoja de ruta</h2>
          <ul className="ruta">
            <li>1.º trimestre: Java y Swing, en el escritorio</li>
            <li>Episodio 1: Node, NPM y Vite</li>
            <li>Episodio 2: TypeScript</li>
          </ul>
        </section>
      </main>

      <footer className="pie">
        Hecho con Vite, React y TypeScript ·{' '}
        <a href="https://vite.dev/guide/" target="_blank" rel="noreferrer">
          Guía de Vite
        </a>
      </footer>
    </div>
  )
}

export default App

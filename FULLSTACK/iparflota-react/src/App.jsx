import { useState, useEffect } from 'react';
import './App.css'

function App() {
  const [vehiculos, setVehiculos] = useState([]);
  const [marca, setMarca] = useState('');

  useEffect(() => {
    (async () => {
      const url = marca ? 'http://localhost:8080/api/v1/vehiculos/buscar/marca?texto=' + marca 
                        : 'http://localhost:8080/api/v1/vehiculos';

      const respuesta = await fetch(url);
      setVehiculos(await respuesta.json());
    })();
  }, [marca]);

  return (
    <div class="h-100 d-flex flex-column justify-content-between">
      <nav class="navbar navbar-expand-lg bg-dark" data-bs-theme="dark">
        <div class="container-fluid">
          <a class="navbar-brand" href="#">IparFlota</a>
          <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
          </button>
          <div class="collapse navbar-collapse" id="navbarSupportedContent">
            <ul class="navbar-nav me-auto mb-2 mb-lg-0">
              <li class="nav-item">
                <a class="nav-link" href="#">Principal</a>
              </li>
            </ul>
            <form class="navbar-nav mb-2 mb-lg-0">
              <input name="marca" placeholder="Marca" value={marca} onChange={e => setMarca(e.target.value)} />
            </form>
            <form class="navbar-nav ms-auto mb-2 mb-lg-0">
              <select name="estado">
                <option value="-1" selected>SIN FILTRO</option>
                <option value="0">Disponible</option>
                <option value="1">Alquilado</option>
                <option value="2">Vendido</option>
              </select>
            </form>
          </div>
        </div>
      </nav>

      <main class="container">
        <div class="row row-cols-1 row-cols-md-3 g-4">

          {vehiculos.map(v => <div class="col">
            <div class="card h-100">
              <img src={`http://localhost:8080/fotos/${v.id}.jpg`} class="card-img-top" alt="..." />
              <div class="card-body">
                <h5 class="card-title">{v.matricula}</h5>
                <p class="card-text">{v.marca} {v.modelo}</p>
              </div>
              <div class="card-footer">
                <small class="text-body-secondary">{v.estado}</small>
              </div>
            </div>
          </div>)}

        </div>
      </main>

      <footer class="p-2 text-bg-dark">
        &copy; 2026 Javier Lete
      </footer>
    </div>
  )
}

export default App

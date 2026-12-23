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
    <div className="h-100 d-flex flex-column justify-content-between">
      <nav className="navbar navbar-expand-lg bg-dark" data-bs-theme="dark">
        <div className="container-fluid">
          <a className="navbar-brand" href="#">IparFlota</a>
          <button className="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
            <span className="navbar-toggler-icon"></span>
          </button>
          <div className="collapse navbar-collapse" id="navbarSupportedContent">
            <ul className="navbar-nav me-auto mb-2 mb-lg-0">
              <li className="nav-item">
                <a className="nav-link" href="#">Principal</a>
              </li>
            </ul>
            <form className="navbar-nav mb-2 mb-lg-0">
              <input name="marca" placeholder="Marca" value={marca} onChange={e => setMarca(e.target.value)} />
            </form>
            <form className="navbar-nav ms-auto mb-2 mb-lg-0">
              <select name="estado" defaultValue={-1}>
                <option value="-1">SIN FILTRO</option>
                <option value="0">Disponible</option>
                <option value="1">Alquilado</option>
                <option value="2">Vendido</option>
              </select>
            </form>
          </div>
        </div>
      </nav>

      <main className="container">
        <div className="row row-cols-1 row-cols-md-3 g-4">

          {vehiculos.map(v => <div key={v.id} className="col">
            <div className="card h-100">
              <img src={`http://localhost:8080/fotos/${v.id}.jpg`} className="card-img-top" alt="..." />
              <div className="card-body">
                <h5 className="card-title">{v.matricula}</h5>
                <p className="card-text">{v.marca} {v.modelo}</p>
              </div>
              <div className="card-footer">
                <small className="text-body-secondary">{v.estado}</small>
              </div>
            </div>
          </div>)}

        </div>
      </main>

      <footer className="p-2 text-bg-dark">
        &copy; 2026 Javier Lete
      </footer>
    </div>
  )
}

export default App

import { useState } from 'react';
import './App.css'
import { NavLink, Outlet } from 'react-router';
import { borrarToken, tokenPayload } from './token';

function App() {
  const [marca, setMarca] = useState('');
  const [usuario, setUsuario] = useState(() => {
    const payload = tokenPayload();
    return payload?.nombre ?? payload?.sub ?? '';
  });

  function cerrarSesion() {
    borrarToken();
    setUsuario('');
  }

  return (
    <div className="h-100 d-flex flex-column justify-content-between">
      <nav className="navbar navbar-expand-sm bg-dark" data-bs-theme="dark">
        <div className="container-fluid">
          <a className="navbar-brand" href="#">IparFlota</a>
          <button className="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
            <span className="navbar-toggler-icon"></span>
          </button>
          <div className="collapse navbar-collapse" id="navbarSupportedContent">
            <ul className="navbar-nav me-auto mb-2 mb-sm-0">
              <li className="nav-item">
                <NavLink className="nav-link" to="/">Principal</NavLink>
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
            <ul className="navbar-nav ms-auto mb-2 mb-sm-0">
              <li className="navbar-text">{usuario}</li>
              <li className="nav-item">
                {usuario ? 
                  <a className="nav-link" href="#" onClick={cerrarSesion}>Cerrar sesión</a> :
                  <NavLink className="nav-link" to="/login">Iniciar sesión</NavLink>
                }
              </li>
            </ul>
          </div>
        </div>
      </nav>

      <main className="container">
        <Outlet context={{ marca, setUsuario }} />
      </main>

      <footer className="p-2 text-bg-dark">
        &copy; 2026 Javier Lete
      </footer>
    </div>
  )
}

export default App

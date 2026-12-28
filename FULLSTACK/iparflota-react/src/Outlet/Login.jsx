import { useState } from "react";
import { useOutletContext, useNavigate } from "react-router";
import { guardarToken, tokenPayload } from "../token";

export function Login() {
    const { setUsuario } = useOutletContext();
    const [error, setError] = useState('');
    const navigate = useNavigate();

    async function login(e) {
        e.preventDefault();
        setError('');

        const form = e.target;
        const usuario = {
            username: form.email.value,
            password: form.password.value,
        }

        try {
            const respuesta = await fetch('http://localhost:8080/api/v1/auth/token', {
                method: 'POST',
                body: JSON.stringify(usuario),
                headers: {
                    'Content-type': 'application/json'
                }
            });

            if (!respuesta.ok) {
                throw new Error('No se pudo iniciar sesión. Comprueba tus credenciales.');
            }

            const objeto = await respuesta.json();
            if (!objeto.token) {
                throw new Error('El servidor no devolvió un token.');
            }

            guardarToken(objeto.token);
            const payload = tokenPayload();
            setUsuario(payload?.nombre ?? payload?.sub ?? '');

            // Redirigir a la página principal después de iniciar sesión con React Router
            navigate('/');
        } catch (error) {
            setError(error instanceof Error ? error.message : 'Error al iniciar sesión.');
        }
    }

    return <form onSubmit={login}>
        <div className="row mb-3">
            <label htmlFor="email" className="col-sm-2 col-form-label">Email</label>
            <div className="col-sm">
                <input type="email" className="form-control" id="email" name="email" />
            </div>
        </div>
        <div className="row mb-3">
            <label htmlFor="password" className="col-sm-2 col-form-label">Contraseña</label>
            <div className="col-sm">
                <input type="password" className="form-control" id="password" name="password" />
            </div>
        </div>

        <button type="submit" className="btn btn-primary">Iniciar sesión</button>
        {error && <p role="alert" className="text-danger mt-3">{error}</p>}
    </form>;
}
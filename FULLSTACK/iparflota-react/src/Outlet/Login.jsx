import { guardarToken, tokenPayload } from "../token";

export function Login() {
    function login(e) {
        e.preventDefault();

        const form = e.target;

        const usuario = {
            username: form.email.value,
            password: form.password.value,
        }

        console.log(usuario);

        fetch('http://localhost:8080/api/v1/auth/token', {
            method: 'POST',
            body: JSON.stringify(usuario),
            headers: {
                'Content-type': 'application/json'
            }
        }).then(
            respuesta => respuesta.json()
        ).then(
            objeto => {
                guardarToken(objeto.token);

                console.log(tokenPayload());
            }
        );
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
    </form>;
}
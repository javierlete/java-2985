export function Login() {
    return <form>
        <div className="row mb-3">
            <label htmlFor="email" className="col-sm-2 col-form-label">Email</label>
            <div className="col-sm">
                <input type="email" className="form-control" id="email" />
            </div>
        </div>
        <div className="row mb-3">
            <label htmlFor="password" className="col-sm-2 col-form-label">Contraseña</label>
            <div className="col-sm">
                <input type="password" className="form-control" id="password" />
            </div>
        </div>

        <button type="submit" className="btn btn-primary">Iniciar sesión</button>
    </form>;
}
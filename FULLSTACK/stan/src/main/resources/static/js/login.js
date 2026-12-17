import { setToken } from './token.js';

const AUTH_URL = 'http://localhost:8080/api/v2/auth/token';
const AUTH_METODO = 'POST';

const form = document.querySelector('form');

form.addEventListener('submit', async e => {
    e.preventDefault();

    const credenciales = {
        username: form.email.value,
        password: form.password.value
    };

    console.log(credenciales);

    const respuesta = await fetch(AUTH_URL, {
        method: AUTH_METODO,
        body: JSON.stringify(credenciales),
        headers: {
            'Content-type': 'application/json'
        }
    });

    console.log(respuesta);

    if (respuesta.status === 401) {
        alert('Credenciales incorrectas');
        return;
    }

    const objetoToken = await respuesta.json();

    console.log(objetoToken);

    const token = objetoToken.token;

    setToken(token);

    console.log(token);

    const partes = token.split('.');

    const cabecera = JSON.parse(atob(partes[0]));

    const carga = JSON.parse(atob(partes[1]));

    console.log(cabecera, carga);

    location.href = 'usuario.html';
});
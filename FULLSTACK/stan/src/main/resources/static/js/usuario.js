import { getToken, getUsuario } from './token.js';

if (!getToken()) {
    location.href = 'login.html';
}

const usuario = getUsuario();

const nombre = document.querySelector('#nombre');
nombre.textContent = usuario.nombre;

const respuesta = await fetch(`http://localhost:8080/api/v2/usuarios/${usuario.id}/juegos`, {
	headers: {
		'Authorization': `Bearer ${getToken()}`
	}
});
const juegos = await respuesta.json();

const lista = document.querySelector('#juegos');

for (const juego of juegos) {
    const li = document.createElement('li');
    li.textContent = juego.nombre;
    lista.appendChild(li);
}
import { getToken, getNombre } from './token.js';

const URL_JUEGOS = 'http://localhost:8080/api/v2/admin/juegos';

const tbody = document.querySelector('tbody');
const form = document.querySelector('form');

const usuario = document.querySelector('#usuario');

usuario.textContent = getNombre();

form.style.display = 'none';

globalThis.listar = async url => {
    const respuesta = await fetch(url, {
        headers: {
            Authorization: 'Bearer ' + getToken()
        }
    });

    if (respuesta.status === 401 || respuesta.status === 403) {
        location.href = 'login.html';
        return;
    }

    const resultado = await respuesta.json();

    const juegos = resultado.content;

    tbody.innerHTML = '';

    for (const juego of juegos) {
        const tr = document.createElement('tr');

        tr.innerHTML = `
			<td>${juego.nombre}</td>
			<td>${juego.precio}</td>
			<td>
				<a href="javascript:editar(${juego.id})">Editar</a>
				<a href="javascript:borrar(${juego.id})">Borrar</a>
			</td>`;

        tbody.appendChild(tr);
    }
}

globalThis.insertar = () => {
    form.style.display = null;
}

globalThis.editar = id => {
    insertar();
}

globalThis.borrar = async id => {
    const respuesta = await fetch(`${URL_JUEGOS}/${id}`, { method: 'DELETE' });

    console.log(respuesta);

    listar(URL_JUEGOS);
}

await globalThis.listar(URL_JUEGOS + '?tamanio=1000');

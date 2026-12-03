const tbody = document.querySelector('tbody');

await listar('http://localhost:8080/api/v2/juegos?tamanio=1000');

async function listar(url) {
    const respuesta = await fetch(url);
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
	alert('INSERTAR');
}

globalThis.editar = id => {
	alert('EDITAR ' + id);
}

globalThis.borrar = id => {
	alert('BORRAR ' + id);
}
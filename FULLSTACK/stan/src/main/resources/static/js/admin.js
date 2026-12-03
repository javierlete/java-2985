let vinculos;

const tbody = document.querySelector('tbody');

await listar('http://localhost:8080/api/v1/juegos?size=2000000000');

async function listar(url) {
    const respuesta = await fetch(url);
    const resultado = await respuesta.json();

    const pagina = resultado.page;
    const juegos = resultado._embedded.juegos;

    vinculos = resultado._links;

    console.log(pagina);
    console.log(vinculos);

    tbody.innerHTML = '';

    for (const juego of juegos) {
        const tr = document.createElement('tr');

        tr.innerHTML = `
			<td>${juego.nombre}</td>
			<td>${juego.precio}</td>
			<td>
				<a href="#">Editar</a>
				<a href="#">Borrar</a>
			</td>`;

        tbody.appendChild(tr);
    }
}

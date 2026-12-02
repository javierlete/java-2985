let vinculos;

const listadoJuegos = document.querySelector('#listado-juegos');

document.querySelector('#primero').addEventListener('click', () => vinculos.first && listar(vinculos.first.href));
document.querySelector('#anterior').addEventListener('click', () => vinculos.prev && listar(vinculos.prev.href));
document.querySelector('#siguiente').addEventListener('click', () => vinculos.next && listar(vinculos.next.href));
document.querySelector('#ultimo').addEventListener('click', () => vinculos.last && listar(vinculos.last.href));

await listar('http://localhost:8080/api/v1/juegos');

async function listar(url) {
    const respuesta = await fetch(url);
    const resultado = await respuesta.json();

    const pagina = resultado.page;
    const juegos = resultado._embedded.juegos;

    vinculos = resultado._links;

    console.log(pagina);
    console.log(vinculos);

    listadoJuegos.innerHTML = '';

    for (const juego of juegos) {
        const li = document.createElement('li');

        li.innerText = `${juego.nombre}: ${juego.precio}`;

        listadoJuegos.appendChild(li);
    }
}

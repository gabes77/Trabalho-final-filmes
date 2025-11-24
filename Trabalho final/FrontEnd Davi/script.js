const addFilmForm = document.getElementById('addFilmForm');
const getAllFilmsBtn = document.getElementById('getAllFilmsBtn');
const filmTableBody = document.querySelector('#FilmsTable tbody');

addFilmForm.addEventListener('submit', function(event) {
    event.preventDefault();

    const titulo = document.getElementById('titulo').value;
    const diretor = document.getElementById('diretor').value;
    const ano = Number(document.getElementById('ano').value);
    const genero = document.getElementById('genero').value;
    const classificacao = document.getElementById('classificacao').value.toString();
    const duracao = Number(document.getElementById('duracao').value);

    fetch('http://localhost:8081/filmes/add', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            titulo: titulo,
            diretor: diretor,
            anoLancamento: ano,
            genero: genero,
            classificacao: classificacao,
            duracao: duracao
        })
    })
    .then(response => response.json())
    .then(filme => {
        alert("Filme adicionado: " + filme.titulo);
        addFilmForm.reset();
    })
    .catch(error => {
        console.error('Erro no POST:', error);
    });
});

getAllFilmsBtn.addEventListener('click', function() {
    fetch('http://localhost:8081/filmes/all')
    .then(response => response.json())
    .then(films => {

        filmTableBody.innerHTML = '';

        films.forEach(film => {
            const row = document.createElement('tr');

            row.innerHTML = `
                <td>${film.id}</td>
                <td>${film.titulo}</td>
                <td>${film.diretor}</td>
                <td>${film.anoLancamento}</td>
                <td>${film.genero}</td>
                <td>${film.classificacao}</td>
                <td>${film.duracao}</td>
            `;

            filmTableBody.appendChild(row);
        });
    })
    .catch(error => {
        console.error('Erro no GET:', error);
    });
});

const filtroGenero = document.getElementById("filtroGenero");

filtroGenero.addEventListener("change", function () {

    const generoSeleccionado = this.value;

    const artistas = document.querySelectorAll(".card-spotify.artista");

    artistas.forEach((artista) => {

        const genero = artista.dataset.genero;

        if (
            generoSeleccionado === "todos" ||
            genero === generoSeleccionado
        ) {
            artista.style.display = "block";
        } else {
            artista.style.display = "none";
        }
    });
});
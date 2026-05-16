const filtroGeneroArtista = document.getElementById("filtroGeneroArtista");

if (filtroGeneroArtista) {
  filtroGeneroArtista.addEventListener("change", function () {
    const generoSeleccionado = this.value;
    const artistas = document.querySelectorAll("#artistas .card-spotify.artista");

    artistas.forEach((artista) => {
      const genero = artista.dataset.genero;

      if (generoSeleccionado === "todos" || genero === generoSeleccionado) {
        artista.style.display = "block";
      } else {
        artista.style.display = "none";
      }
    });
  });
}
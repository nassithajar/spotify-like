// ================= ARTISTAS =================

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



// ================= ALBUMES =================

const filtroAlbum = document.getElementById("filtroAlbum");

if (filtroAlbum) {

  filtroAlbum.addEventListener("change", function () {

    const anioSeleccionado = this.value;

    const albumes = document.querySelectorAll("#albumes .card-spotify");

    albumes.forEach((album) => {

      const anio = album.dataset.anio;

      if (anioSeleccionado === "todos" || anio === anioSeleccionado) {

        album.style.display = "block";

      } else {

        album.style.display = "none";

      }

    });

  });

}



// ================= PODCASTS =================

const filtroPodcast = document.getElementById("filtroPodcast");

if (filtroPodcast) {

  filtroPodcast.addEventListener("change", function () {

    const generoSeleccionado = this.value;

    const podcasters = document.querySelectorAll("#podcasters .card-spotify");

    podcasters.forEach((podcast) => {

      const genero = podcast.dataset.genero;

      if (generoSeleccionado === "todos" || genero === generoSeleccionado) {

        podcast.style.display = "block";

      } else {

        podcast.style.display = "none";

      }

    });

  });

}
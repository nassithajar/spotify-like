document.addEventListener("DOMContentLoaded", () => {
    activarFiltroArtistas();
    activarFiltroAlbumes();
    activarFiltroCanciones();
    activarFiltroPodcasts();
});

function activarFiltroArtistas() {
    const filtro = document.getElementById("filtroGeneroArtista");
    const artistas = document.querySelectorAll("#artistas .card-spotify");

    if (!filtro) return;

    filtro.addEventListener("change", () => {
        const generoSeleccionado = filtro.value;

        artistas.forEach((artista) => {
            const generoArtista = artista.dataset.genero;

            if (generoSeleccionado === "todos" || generoArtista === generoSeleccionado) {
                artista.classList.remove("oculto");
            } else {
                artista.classList.add("oculto");
            }
        });
    });
}

function activarFiltroAlbumes() {
    const filtro = document.getElementById("filtroAnioAlbum");
    const albumes = document.querySelectorAll("#albumes .card-spotify");

    if (!filtro) return;

    filtro.addEventListener("change", () => {
        const anioSeleccionado = filtro.value;

        albumes.forEach((album) => {
            const anioAlbum = parseInt(album.dataset.anio);

            if (
                anioSeleccionado === "todos" ||
                anioAlbum === parseInt(anioSeleccionado) ||
                (anioSeleccionado === "anteriores" && anioAlbum < 2023)
            ) {
                album.classList.remove("oculto");
            } else {
                album.classList.add("oculto");
            }
        });
    });
}

function activarFiltroCanciones() {
    const filtro = document.getElementById("filtroDuracionCancion");
    const canciones = document.querySelectorAll("#canciones .card-spotify");

    if (!filtro) return;

    filtro.addEventListener("change", () => {
        const duracionSeleccionada = filtro.value;

        canciones.forEach((cancion) => {
            const duracionTexto = cancion.dataset.duracion;
            const segundos = obtenerSegundos(duracionTexto);

            if (
                duracionSeleccionada === "todos" ||
                (duracionSeleccionada === "corta" && segundos < 180) ||
                (duracionSeleccionada === "media" && segundos >= 180 && segundos <= 240) ||
                (duracionSeleccionada === "larga" && segundos > 240)
            ) {
                cancion.classList.remove("oculto");
            } else {
                cancion.classList.add("oculto");
            }
        });
    });
}

function obtenerSegundos(duracion) {
    if (!duracion) return 0;

    duracion = duracion.trim();

    if (duracion.includes(":")) {
        const partes = duracion.split(":");
        const minutos = parseInt(partes[0], 10);
        const segundos = parseInt(partes[1], 10);

        return minutos * 60 + segundos;
    }

    return parseInt(duracion, 10);
}

function activarFiltroPodcasts() {
    const filtro = document.getElementById("filtroGeneroPodcast");
    const podcasts = document.querySelectorAll("#podcasters .card-spotify");

    if (!filtro) return;

    filtro.addEventListener("change", () => {
        const generoSeleccionado = filtro.value;

        podcasts.forEach((podcast) => {
            const generoPodcast = podcast.dataset.genero;

            if (generoSeleccionado === "todos" || generoPodcast === generoSeleccionado) {
                podcast.classList.remove("oculto");
            } else {
                podcast.classList.add("oculto");
            }
        });
    });
}
// Audio que se esta reproduciendo en el catalogo
let audioCatalogo = new Audio();
let botonCatalogoActual = null;

// Reproduce una cancion desde el catalogo
function reproducirCancionCatalogo(boton) {
    const tarjeta = boton.parentNode.parentNode;
    const audio = tarjeta.dataset.audio;
    const rutaAudio = "../../Multi/" + audio;

    if (audio === "") {
        alert("No hay audio disponible para esta cancion");
    } else {
        if (botonCatalogoActual === boton && audioCatalogo.paused === false) {
            audioCatalogo.pause();
            boton.textContent = "▶";
            tarjeta.classList.remove("cancion-activa");
        } else {
            pararCancionCatalogo();

            audioCatalogo = new Audio(rutaAudio);
            audioCatalogo.play();

            boton.textContent = "⏸";
            tarjeta.classList.add("cancion-activa");
            botonCatalogoActual = boton;
        }
    }
}

// Para la cancion anterior del catalogo
function pararCancionCatalogo() {
    if (botonCatalogoActual !== null) {
        botonCatalogoActual.textContent = "▶";

        const tarjetaAnterior = botonCatalogoActual.parentNode.parentNode;
        tarjetaAnterior.classList.remove("cancion-activa");
    }

    audioCatalogo.pause();
}
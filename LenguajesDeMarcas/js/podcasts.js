const params = new URLSearchParams(window.location.search);
const idPodcaster = params.get("id");
const contenedor = document.getElementById("contenedor-podcasts");

let audioPodcastActual = new Audio();
let podcastActual = null;

fetch("../data/xml/datos.xml")
  .then((r) => r.text())
  .then((textoXML) => {
    const xml = new DOMParser().parseFromString(textoXML, "text/xml");
    const podcasters = xml.getElementsByTagName("podcaster");

    let seleccionado = null;

    for (let podcaster of podcasters) {
      if (podcaster.getAttribute("id") === idPodcaster) {
        seleccionado = podcaster;
      }
    }

    if (!seleccionado) {
      contenedor.innerHTML = "<h2>Podcaster no encontrado</h2>";
      return;
    }

    mostrarPodcaster(seleccionado);
  });

function texto(elemento, etiqueta) {
  return elemento.getElementsByTagName(etiqueta)[0]?.textContent || "";
}

function convertirDuracion(segundos) {
  const total = parseInt(segundos);
  const minutos = Math.floor(total / 60);
  return minutos + " min";
}

function mostrarPodcaster(podcaster) {
  const nombre = texto(podcaster, "nombre");
  const genero = texto(podcaster, "genero");
  const descripcion = texto(podcaster, "descripcion");
  const imagen = texto(podcaster, "imagen").replace("img/", "../Multi/images/podcasters/");
  const podcasts = podcaster.getElementsByTagName("podcast");

  let htmlPodcasts = "";

  for (let i = 0; i < podcasts.length && i < 2; i++) {
    const podcast = podcasts[i];
    const titulo = texto(podcast, "titulo");
    const img = texto(podcast, "imagen").replace("img/", "../Multi/images/podcasters/");
    const duracion = texto(podcast, "duracion");
    const colaboradores = texto(podcast, "colaboradores");
    const audio = texto(podcast, "audio");

    htmlPodcasts += `
      <article class="card-spotify podcast-card" data-audio="../Multi/${audio}">
        <button class="boton-play-podcast" type="button">▶</button>
        <img src="${img}" alt="${titulo}">
        <h3>${titulo}</h3>
        <p>${convertirDuracion(duracion)}</p>
        <p>${colaboradores}</p>
      </article>
    `;
  }

  contenedor.innerHTML = `
    <section class="pagina-album">
      <div class="hero-album">
        <img src="${imagen}" alt="${nombre}">
        <div>
          <p class="tipo-album">Podcasts</p>
          <h1 class="titulo-album">${nombre}</h1>
          <p class="meta-album">${genero} · ${descripcion}</p>
        </div>
      </div>

      <section style="padding: 32px;">
        <h2 class="subtitulo-seccion">Podcasts</h2>
        <div class="fila-horizontal">
          ${htmlPodcasts}
        </div>
      </section>
    </section>
  `;
}

document.addEventListener("click", function (e) {
  if (!e.target.classList.contains("boton-play-podcast")) return;

  const boton = e.target;
  const card = boton.closest(".podcast-card");
  const rutaAudio = card.dataset.audio;

  if (!rutaAudio || rutaAudio === "../Multi/") {
    alert("No hay audio disponible para este podcast");
    return;
  }

  if (podcastActual === card && !audioPodcastActual.paused) {
    audioPodcastActual.pause();
    boton.textContent = "▶";
    card.classList.remove("podcast-activo");
    return;
  }

  if (podcastActual) {
    podcastActual.classList.remove("podcast-activo");
    const botonAnterior = podcastActual.querySelector(".boton-play-podcast");
    if (botonAnterior) botonAnterior.textContent = "▶";
  }

  audioPodcastActual.pause();
  audioPodcastActual = new Audio(rutaAudio);
  audioPodcastActual.play();

  boton.textContent = "⏸";
  card.classList.add("podcast-activo");
  podcastActual = card;

  audioPodcastActual.addEventListener("ended", function () {
    boton.textContent = "▶";
    card.classList.remove("podcast-activo");
  });
});
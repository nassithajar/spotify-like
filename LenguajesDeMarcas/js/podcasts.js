const params = new URLSearchParams(window.location.search);
const idPodcaster = params.get("id");
const contenedor = document.getElementById("contenedor-podcasts");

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

    htmlPodcasts += `
      <article class="card-spotify">
        <img src="${img}" alt="${titulo}">
        <h3>${titulo}</h3>
        <p>${convertirDuracion(duracion)}</p>
        <p>${texto(podcast, "colaboradores")}</p>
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
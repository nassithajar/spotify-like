const params = new URLSearchParams(window.location.search);
const idArtista = params.get("id");
const contenedor = document.getElementById("contenedor-artista");

fetch("../data/xml/datos.xml")
  .then((respuesta) => respuesta.text())
  .then((textoXML) => {
    const parser = new DOMParser();
    const xml = parser.parseFromString(textoXML, "text/xml");

    const artistas = xml.getElementsByTagName("artista");
    let artistaSeleccionado = null;

    for (let artista of artistas) {
      if (artista.getAttribute("id") === idArtista) {
        artistaSeleccionado = artista;
      }
    }

    if (!artistaSeleccionado) {
      contenedor.innerHTML = "<h2>Artista no encontrado</h2>";
      return;
    }

    mostrarArtista(artistaSeleccionado);
  });

function texto(elemento, etiqueta) {
  return elemento.getElementsByTagName(etiqueta)[0]?.textContent || "";
}

function mostrarArtista(artista) {
  const nombre = texto(artista, "nombre");
  const genero = texto(artista, "genero");
  const descripcion = texto(artista, "descripcion");
  const imagen = texto(artista, "imagen").replace("img/", "../Multi/images/artistas/");
  const albumes = artista.getElementsByTagName("album");

  let htmlAlbumes = "";

  for (let album of albumes) {
    const idAlbum = album.getAttribute("id");
    const titulo = texto(album, "titulo");
    const anio = texto(album, "anio_publicacion");
    const portada = texto(album, "imagen_portada").replace("img/", "../Multi/images/albumes/");
    const canciones = album.getElementsByTagName("cancion").length;

    htmlAlbumes += `
      <a class="card-spotify" href="album.html?id=${idAlbum}">
        <img src="${portada}" alt="${titulo}">
        <h3>${titulo}</h3>
        <p>${anio} · ${canciones} canciones</p>
      </a>
    `;
  }

  contenedor.innerHTML = `
    <section class="pagina-album">
      <div class="hero-album">
        <img src="${imagen}" alt="${nombre}">
        <div>
          <p class="tipo-album">Artista</p>
          <h1 class="titulo-album">${nombre}</h1>
          <p class="meta-album">${genero} · ${descripcion}</p>
        </div>
      </div>

      <div class="controles-album">
        <button class="boton-play-grande">▶</button>
        <button class="boton-icono">＋</button>
        <button class="boton-icono">...</button>
      </div>

      <section style="padding: 0 32px 32px;">
        <h2 class="subtitulo-seccion">Álbumes</h2>
        <div class="fila-horizontal">
          ${htmlAlbumes}
        </div>
      </section>
    </section>
  `;
}
const params = new URLSearchParams(window.location.search);
const idAlbum = params.get("id");
const contenedor = document.getElementById("contenedor-album");

fetch("../data/xml/datos.xml")
  .then((respuesta) => respuesta.text())
  .then((textoXML) => {
    const parser = new DOMParser();
    const xml = parser.parseFromString(textoXML, "text/xml");

    const albumes = xml.getElementsByTagName("album");
    let albumSeleccionado = null;
    let artistaAlbum = "";

    for (let album of albumes) {
      if (album.getAttribute("id") === idAlbum) {
        albumSeleccionado = album;
        artistaAlbum = album.parentNode.parentNode.getElementsByTagName("nombre")[0].textContent;
      }
    }

    if (!albumSeleccionado) {
      contenedor.innerHTML = "<h2>Álbum no encontrado</h2>";
      return;
    }

    mostrarAlbum(albumSeleccionado, artistaAlbum);
  });

function texto(elemento, etiqueta) {
  return elemento.getElementsByTagName(etiqueta)[0]?.textContent || "";
}

function convertirDuracion(segundos) {
  const total = parseInt(segundos);
  const minutos = Math.floor(total / 60);
  const resto = total % 60;
  return minutos + ":" + resto.toString().padStart(2, "0");
}

function mostrarAlbum(album, artista) {
  const titulo = texto(album, "titulo");
  const anio = texto(album, "anio_publicacion");
  const portada = texto(album, "imagen_portada").replace("img/", "../Multi/images/albumes/");
  const canciones = album.getElementsByTagName("cancion");

  let htmlCanciones = "";
  let totalSegundos = 0;

  for (let i = 0; i < canciones.length; i++) {
    const cancion = canciones[i];
    const duracion = texto(cancion, "duracion");
    totalSegundos += parseInt(duracion);

    htmlCanciones += `
      <tr>
        <td class="numero-track">${i + 1}</td>
        <td class="nombre-track">
          <strong>${texto(cancion, "titulo")}</strong>
          <span>${artista}</span>
        </td>
        <td class="duracion-track">${convertirDuracion(duracion)}</td>
      </tr>
    `;
  }

  const minutosTotales = Math.floor(totalSegundos / 60);
  const segundosTotales = totalSegundos % 60;

  contenedor.innerHTML = `
    <section class="pagina-album">
      <div class="hero-album">
        <img src="${portada}" alt="${titulo}">
        <div>
          <p class="tipo-album">Álbum</p>
          <h1 class="titulo-album">${titulo}</h1>
          <p class="meta-album">
            ${artista} · ${anio} · ${canciones.length} canciones, ${minutosTotales} min ${segundosTotales} s
          </p>
        </div>
      </div>

      <div class="controles-album">
        <button class="boton-play-grande">▶</button>
        <button class="boton-icono">＋</button>
        <button class="boton-icono">...</button>
      </div>

      <table class="tabla-spotify">
        <thead>
          <tr>
            <th>#</th>
            <th>Título</th>
            <th class="duracion-track">⏱</th>
          </tr>
        </thead>
        <tbody>
          ${htmlCanciones}
        </tbody>
      </table>

      <p class="fecha-album">${anio} · Music Corp</p>
    </section>
  `;
}
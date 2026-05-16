const params = new URLSearchParams(window.location.search);
const idAlbum = params.get("id");
const contenedor = document.getElementById("contenedor-album");

let audioActual = new Audio();
let filaActual = null;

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
        artistaAlbum =
          album.parentNode.parentNode.getElementsByTagName("nombre")[0].textContent;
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
  const portada = texto(album, "imagen_portada").replace(
    "img/",
    "../Multi/images/albumes/"
  );
  const canciones = album.getElementsByTagName("cancion");

  let htmlCanciones = "";
  let totalSegundos = 0;

  for (let i = 0; i < canciones.length; i++) {
    const cancion = canciones[i];
    const tituloCancion = texto(cancion, "titulo");
    const duracion = texto(cancion, "duracion");
    const audio = texto(cancion, "audio");

    totalSegundos += parseInt(duracion);

    htmlCanciones += `
      <tr class="fila-cancion" data-duracion="${duracion}" data-audio="../Multi/${audio}">
        <td class="numero-track">
          <button class="boton-play-cancion" type="button">▶</button>
        </td>
        <td class="nombre-track">
          <strong>${tituloCancion}</strong>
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

      <div class="filtro-spotify" style="margin-left:32px;">
        <span>Filtrar canciones</span>

        <select id="filtroDuracionCancion">
          <option value="todas">Todas</option>
          <option value="cortas">Menos de 3 minutos</option>
          <option value="largas">3 minutos o más</option>
        </select>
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

      <p class="fecha-album">${anio} · Universo Musical</p>
    </section>
  `;
}

document.addEventListener("change", function (e) {
  if (e.target.id === "filtroDuracionCancion") {
    const valor = e.target.value;
    const canciones = document.querySelectorAll("tr[data-duracion]");

    canciones.forEach((cancion) => {
      const duracion = parseInt(cancion.dataset.duracion);

      if (
        valor === "todas" ||
        (valor === "cortas" && duracion < 180) ||
        (valor === "largas" && duracion >= 180)
      ) {
        cancion.style.display = "table-row";
      } else {
        cancion.style.display = "none";
      }
    });
  }
});

document.addEventListener("click", function (e) {
  if (!e.target.classList.contains("boton-play-cancion")) return;

  const boton = e.target;
  const fila = boton.closest(".fila-cancion");
  const rutaAudio = fila.dataset.audio;

  if (!rutaAudio || rutaAudio === "../Multi/") {
    alert("No hay audio disponible para esta canción");
    return;
  }

  if (filaActual === fila && !audioActual.paused) {
    audioActual.pause();
    boton.textContent = "▶";
    fila.classList.remove("cancion-activa");
    return;
  }

  if (filaActual) {
    filaActual.classList.remove("cancion-activa");
    const botonAnterior = filaActual.querySelector(".boton-play-cancion");
    if (botonAnterior) botonAnterior.textContent = "▶";
  }

  audioActual.pause();
  audioActual = new Audio(rutaAudio);
  audioActual.play();

  boton.textContent = "⏸";
  fila.classList.add("cancion-activa");
  filaActual = fila;

  audioActual.addEventListener("ended", function () {
    boton.textContent = "▶";
    fila.classList.remove("cancion-activa");
  });
});
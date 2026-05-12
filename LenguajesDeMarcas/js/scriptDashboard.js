// ===== LOGIN CHECK =====
var user = sessionStorage.getItem("usuarioActual");

if (!user) {
  window.location.href = "login.html";
}

document.getElementById("nombre-usuario").innerHTML = user;

// ===== LOGOUT =====
function salir() {
  sessionStorage.removeItem("usuarioActual");
  window.location.href = "login.html";
}

<<<<<<< Updated upstream
// ===== NAVIGATION =====
function cambiar(pagina) {
  var links = document.getElementsByClassName("nav-link");

  for (var i = 0; i < links.length; i++) {
    links[i].classList.remove("activo");
=======
// =====navigacion=====
function cambiar(pagina, event) {
  var enlace = document.getElementsByClassName("nav-link");

  for (var i = 0; i < enlace.length; i++) {
    enlace[i].classList.remove("activo");
>>>>>>> Stashed changes
  }

  event.target.classList.add("activo");

  if (pagina === "artistas") {
    cargarArtistas();
  }
  if (pagina === "albumes") {
    cargarAlbumes();
  }
  if (pagina === "canciones") {
    cargarCanciones();
  }
}

// ===== ARTISTAS =====
function cargarArtistas() {
<<<<<<< Updated upstream
  var request = new XMLHttpRequest();
  request.open("GET", "../data/artistas.xml", true);

  request.onload = function () {
    var xml = request.responseXML;
    var lista = xml.getElementsByTagName("artista");

    var html = "<h2>Artistas</h2>";

    for (var i = 0; i < lista.length; i++) {
      var nombre = lista[i].getElementsByTagName("nombre")[0].textContent;
      var genero = lista[i].getElementsByTagName("genero")[0].textContent;
      var pais = lista[i].getElementsByTagName("pais")[0].textContent;

      html += "<div class='tarjeta'>";
      html += "<h3>" + nombre + "</h3>";
      html += "<p>" + genero + "</p>";
      html += "<p>" + pais + "</p>";
      html += "</div>";
=======
  var dataXml = new XMLHttpRequest();
  dataXml.open("GET", "../data/artistas.xml", true);

  dataXml.onload = function () {
    var xml = dataXml.responseXML;
    var listaArtistas = xml.getElementsByTagName("artista");

    
    var generoFiltro = document.getElementById("filtro-genero").value;
    var paisFiltro = document.getElementById("filtro-pais").value;
    var nombreFiltro = document
      .getElementById("filtro-nombre")
      .value.toLowerCase();

    var html = "<h2>Artistas</h2>";

    for (var i = 0; i < listaArtistas.length; i++) {
      var nombre =
        listaArtistas[i].getElementsByTagName("nombre")[0].textContent;
      var genero =
        listaArtistas[i].getElementsByTagName("genero")[0].textContent;
      var pais = listaArtistas[i].getElementsByTagName("pais")[0].textContent;
      var descripcion =
        listaArtistas[i].getElementsByTagName("descripcion")[0].textContent;
      var imagen =
        listaArtistas[i].getElementsByTagName("imagen")[0].textContent;

    
      if (generoFiltro && genero !== generoFiltro) continue;
      if (paisFiltro && pais !== paisFiltro) continue;
      if (nombreFiltro && !nombre.toLowerCase().includes(nombreFiltro))
        continue;

      html += `
                <div class="tarjeta">
                    <img src="${imagen}" class="foto">
                    <h3>${nombre}</h3>
                    <p>${genero}</p>
                    <p>${pais}</p>
                    <p>${descripcion}</p>
                </div>
            `;
>>>>>>> Stashed changes
    }

    document.getElementById("contenido-principal").innerHTML = html;
  };

  request.send();
}

// ===== ALBUMES =====
function cargarAlbumes() {
  var request = new XMLHttpRequest();
  request.open("GET", "../data/albumes.xml", true);

  request.onload = function () {
    var xml = request.responseXML;
    var lista = xml.getElementsByTagName("album");

    var html = "<h2>Álbumes</h2>";

<<<<<<< Updated upstream
    for (var i = 0; i < lista.length; i++) {
      var titulo = lista[i].getElementsByTagName("titulo")[0].textContent;
      var artista = lista[i].getElementsByTagName("artista")[0].textContent;
      var anio = lista[i].getElementsByTagName("anio")[0].textContent;
=======
    for (var i = 0; i < listaAlbumes.length; i++) {
      var titulo =
        listaAlbumes[i].getElementsByTagName("titulo")[0].textContent;
      var artista =
        listaAlbumes[i].getElementsByTagName("artista")[0].textContent;
      var anio = listaAlbumes[i].getElementsByTagName("anio")[0].textContent;
>>>>>>> Stashed changes

      html += "<div class='tarjeta'>";
      html += "<h3>" + titulo + "</h3>";
      html += "<p>" + artista + "</p>";
      html += "<p>" + anio + "</p>";
      html += "</div>";
    }

    document.getElementById("contenido-principal").innerHTML = html;
  };

  request.send();
}

// ===== CANCIONES =====
function cargarCanciones() {
  var request = new XMLHttpRequest();
  request.open("GET", "../data/canciones.xml", true);

  request.onload = function () {
    var xml = request.responseXML;
    var lista = xml.getElementsByTagName("cancion");

    var html = "<h2>Canciones</h2>";

<<<<<<< Updated upstream
    for (var i = 0; i < lista.length; i++) {
      var titulo = lista[i].getElementsByTagName("titulo")[0].textContent;
      var artista = lista[i].getElementsByTagName("artista")[0].textContent;
      var duracion = lista[i].getElementsByTagName("duracion")[0].textContent;
=======
    for (var i = 0; i < listaCanciones.length; i++) {
      var titulo =
        listaCanciones[i].getElementsByTagName("titulo")[0].textContent;
      var artista =
        listaCanciones[i].getElementsByTagName("artista")[0].textContent;
      var duracion =
        listaCanciones[i].getElementsByTagName("duracion")[0].textContent;
>>>>>>> Stashed changes

      html += `
        <div class="tarjeta">
          <h3>${titulo}</h3>
          <p>${artista}</p>
          <p>${duracion}</p>
        </div>
      `;
    }

    document.getElementById("contenido-principal").innerHTML = html;
  };

  request.send();
}

<<<<<<< Updated upstream
// default page
=======
//la pagina que se aparese por defecto
>>>>>>> Stashed changes
cargarArtistas();

document.addEventListener("input", function () {
    cargarArtistas();
});


// =====comprobar el login=====
var user = sessionStorage.getItem("usuarioActual");

if (!user) {
  window.location.href = "login.html";
}

document.getElementById("nombre-usuario").innerHTML = user;

// =====salir=====
function salir() {
  sessionStorage.removeItem("usuarioActual");
  window.location.href = "login.html";
}

// =====navigacion=====
function cambiar(pagina) {
  var enlace = document.getElementsByClassName("nav-link");

  for (var i = 0; i < links.length; i++) {
    enlace[i].classList.remove("activo");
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
  var dataXml = new XMLHttpRequest();
  dataXml.open("GET", "../data/artistas.xml", true);
  dataXml.onload = function () {
    var xml = dataXml.responseXML;
    var listaArtistas = xml.getElementsByTagName("artista");

    var tituloArtistas = "<h2>Artistas</h2>";

    for (var i = 0; i < listaArtistas.length; i++) {
      var nombre = listaArtistas[i].getElementsByTagName("nombre")[0].textContent;
      var genero = listaArtistas[i].getElementsByTagName("genero")[0].textContent;
      var pais = listaArtistas[i].getElementsByTagName("pais")[0].textContent;

      tituloArtistas += "<div class='tarjeta'>";
      tituloArtistas += "<h3>" + nombre + "</h3>";
      tituloArtistas += "<p>" + genero + "</p>";
      tituloArtistas += "<p>" + pais + "</p>";
      tituloArtistas += "</div>";
    }

    document.getElementById("contenido-principal").innerHTML = tituloArtistas;
  };

  dataXml.send();
}

// ===== ALBUMES =====
function cargarAlbumes() {
  var dataXml = new XMLHttpRequest();
  dataXml.open("GET", "../data/albumes.xml", true);

  dataXml.onload = function () {
    var xml = dataXml.responseXML;
    var listaAlbumes = xml.getElementsByTagName("album");

    var tituloAlbumes = "<h2>Álbumes</h2>";

    for (var i = 0; i < listaAlbumes.length; i++) {
      var titulo = listaAlbumes[i].getElementsByTagName("titulo")[0].textContent;
      var artista = listaAlbumes[i].getElementsByTagName("artista")[0].textContent;
      var anio = listaAlbumes[i].getElementsByTagName("anio")[0].textContent;

      tituloAlbumes += "<div class='tarjeta'>";
      tituloAlbumes += "<h3>" + titulo + "</h3>";
      tituloAlbumes += "<p>" + artista + "</p>";
      tituloAlbumes += "<p>" + anio + "</p>";
      tituloAlbumes += "</div>";
    }

    document.getElementById("contenido-principal").innerHTML = tituloAlbumes;
  };

  dataXml.send();
}

// ===== CANCIONES =====
function cargarCanciones() {
  var dataXml = new XMLHttpRequest();
  dataXml.open("GET", "../data/canciones.xml", true);

  dataXml.onload = function () {
    var xml = dataXml.responseXML;
    var listaCanciones = xml.getElementsByTagName("cancion");

    var tituloCanciones = "<h2>Canciones</h2>";

    for (var i = 0; i < listaCanciones.length; i++) {
      var titulo = listaCanciones[i].getElementsByTagName("titulo")[0].textContent;
      var artista = listaCanciones[i].getElementsByTagName("artista")[0].textContent;
      var duracion = listaCanciones[i].getElementsByTagName("duracion")[0].textContent;

      tituloCanciones += "<div class='tarjeta'>";
      tituloCanciones += "<h3>" + titulo + "</h3>";
      tituloCanciones += "<p>" + artista + "</p>";
      tituloCanciones += "<p>" + duracion + "</p>";
      tituloCanciones += "</div>";
    }

    document.getElementById("contenido-principal").innerHTML = tituloCanciones;
  };

  dataXml.send();
}

//la pagina que se aparese por defecto 
cargarArtistas();

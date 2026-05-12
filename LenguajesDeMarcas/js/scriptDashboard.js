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

// ===== NAVIGATION =====
function cambiar(pagina) {
  var links = document.getElementsByClassName("nav-link");

  for (var i = 0; i < links.length; i++) {
    links[i].classList.remove("activo");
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

    for (var i = 0; i < lista.length; i++) {
      var titulo = lista[i].getElementsByTagName("titulo")[0].textContent;
      var artista = lista[i].getElementsByTagName("artista")[0].textContent;
      var anio = lista[i].getElementsByTagName("anio")[0].textContent;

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

    for (var i = 0; i < lista.length; i++) {
      var titulo = lista[i].getElementsByTagName("titulo")[0].textContent;
      var artista = lista[i].getElementsByTagName("artista")[0].textContent;
      var duracion = lista[i].getElementsByTagName("duracion")[0].textContent;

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

// default page
cargarArtistas();

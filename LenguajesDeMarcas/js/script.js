document.getElementById("login-form").addEventListener("submit", function (e) {
  e.preventDefault();

  var usuario = document.getElementById("usuario").value;
  var contrasena = document.getElementById("contrasena").value;
  var errorMsg = document.getElementById("error-message");

  var usuarios = [
    { usuario: "admin", contrasena: "admin123" },
    { usuario: "empleado", contrasena: "empleado456" },
    { usuario: "cliente", contrasena: "cliente789" },
  ];

  var valido = false;

  for (var i = 0; i < usuarios.length; i++) {
    if (
      usuarios[i].usuario === usuario &&
      usuarios[i].contrasena === contrasena
    ) {
      valido = true;
      break;
    }
  }

  if (valido) {
    sessionStorage.setItem("usuarioActual", usuario);
    alert("Bienvenido " + usuario);
    // window.location.href = 'dashboard.html';
  } else {
    errorMsg.style.display = "block";
  }
});
//dashboard

var usuarioActual = sessionStorage.getItem('usuarioActual');

if (usuarioActual === null || usuarioActual === undefined) {
    window.location.href = 'login.html';
}

document.getElementById('nombre-usuario').innerHTML = usuarioActual;

document.getElementById('boton-salir').addEventListener('click', function() {
    sessionStorage.removeItem('usuarioActual');
    window.location.href = 'login.html';
});

var enlaces = document.querySelectorAll('.nav-link');
var contenidoDiv = document.getElementById('contenido-principal');

for (var i = 0; i < enlaces.length; i++) {
    enlaces[i].addEventListener('click', function(e) {
        e.preventDefault();
        
        for (var j = 0; j < enlaces.length; j++) {
            enlaces[j].classList.remove('activo');
        }
        
        this.classList.add('activo');
        
        var pagina = this.getAttribute('data-pagina');
        
        if (pagina === 'artistas') {
            cargarArtistas();
        } else if (pagina === 'albumes') {
            cargarAlbumes();
        } else if (pagina === 'canciones') {
            cargarCanciones();
        }
    });
}

function cargarArtistas() {
    contenidoDiv.innerHTML = '<div class="cargando">Cargando artistas...</div>';
    
    var xhr = new XMLHttpRequest();
    xhr.onreadystatechange = function() {
        if (xhr.readyState == 4 && xhr.status == 200) {
            mostrarArtistas(xhr.responseXML);
        }
    };
    xhr.open("GET", "data/artistas.xml", true);
    xhr.send();
}

function mostrarArtistas(xml) {
    var artistas = xml.getElementsByTagName("artista");
    
    if (artistas.length == 0) {
        contenidoDiv.innerHTML = '<div class="error">No se encontraron artistas</div>';
        return;
    }
    
    var html = '<div class="filtros">';
    html += '<input type="text" id="buscar" placeholder="Buscar artista...">';
    html += '</div>';
    html += '<div class="grid" id="grid-contenido">';
    
    for (var i = 0; i < artistas.length; i++) {
        var nombre = artistas[i].getElementsByTagName("nombre")[0].textContent;
        var genero = artistas[i].getElementsByTagName("genero")[0].textContent;
        var pais = artistas[i].getElementsByTagName("pais")[0].textContent;
        
        html += '<div class="tarjeta">';
        html += '<h3>' + nombre + '</h3>';
        html += '<p>🎸 Género: ' + genero + '</p>';
        html += '<p>🌍 País: ' + pais + '</p>';
        html += '</div>';
    }
    
    html += '</div>';
    contenidoDiv.innerHTML = html;
}

function cargarAlbumes() {
    contenidoDiv.innerHTML = '<div class="cargando">Cargando álbumes...</div>';
    
    var xhr = new XMLHttpRequest();
    xhr.onreadystatechange = function() {
        if (xhr.readyState == 4 && xhr.status == 200) {
            mostrarAlbumes(xhr.responseXML);
        }
    };
    xhr.open("GET", "data/albumes.xml", true);
    xhr.send();
}

function mostrarAlbumes(xml) {
    var albumes = xml.getElementsByTagName("album");
    
    if (albumes.length == 0) {
        contenidoDiv.innerHTML = '<div class="error">No se encontraron álbumes</div>';
        return;
    }
    
    var html = '<div class="filtros">';
    html += '<input type="text" id="buscar" placeholder="Buscar álbum...">';
    html += '</div>';
    html += '<div class="grid" id="grid-contenido">';
    
    for (var i = 0; i < albumes.length; i++) {
        var titulo = albumes[i].getElementsByTagName("titulo")[0].textContent;
        var artista = albumes[i].getElementsByTagName("artista")[0].textContent;
        var anio = albumes[i].getElementsByTagName("anio")[0].textContent;
        
        html += '<div class="tarjeta">';
        html += '<h3>' + titulo + '</h3>';
        html += '<p>🎤 Artista: ' + artista + '</p>';
        html += '<p>📅 Año: ' + anio + '</p>';
        html += '</div>';
    }
    
    html += '</div>';
    contenidoDiv.innerHTML = html;
}

function cargarCanciones() {
    contenidoDiv.innerHTML = '<div class="cargando">Cargando canciones...</div>';
    
    var xhr = new XMLHttpRequest();
    xhr.onreadystatechange = function() {
        if (xhr.readyState == 4 && xhr.status == 200) {
            mostrarCanciones(xhr.responseXML);
        }
    };
    xhr.open("GET", "data/canciones.xml", true);
    xhr.send();
}

function mostrarCanciones(xml) {
    var canciones = xml.getElementsByTagName("cancion");
    
    if (canciones.length == 0) {
        contenidoDiv.innerHTML = '<div class="error">No se encontraron canciones</div>';
        return;
    }
    
    var html = '<div class="filtros">';
    html += '<input type="text" id="buscar" placeholder="Buscar canción...">';
    html += '</div>';
    html += '<div class="grid" id="grid-contenido">';
    
    for (var i = 0; i < canciones.length; i++) {
        var titulo = canciones[i].getElementsByTagName("titulo")[0].textContent;
        var artista = canciones[i].getElementsByTagName("artista")[0].textContent;
        var duracion = canciones[i].getElementsByTagName("duracion")[0].textContent;
        
        html += '<div class="tarjeta">';
        html += '<h3>' + titulo + '</h3>';
        html += '<p>🎤 Artista: ' + artista + '</p>';
        html += '<p>⏱️ Duración: ' + duracion + '</p>';
        html += '</div>';
    }
    
    html += '</div>';
    contenidoDiv.innerHTML = html;
}

cargarArtistas();
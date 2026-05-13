var formulario = document.getElementById("login-form");

function login() {

  var user = document.getElementById("usuario").value;
  var pass = document.getElementById("contrasena").value;
  var error = document.getElementById("error-message");

  if (user === "admin" && pass === "admin123") {
    sessionStorage.setItem("usuarioActual", user);
    window.location.href = "panelPrincipal.html";
  }

  else if (user === "empleado" && pass === "empleado456") {
    sessionStorage.setItem("usuarioActual", user);
    window.location.href = "panelPrincipal.html";
  }
  else if (user === "cliente" && pass === "cliente789") {
    sessionStorage.setItem("usuarioActual", user);
    window.location.href = "panelPrincipal.html";
  }

  else {
    error.style.display = "block";
  }
}
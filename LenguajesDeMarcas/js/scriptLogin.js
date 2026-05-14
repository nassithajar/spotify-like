function iniciarSesion() {
  let nombreUsuario = document.getElementById("campo-usuario").value;
  let contrasenaUsuario = document.getElementById("campo-contrasena").value;
  let elementoError = document.getElementById("mensaje-error");

  if (nombreUsuario == "admin" && contrasenaUsuario == "admin123") {
    sessionStorage.setItem("usuarioActual", nombreUsuario);
    window.location.href = "../data/xml/datos.xml";
  } else if (
    nombreUsuario == "empleado" &&
    contrasenaUsuario == "empleado456"
  ) {
    sessionStorage.setItem("usuarioActual", nombreUsuario);
    window.location.href = "../data/xml/datos.xml";
  } else if (nombreUsuario == "cliente" && contrasenaUsuario == "cliente789") {
    sessionStorage.setItem("usuarioActual", nombreUsuario);
    window.location.href = "../data/xml/datos.xml";
  } else {
    elementoError.textContent = "Usuario o contraseña incorrectos";
  }
}

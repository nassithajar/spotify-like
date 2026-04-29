package Modelo.POO.excepciones;

/**
 * Excepción que se lanza durante el registro cuando:
 * - El nombre de usuario ya existe
 * - Algún campo obligatorio está vacío
 * - Las contraseñas no coinciden
 */
public class RegistroInvalidoException extends Exception {

	private static final long serialVersionUID = 1L;

	public RegistroInvalidoException() {
		super("Datos de registro inválidos");
	}

	public RegistroInvalidoException(String mensaje) {
		super(mensaje);
	}

}

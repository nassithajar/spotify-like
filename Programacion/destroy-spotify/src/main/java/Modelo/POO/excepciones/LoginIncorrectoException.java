package Modelo.POO.excepciones;

/**
 * Excepción que se lanza cuando el login falla
 * (usuario no existe o contraseña incorrecta).
 */
public class LoginIncorrectoException extends Exception {

	private static final long serialVersionUID = 1L;

	public LoginIncorrectoException() {
		super("Usuario o contraseña incorrectos");
	}

	public LoginIncorrectoException(String mensaje) {
		super(mensaje);
	}

}

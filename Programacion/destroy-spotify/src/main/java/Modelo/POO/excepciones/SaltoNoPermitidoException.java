package Modelo.POO.excepciones;

/**
 * Excepción que se lanza cuando un cliente FREE intenta saltar
 * una canción antes de que pasen los 10 minutos requeridos.
 */
public class SaltoNoPermitidoException extends Exception {

	private static final long serialVersionUID = 1L;

	public SaltoNoPermitidoException() {
		super("Como usuario FREE solo puedes saltar canciones cada 10 minutos");
	}

	public SaltoNoPermitidoException(String mensaje) {
		super(mensaje);
	}

}

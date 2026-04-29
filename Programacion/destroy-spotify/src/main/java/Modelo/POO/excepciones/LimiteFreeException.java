package Modelo.POO.excepciones;

/**
 * Excepción que se lanza cuando un cliente FREE intenta
 * superar los límites permitidos:
 * - Más de 3 playlists
 * - Más de 3 canciones por playlist
 */
public class LimiteFreeException extends Exception {

	private static final long serialVersionUID = 1L;

	public LimiteFreeException() {
		super("Has alcanzado el límite del plan FREE. Hazte Premium para más opciones.");
	}

	public LimiteFreeException(String mensaje) {
		super(mensaje);
	}

}

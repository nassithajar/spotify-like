package Modelo.POO;

import java.time.LocalDate;

import Modelo.POO.enums.TipoUsuario;

public class ClienteFree extends Cliente {

	/** Tiempo mínimo (en segundos) entre saltos de canción para usuarios FREE. */
	public static final long SEGUNDOS_ENTRE_SALTOS = 600; // 10 minutos

	/** Número máximo de playlists permitidas para un cliente FREE. */
	public static final int MAX_PLAYLISTS = 3;

	/** Número máximo de canciones por playlist para un cliente FREE (según rúbrica). */
	public static final int MAX_CANCIONES_POR_PLAYLIST = 3;

	public ClienteFree() {
		super();
		this.tipo = TipoUsuario.FREE;
	}

	public ClienteFree(int idUsuario, String nombre, String apellido, String idioma, String username, String password,
			LocalDate fechaNacimiento, LocalDate fechaRegistro) {
		super(idUsuario, nombre, apellido, idioma, username, password,
				fechaNacimiento, fechaRegistro, TipoUsuario.FREE);
	}

	@Override
	public boolean crearPlaylist(int totalPlaylists) {
		return totalPlaylists < MAX_PLAYLISTS;
	}

	@Override
	public boolean puedeAnadirCancionAPlaylist(int cancionesEnPlaylist) {
		return cancionesEnPlaylist < MAX_CANCIONES_POR_PLAYLIST;
	}

	@Override
	public boolean saltarCancion(long segundosDesdeUltimoSalto) {
		return segundosDesdeUltimoSalto >= SEGUNDOS_ENTRE_SALTOS;
	}

	@Override
	public boolean reproduceAleatorio() {
		return true;
	}

	@Override
	public boolean muestraAnuncio() {
		return true;
	}

}

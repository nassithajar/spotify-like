package Modelo.POO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import Modelo.POO.enums.TipoUsuario;

public abstract class Cliente extends Usuario {

	protected List<Cancion> favoritos;

	public Cliente() {
		super();
		this.favoritos = new ArrayList<>();
	}

	public Cliente(int idUsuario, String nombre, String apellido, String idioma, String username, String password,
			LocalDate fechaNacimiento, LocalDate fechaRegistro, TipoUsuario tipo) {
		super(idUsuario, nombre, apellido, idioma, username, password, fechaNacimiento, idUsuario, fechaRegistro, tipo);
		this.favoritos = new ArrayList<>();
	}

	public List<Cancion> getFavoritos() {
		return favoritos;
	}

	public void setFavoritos(List<Cancion> favoritos) {
		this.favoritos = (favoritos != null) ? favoritos : new ArrayList<>();
	}

	public void anadirFavorito(Cancion cancion) {
		if (cancion != null && !favoritos.contains(cancion)) {
			favoritos.add(cancion);
		}
	}

	public void eliminarFavorito(Cancion cancion) {
		favoritos.remove(cancion);
	}

	/**
	 * Indica si el cliente puede saltar a la siguiente canción.
	 * - Premium: siempre.
	 * - Free: solo si han pasado 10 minutos desde el último salto.
	 *
	 * @param segundosDesdeUltimoSalto segundos transcurridos desde el último salto
	 * @return true si puede saltar
	 */
	public abstract boolean saltarCancion(long segundosDesdeUltimoSalto);

	/**
	 * @return true si las canciones se reproducen en orden aleatorio
	 */
	public abstract boolean reproduceAleatorio();

	/**
	 * @return true si se debe mostrar un anuncio tras cada canción
	 */
	public abstract boolean muestraAnuncio();

	/**
	 * Indica si el cliente puede crear una nueva playlist.
	 * - Premium: siempre.
	 * - Free: solo si tiene menos de 3 playlists.
	 *
	 * @param totalPlaylists número de playlists actuales
	 * @return true si puede crear una nueva
	 */
	public abstract boolean crearPlaylist(int totalPlaylists);

	/**
	 * Indica si el cliente puede añadir otra canción a la playlist.
	 * - Premium: siempre.
	 * - Free: solo si tiene menos de 3 canciones (según rúbrica).
	 *
	 * @param cancionesEnPlaylist número actual de canciones en la playlist
	 * @return true si puede añadir otra canción
	 */
	public abstract boolean puedeAnadirCancionAPlaylist(int cancionesEnPlaylist);

}

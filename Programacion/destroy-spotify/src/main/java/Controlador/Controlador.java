package Controlador;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import Modelo.POO.Musico;
import Modelo.POO.Podcast;
import Modelo.POO.Podcaster;

import Modelo.DAO.*;
import Modelo.POO.*;
import Modelo.POO.enums.TipoUsuario;
import Modelo.POO.excepciones.LimiteFreeException;
import Modelo.POO.excepciones.LoginIncorrectoException;
import Modelo.POO.excepciones.RegistroInvalidoException;

/**
 * Controlador - Se encarga de la lógica entre la Vista y el Modelo (DAO) Sigue
 * el patrón MVC (Modelo-Vista-Controlador)
 */
public class Controlador {
	private ArtistaDAO artistaDAO = new ArtistaDAO();
// ==================== DAOs ====================
	private UsuarioDAO usuarioDAO = new UsuarioDAO();
	private PodcastDAO podcastDAO = new PodcastDAO();
	private PlayListDAO playlistDAO = new PlayListDAO();
	private AnuncioDAO anuncioDAO = new AnuncioDAO();

	// Usuario que ha iniciado sesión
	private Usuario usuarioActivo;

// ==================== LOGIN ====================

	/**
	 * Verifica usuario y contraseña
	 * 
	 * @throws LoginIncorrectoException si los datos son incorrectos
	 */
	public Usuario login(String username, String password) throws LoginIncorrectoException {
		Usuario u = usuarioDAO.login(username, password);
		this.usuarioActivo = u;
		return u;
	}

	/**
	 * Cierra la sesión actual
	 */
	public void cerrarSesion() {
		this.usuarioActivo = null;
	}

// ==================== REGISTRO ====================

	/**
	 * Registra un cliente FREE
	 * 
	 * @throws RegistroInvalidoException si hay errores en los datos
	 */
	public void registrarFree(String nombre, String apellido, String idioma, String username, String password,
			LocalDate fechaNacimiento) throws RegistroInvalidoException {

		// Crear el cliente FREE
		ClienteFree cliente = new ClienteFree();
		cliente.setNombre(nombre);
		cliente.setApellido(apellido);
		cliente.setIdioma(idioma);
		cliente.setUsername(username);
		cliente.setFechaNacimiento(fechaNacimiento);
		cliente.setFechaRegistro(LocalDate.now());
		cliente.setTipo(TipoUsuario.FREE);

		// Guardar en la base de datos
		usuarioDAO.registrarCliente(cliente, password);
	}

	/**
	 * Registra un cliente PREMIUM
	 * 
	 * @throws RegistroInvalidoException si hay errores en los datos
	 */
	public void registrarPremium(String nombre, String apellido, String idioma, String username, String password,
			LocalDate fechaNacimiento, LocalDate fechaRenovacion) throws RegistroInvalidoException {

		// Crear el cliente PREMIUM
		ClientePremium cliente = new ClientePremium();
		cliente.setNombre(nombre);
		cliente.setApellido(apellido);
		cliente.setIdioma(idioma);
		cliente.setUsername(username);
		cliente.setFechaNacimiento(fechaNacimiento);
		cliente.setFechaRegistro(LocalDate.now());
		cliente.setTipo(TipoUsuario.PREMIUM);
		cliente.setFechaRenovacionPremium(fechaRenovacion);

		// Guardar en la base de datos
		usuarioDAO.registrarCliente(cliente, password);
	}

// ==================== GETTERS para las Vistas ====================

	/**
	 * Devuelve el usuario que tiene la sesión activa
	 */
	public Usuario getUsuarioActivo() {
		return usuarioActivo;
	}

	/**
	 * Devuelve el cliente activo (si es un cliente, no admin)
	 */
	public Cliente getClienteActivo() {
		if (usuarioActivo instanceof Cliente) {
			return (Cliente) usuarioActivo;
		}
		return null;
	}

	/**
	 * Comprueba si el usuario activo es administrador
	 */
	public boolean esAdmin() {
		return usuarioActivo != null && usuarioActivo.getTipo() == TipoUsuario.ADMIN;
	}

	// ==================== GETTER de DAO (para otras consultas si se necesitan)
	// ====================

	public UsuarioDAO getUsuarioDAO() {
		return usuarioDAO;
	}

// ==================== PODCASTERS ====================
	public ArrayList<Podcaster> getPodcasters() {
		return artistaDAO.obtenerPodcasters();
	}

	public Podcaster getPodcasterById(int idArtista) {
		return (Podcaster) artistaDAO.obtenerPorId(idArtista);
	}

// ==================== PODCASTS ====================
	public ArrayList<Podcast> getPodcastsDePodcaster(int idPodcaster) {
		return podcastDAO.obtenerPorPodcaster(idPodcaster);
	}

	public Podcast getPodcastById(int idAudio) {
		return podcastDAO.obtenerPorId(idAudio);
	}
// ==================== PERFIL ====================

	public boolean modificarUsuario(Usuario usuario) {
		boolean ok = usuarioDAO.modificar(usuario.getIdUsuario(), usuario.getNombre(), usuario.getApellido(),
				usuario.getIdioma(), usuario.getPassword());

		if (ok) {
			this.usuarioActivo = usuario;
		}

		return ok;
	}

	public boolean activarPremium(int idUsuario, LocalDate fechaRenovacion) {
		boolean ok = usuarioDAO.activarPremium(idUsuario, fechaRenovacion);

		if (ok) {
			this.usuarioActivo = usuarioDAO.obtenerPorId(idUsuario);
		}

		return ok;
	}

	/*
	 * Obtiene la lista de músicos desde el DAO.
	 */
	public ArrayList<Musico> getMusicos() {
		return artistaDAO.getMusicos();
	}

	/*
	 * Obtiene el número total de reproducciones de un artista.
	 */
	public int getReproduccionesArtista(int idArtista) {
		return artistaDAO.getReproduccionesArtista(idArtista);
	}

	public ArrayList<Album> getAlbumesArtista(int idArtista) {
		AlbumDAO dao = new AlbumDAO();
		return dao.getAlbumesPorArtista(idArtista);
	}

	public ArrayList<Cancion> getCancionesAlbum(int idAlbum) {
		CancionDAO dao = new CancionDAO();
		return dao.getCancionesPorAlbum(idAlbum);
	}

	public boolean marcarFavorito(int idUsuario, int idCancion) {
		FavoritoDAO dao = new FavoritoDAO();
		return dao.marcarFavorito(idUsuario, idCancion);
	}

	public boolean añadirCancionPlaylist(int idUsuario, String nombrePlaylist, int idCancion) {

		PlayListDAO dao = new PlayListDAO();

		return dao.añadirCancionPlaylist(idUsuario, nombrePlaylist, idCancion);
	}

// ---- PLAYLIST -------------------------------------------------------
	public ArrayList<Playlist> getPlaylistsUsuario() {
		if (usuarioActivo == null) {
			return new ArrayList<>();
		}
		return playlistDAO.obtenerPorUsuario(usuarioActivo.getIdUsuario());
	}

	public boolean crearPlaylist(String titulo) throws LimiteFreeException {
		if (usuarioActivo == null) {
			return false;
		}
		Cliente c = getClienteActivo();
		int total = playlistDAO.contarPorUsuario(usuarioActivo.getIdUsuario());
		if (c != null && !c.crearPlaylist(total)) {
			throw new LimiteFreeException("Un cliente FREE no puede tener mas de " + ClienteFree.MAX_PLAYLISTS
					+ " playlists. Hazte Premium.");
		}
		return playlistDAO.crear(titulo, usuarioActivo.getIdUsuario());
	}

	public boolean borrarPlaylist(int idPlaylist) {
		return playlistDAO.borrar(idPlaylist);
	}

	public boolean anadirCancionPlaylist(int idPlaylist, int idCancion) throws LimiteFreeException {
		Cliente c = getClienteActivo();
		int total = playlistDAO.contarCanciones(idPlaylist);
		if (c != null && !c.puedeAnadirCancionAPlaylist(total)) {
			throw new LimiteFreeException("Un cliente FREE no puede anadir mas de "
					+ ClienteFree.MAX_CANCIONES_POR_PLAYLIST + " canciones por playlist.");
		}
		return playlistDAO.agregarCancion(idPlaylist, idCancion);
	}

	public boolean quitarCancionPlaylist(int idPlaylist, int idCancion) {
		return playlistDAO.quitarCancion(idPlaylist, idCancion);
	}

	public ArrayList<Cancion> getCancionesPlaylist(int idPlaylist) {
		return playlistDAO.obtenerCanciones(idPlaylist);
	}

	public Playlist getPlaylistById(int idPlaylist) {
		return playlistDAO.obtenerPorId(idPlaylist);
	}

	public void exportarPlaylists(String ruta) throws IOException {
		if (usuarioActivo == null) {
			throw new IOException("No hay usuario activo");
		}
		List<Playlist> lista = getPlaylistsUsuario();
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
			for (Playlist p : lista) {
				bw.write("#Playlist:" + p.getTitulo());
				bw.newLine();
				for (Cancion c : p.getCanciones()) {
					bw.write(c.getIdAudio() + ";" + c.getTitulo() + ";" + c.getDuracion());
					bw.newLine();
				}
			}
		}
	}

	public void importarPlaylists(String ruta) throws IOException, LimiteFreeException {

		if (usuarioActivo == null) {
			throw new IOException("No hay usuario activo");
		}

		// borrar playlists actuales
		for (Playlist p : getPlaylistsUsuario()) {
			playlistDAO.borrar(p.getIdPlaylist());
		}

		try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

			String linea;
			int idPlaylistActual = -1;

			while ((linea = br.readLine()) != null) {

				linea = linea.trim();

				if (linea.isEmpty()) {
					continue;
				}

				if (linea.startsWith("#Playlist:")) {

					String titulo = linea.substring("#Playlist:".length()).trim();

					crearPlaylist(titulo);

					Playlist nueva = getPlaylistPorTitulo(titulo);

					if (nueva != null) {
					    idPlaylistActual = nueva.getIdPlaylist();
					}

				} else if (idPlaylistActual > 0) {

					String[] partes = linea.split(";");

					try {

						int idCancion = Integer.parseInt(partes[0]);

						anadirCancionPlaylist(idPlaylistActual, idCancion);

					} catch (NumberFormatException e) {

						System.out.println("Error leyendo canción");

					}
				}
			}
		}
	}
	public int getReproduccionesDe(int idAudio) {

		ReproduccionDAO dao = new ReproduccionDAO();

		return dao.contarReproduccionesAudio(idAudio);
	}
	/**
	 * Busca una playlist del usuario activo por titulo.
	 *
	 * @param titulo titulo de la playlist
	 * @return playlist encontrada o null si no hay usuario activo o no existe
	 */
	public Playlist getPlaylistPorTitulo(String titulo) {

	    Playlist playlist = null;

	    if (usuarioActivo != null) {
	        playlist = playlistDAO.obtenerPorUsuarioYTitulo(usuarioActivo.getIdUsuario(), titulo);
	    }

	    return playlist;
	}
	/**
	 * Registra una reproducción de un audio para el usuario activo.
	 * Se usa cuando el cliente pulsa Play en una canción o podcast.
	 *
	 * @param idAudio identificador del audio reproducido
	 * @return true si la reproducción se registra correctamente, false en caso contrario
	 */
	public boolean registrarReproduccion(int idAudio) {

		boolean ok = false;

		if (usuarioActivo != null) {

			ReproduccionDAO dao = new ReproduccionDAO();

			ok = dao.registrarReproduccion(usuarioActivo.getIdUsuario(), idAudio);
		}

		return ok;
	}
	/**
	 * Obtiene un anuncio aleatorio desde la base de datos.
	 *
	 * @return anuncio aleatorio o null si no hay anuncios
	 */
	public Anuncio getAnuncioAleatorio() {

		Anuncio anuncio = null;

		anuncio = anuncioDAO.obtenerAleatorio();

		return anuncio;
	}
	
	public ArrayList<Cancion> getCancionesFavoritas() {

		if (usuarioActivo == null) {
			return new ArrayList<Cancion>();
		}

		FavoritoDAO dao = new FavoritoDAO();

		return dao.obtenerFavoritos(usuarioActivo.getIdUsuario());
	}
}
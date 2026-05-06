package Controlador;

import java.time.LocalDate;
import java.util.ArrayList;

import Modelo.POO.Musico;
import Modelo.POO.Podcast;
import Modelo.POO.Podcaster;
import Modelo.DAO.*;
import Modelo.POO.Album;
import Modelo.POO.Cancion;
import Modelo.POO.Cliente;
import Modelo.POO.ClienteFree;
import Modelo.POO.ClientePremium;
import Modelo.POO.Usuario;
import Modelo.POO.enums.TipoUsuario;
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
    *  Obtiene el número total de reproducciones de un artista.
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
	
}
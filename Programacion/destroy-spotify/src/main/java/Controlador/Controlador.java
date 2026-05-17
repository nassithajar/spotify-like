package Controlador;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import Modelo.DAO.*;
import Modelo.POO.*;
import Modelo.POO.enums.*;
import Modelo.POO.excepciones.*;

/**
 * Controlador principal de la aplicacion.
 * Se encarga de la logica entre la Vista y el Modelo (DAO).
 * Sigue el patron MVC (Modelo-Vista-Controlador).
 */
public class Controlador {

	private ArtistaDAO artistaDAO = new ArtistaDAO();
	private UsuarioDAO usuarioDAO = new UsuarioDAO();
	private PodcastDAO podcastDAO = new PodcastDAO();
	private PlayListDAO playlistDAO = new PlayListDAO();
	private AnuncioDAO anuncioDAO = new AnuncioDAO();
	private AlbumDAO albumDAO = new AlbumDAO();
	private CancionDAO cancionDAO = new CancionDAO();
	private FavoritoDAO favoritoDAO = new FavoritoDAO();
	private ReproduccionDAO reproduccionDAO = new ReproduccionDAO();
	private Usuario usuarioActivo;

	/**
	 * Verifica usuario y contrasena y abre la sesion.
	 *
	 * @param username nombre de usuario
	 * @param password contrasena
	 * @return usuario autenticado
	 * @throws LoginIncorrectoException si los datos son incorrectos
	 */
	public Usuario login(String username, String password) throws LoginIncorrectoException {
		Usuario usuario = usuarioDAO.login(username, password);
		this.usuarioActivo = usuario;
		return usuario;
	}

	/**
	 * Cierra la sesion actual.
	 */
	public void cerrarSesion() {
		this.usuarioActivo = null;
	}

	/**
	 * Registra un cliente FREE.
	 *
	 * @param nombre nombre del cliente
	 * @param apellido apellido del cliente
	 * @param idioma idioma del cliente
	 * @param username nombre de usuario
	 * @param password contrasena
	 * @param fechaNacimiento fecha de nacimiento
	 * @throws RegistroInvalidoException si hay errores en los datos
	 */
	public void registrarFree(String nombre, String apellido, String idioma, String username, String password,
			LocalDate fechaNacimiento) throws RegistroInvalidoException {
		ClienteFree cliente = new ClienteFree();
		cliente.setNombre(nombre);
		cliente.setApellido(apellido);
		cliente.setIdioma(idioma);
		cliente.setUsername(username);
		cliente.setFechaNacimiento(fechaNacimiento);
		cliente.setFechaRegistro(LocalDate.now());
		cliente.setTipo(TipoUsuario.FREE);
		usuarioDAO.registrarCliente(cliente, password);
	}

	/**
	 * Registra un cliente PREMIUM.
	 *
	 * @param nombre nombre del cliente
	 * @param apellido apellido del cliente
	 * @param idioma idioma del cliente
	 * @param username nombre de usuario
	 * @param password contrasena
	 * @param fechaNacimiento fecha de nacimiento
	 * @param fechaRenovacion fecha de renovacion premium
	 * @throws RegistroInvalidoException si hay errores en los datos
	 */
	public void registrarPremium(String nombre, String apellido, String idioma, String username, String password,
			LocalDate fechaNacimiento, LocalDate fechaRenovacion) throws RegistroInvalidoException {
		ClientePremium cliente = new ClientePremium();
		cliente.setNombre(nombre);
		cliente.setApellido(apellido);
		cliente.setIdioma(idioma);
		cliente.setUsername(username);
		cliente.setFechaNacimiento(fechaNacimiento);
		cliente.setFechaRegistro(LocalDate.now());
		cliente.setTipo(TipoUsuario.PREMIUM);
		cliente.setFechaRenovacionPremium(fechaRenovacion);
		usuarioDAO.registrarCliente(cliente, password);
	}

	/**
	 * Devuelve el usuario que tiene la sesion activa.
	 *
	 * @return usuario activo o null si no hay sesion
	 */
	public Usuario getUsuarioActivo() {
		Usuario usuario = usuarioActivo;
		return usuario;
	}

	/**
	 * Devuelve el cliente activo si el usuario es un cliente (no admin).
	 *
	 * @return cliente activo o null si es admin
	 */
	public Cliente getClienteActivo() {
		Cliente cliente = null;
		if(usuarioActivo instanceof Cliente){
			cliente = (Cliente) usuarioActivo;
		}
		return cliente;
	}

	/**
	 * Comprueba si el usuario activo es administrador.
	 *
	 * @return true si es admin
	 */
	public boolean esAdmin() {
		boolean resultado = usuarioActivo != null && usuarioActivo.getTipo() == TipoUsuario.ADMIN;
		return resultado;
	}

	/**
	 * Devuelve el DAO de usuario.
	 *
	 * @return usuarioDAO
	 */
	public UsuarioDAO getUsuarioDAO() {
		UsuarioDAO dao = usuarioDAO;
		return dao;
	}

	/**
	 * Devuelve la lista de todos los podcasters.
	 *
	 * @return lista de podcasters
	 */
	public ArrayList<Podcaster> getPodcasters() {
		ArrayList<Podcaster> lstPodcasters = artistaDAO.obtenerPodcasters();
		return lstPodcasters;
	}

	/**
	 * Devuelve un podcaster por su id.
	 *
	 * @param idArtista id del podcaster
	 * @return podcaster encontrado
	 */
	public Podcaster getPodcasterById(int idArtista) {
		Podcaster podcaster = (Podcaster) artistaDAO.obtenerPorId(idArtista);
		return podcaster;
	}

	/**
	 * Devuelve la lista de podcasts de un podcaster.
	 *
	 * @param idPodcaster id del podcaster
	 * @return lista de podcasts
	 */
	public ArrayList<Podcast> getPodcastsDePodcaster(int idPodcaster) {
		ArrayList<Podcast> lstPodcasts = podcastDAO.obtenerPorPodcaster(idPodcaster);
		return lstPodcasts;
	}

	/**
	 * Devuelve un podcast por su id.
	 *
	 * @param idAudio id del podcast
	 * @return podcast encontrado
	 */
	public Podcast getPodcastById(int idAudio) {
		Podcast podcast = podcastDAO.obtenerPorId(idAudio);
		return podcast;
	}

	/**
	 * Modifica los datos del usuario activo.
	 *
	 * @param usuario usuario con los datos nuevos
	 * @return true si se ha modificado correctamente
	 */
	public boolean modificarUsuario(Usuario usuario) {
		boolean resultado = usuarioDAO.modificar(usuario.getIdUsuario(), usuario.getNombre(), usuario.getApellido(),
				usuario.getIdioma(), usuario.getPassword());
		if(resultado){
			this.usuarioActivo = usuario;
		}
		return resultado;
	}

	/**
	 * Activa el plan PREMIUM para el usuario indicado.
	 *
	 * @param idUsuario id del usuario
	 * @param fechaRenovacion fecha de renovacion premium
	 * @return true si se ha activado correctamente
	 */
	public boolean activarPremium(int idUsuario, LocalDate fechaRenovacion) {
		boolean resultado = usuarioDAO.activarPremium(idUsuario, fechaRenovacion);
		if(resultado){
			this.usuarioActivo = usuarioDAO.obtenerPorId(idUsuario);
		}
		return resultado;
	}

	/**
	 * Devuelve la lista de todos los musicos.
	 *
	 * @return lista de musicos
	 */
	public ArrayList<Musico> getMusicos() {
		ArrayList<Musico> lstMusicos = artistaDAO.getMusicos();
		return lstMusicos;
	}

	/**
	 * Devuelve el numero total de reproducciones de un artista.
	 *
	 * @param idArtista id del artista
	 * @return numero de reproducciones
	 */
	public int getReproduccionesArtista(int idArtista) {
		int reproducciones = artistaDAO.getReproduccionesArtista(idArtista);
		return reproducciones;
	}

	/**
	 * Devuelve los albumes de un artista.
	 *
	 * @param idArtista id del artista
	 * @return lista de albumes
	 */
	public ArrayList<Album> getAlbumesArtista(int idArtista) {
		ArrayList<Album> lstAlbumes = albumDAO.getAlbumesPorArtista(idArtista);
		return lstAlbumes;
	}

	/**
	 * Devuelve las canciones de un album.
	 *
	 * @param idAlbum id del album
	 * @return lista de canciones
	 */
	public ArrayList<Cancion> getCancionesAlbum(int idAlbum) {
		ArrayList<Cancion> lstCanciones = cancionDAO.getCancionesPorAlbum(idAlbum);
		return lstCanciones;
	}

	/**
	 * Marca una cancion como favorita para el usuario indicado.
	 *
	 * @param idUsuario id del usuario
	 * @param idCancion id de la cancion
	 * @return true si se ha marcado correctamente
	 */
	public boolean marcarFavorito(int idUsuario, int idCancion) {
		boolean resultado = favoritoDAO.marcarFavorito(idUsuario, idCancion);
		return resultado;
	}

	/**
	 * Anade una cancion a una playlist buscandola por nombre.
	 *
	 * @param idUsuario id del usuario
	 * @param nombrePlaylist nombre de la playlist
	 * @param idCancion id de la cancion
	 * @return true si se ha anadido correctamente
	 */
	public boolean anadirCancionPlaylistPorNombre(int idUsuario, String nombrePlaylist, int idCancion) {
		boolean resultado = playlistDAO.anadirCancionPlaylistPorNombre(idUsuario, nombrePlaylist, idCancion);
		return resultado;
	}

	/**
	 * Devuelve todas las playlists de la base de datos.
	 * Se usa para estadisticas globales desde la administracion.
	 *
	 * @return lista con todas las playlists
	 */
	public ArrayList<Playlist> getTodasPlaylists() {
		ArrayList<Playlist> lstPlaylists = playlistDAO.obtenerTodas();
		return lstPlaylists;
	}

	/**
	 * Devuelve las playlists del usuario activo.
	 *
	 * @return lista de playlists del usuario activo
	 */
	public ArrayList<Playlist> getPlaylistsUsuario() {
		ArrayList<Playlist> lstPlaylists = new ArrayList<>();
		if(usuarioActivo != null){
			lstPlaylists = playlistDAO.obtenerPorUsuario(usuarioActivo.getIdUsuario());
		}
		return lstPlaylists;
	}

	/**
	 * Crea una nueva playlist para el usuario activo.
	 *
	 * @param titulo titulo de la playlist
	 * @return true si se ha creado correctamente
	 * @throws LimiteFreeException si el usuario FREE supera el limite de playlists
	 */
	public boolean crearPlaylist(String titulo) throws LimiteFreeException {
		boolean resultado = false;
		if(usuarioActivo != null){
			Cliente cliente = getClienteActivo();
			int total = playlistDAO.contarPorUsuario(usuarioActivo.getIdUsuario());
			if(cliente != null && !cliente.crearPlaylist(total)){
				throw new LimiteFreeException("Un cliente FREE no puede tener mas de " + ClienteFree.MAX_PLAYLISTS
						+ " playlists. Hazte Premium.");
			}
			resultado = playlistDAO.crear(titulo, usuarioActivo.getIdUsuario());
		}
		return resultado;
	}

	/**
	 * Borra una playlist por su id.
	 *
	 * @param idPlaylist id de la playlist
	 * @return true si se ha borrado correctamente
	 */
	public boolean borrarPlaylist(int idPlaylist) {
		boolean resultado = playlistDAO.borrar(idPlaylist);
		return resultado;
	}

	/**
	 * Anade una cancion a una playlist comprobando el limite FREE.
	 *
	 * @param idPlaylist id de la playlist
	 * @param idCancion id de la cancion
	 * @return true si se ha anadido correctamente
	 * @throws LimiteFreeException si el usuario FREE supera el limite de canciones
	 */
	public boolean anadirCancionPlaylist(int idPlaylist, int idCancion) throws LimiteFreeException {
		Cliente cliente = getClienteActivo();
		int total = playlistDAO.contarCanciones(idPlaylist);
		if(cliente != null && !cliente.puedeAnadirCancionAPlaylist(total)){
			throw new LimiteFreeException("Un cliente FREE no puede anadir mas de "
					+ ClienteFree.MAX_CANCIONES_POR_PLAYLIST + " canciones por playlist.");
		}
		boolean resultado = playlistDAO.agregarCancion(idPlaylist, idCancion);
		return resultado;
	}

	/**
	 * Quita una cancion de una playlist.
	 *
	 * @param idPlaylist id de la playlist
	 * @param idCancion id de la cancion
	 * @return true si se ha quitado correctamente
	 */
	public boolean quitarCancionPlaylist(int idPlaylist, int idCancion) {
		boolean resultado = playlistDAO.quitarCancion(idPlaylist, idCancion);
		return resultado;
	}

	/**
	 * Devuelve las canciones de una playlist.
	 *
	 * @param idPlaylist id de la playlist
	 * @return lista de canciones
	 */
	public ArrayList<Cancion> getCancionesPlaylist(int idPlaylist) {
		ArrayList<Cancion> lstCanciones = playlistDAO.obtenerCanciones(idPlaylist);
		return lstCanciones;
	}

	/**
	 * Devuelve una playlist por su id.
	 *
	 * @param idPlaylist id de la playlist
	 * @return playlist encontrada
	 */
	public Playlist getPlaylistById(int idPlaylist) {
		Playlist playlist = playlistDAO.obtenerPorId(idPlaylist);
		return playlist;
	}

	/**
	 * Exporta todas las playlists del usuario activo a un fichero de texto.
	 *
	 * @param ruta ruta del fichero de destino
	 * @throws IOException si hay un error al escribir el fichero
	 */
	public void exportarPlaylists(String ruta) throws IOException {
		if(usuarioActivo == null){
			throw new IOException("No hay usuario activo");
		}
		ArrayList<Playlist> lstPlaylists = getPlaylistsUsuario();
		try(BufferedWriter escritor = new BufferedWriter(new FileWriter(ruta))){
			for(Playlist playlist : lstPlaylists){
				escritor.write("#Playlist:" + playlist.getTitulo());
				escritor.newLine();
				for(Cancion cancion : playlist.getCanciones()){
					escritor.write(cancion.getIdAudio() + ";" + cancion.getTitulo() + ";" + cancion.getDuracion());
					escritor.newLine();
				}
			}
		}
	}

	/**
	 * Importa playlists desde un fichero de texto, borrando las actuales.
	 *
	 * @param ruta ruta del fichero a leer
	 * @throws IOException si hay un error al leer el fichero
	 * @throws LimiteFreeException si se supera el limite FREE al importar
	 */
	public void importarPlaylists(String ruta) throws IOException, LimiteFreeException {
		if(usuarioActivo == null){
			throw new IOException("No hay usuario activo");
		}
		for(Playlist playlist : getPlaylistsUsuario()){
			playlistDAO.borrar(playlist.getIdPlaylist());
		}
		try(BufferedReader lector = new BufferedReader(new FileReader(ruta))){
			String linea;
			int idPlaylistActual = -1;
			while((linea = lector.readLine()) != null){
				linea = linea.trim();
				if(!linea.isEmpty()){
					if(linea.startsWith("#Playlist:")){
						String titulo = linea.substring("#Playlist:".length()).trim();
						crearPlaylist(titulo);
						Playlist playlistNueva = getPlaylistPorTitulo(titulo);
						if(playlistNueva != null){
							idPlaylistActual = playlistNueva.getIdPlaylist();
						}
					}else if(idPlaylistActual > 0){
						String[] partes = linea.split(";");
						try {
							int idCancion = Integer.parseInt(partes[0]);
							anadirCancionPlaylist(idPlaylistActual, idCancion);
						} catch(NumberFormatException ex){
							System.out.println("Error leyendo cancion: " + ex.getMessage());
						}
					}
				}
			}
		}
	}

	/**
	 * Devuelve el numero de reproducciones de un audio.
	 *
	 * @param idAudio id del audio
	 * @return numero de reproducciones
	 */
	public int getReproduccionesDe(int idAudio) {
		int reproducciones = reproduccionDAO.contarReproduccionesAudio(idAudio);
		return reproducciones;
	}

	/**
	 * Devuelve el numero de reproducciones de un audio filtrado por anio, mes y semana.
	 * Cualquier parametro a 0 se ignora.
	 *
	 * @param idAudio id del audio
	 * @param anio anio (0 = todos)
	 * @param mes mes (0 = todos)
	 * @param semana semana ISO (0 = todas)
	 * @return numero de reproducciones
	 */
	public int getReproduccionesFiltradas(int idAudio, int anio, int mes, int semana) {
		int reproducciones = reproduccionDAO.contarReproduccionesAudioFiltrado(idAudio, anio, mes, semana);
		return reproducciones;
	}

	/**
	 * Devuelve el top de musicos con sus reproducciones filtradas.
	 *
	 * @param anio anio a filtrar (0 = todos)
	 * @param mes mes a filtrar (0 = todos)
	 * @param semana semana ISO (0 = todas)
	 * @return lista de Object[] donde [0]=Musico, [1]=Integer (total reproducciones)
	 */
	public ArrayList<Object[]> getTopMusicosFiltrado(int anio, int mes, int semana) {
		ArrayList<Object[]> lstTop = artistaDAO.getTopMusicosFiltrado(anio, mes, semana);
		return lstTop;
	}

	/**
	 * Busca una playlist del usuario activo por titulo.
	 *
	 * @param titulo titulo de la playlist
	 * @return playlist encontrada o null si no existe
	 */
	public Playlist getPlaylistPorTitulo(String titulo) {
		Playlist playlist = null;
		if(usuarioActivo != null){
			playlist = playlistDAO.obtenerPorUsuarioYTitulo(usuarioActivo.getIdUsuario(), titulo);
		}
		return playlist;
	}

	/**
	 * Crea un nuevo musico en la base de datos.
	 *
	 * @param musico musico nuevo
	 * @return true si se ha creado correctamente
	 */
	public boolean crearMusico(Musico musico) {
		boolean resultado = artistaDAO.insertar(musico);
		return resultado;
	}

	/**
	 * Modifica un musico existente.
	 *
	 * @param musico musico con datos nuevos
	 * @return true si se ha modificado
	 */
	public boolean modificarMusico(Musico musico) {
		boolean resultado = artistaDAO.modificar(musico);
		return resultado;
	}

	/**
	 * Borra un musico por su id.
	 *
	 * @param idMusico id del musico
	 * @return true si se ha borrado
	 */
	public boolean borrarMusico(int idMusico) {
		boolean resultado = artistaDAO.borrar(idMusico);
		return resultado;
	}

	/**
	 * Crea un nuevo podcaster.
	 *
	 * @param podcaster podcaster nuevo
	 * @return true si se ha creado
	 */
	public boolean crearPodcaster(Podcaster podcaster) {
		boolean resultado = artistaDAO.insertar(podcaster);
		return resultado;
	}

	/**
	 * Modifica un podcaster existente.
	 *
	 * @param podcaster podcaster con datos nuevos
	 * @return true si se ha modificado
	 */
	public boolean modificarPodcaster(Podcaster podcaster) {
		boolean resultado = artistaDAO.modificar(podcaster);
		return resultado;
	}

	/**
	 * Borra un podcaster por su id.
	 *
	 * @param idPodcaster id del podcaster
	 * @return true si se ha borrado
	 */
	public boolean borrarPodcaster(int idPodcaster) {
		boolean resultado = artistaDAO.borrar(idPodcaster);
		return resultado;
	}

	/**
	 * Devuelve todos los albumes.
	 *
	 * @return lista de albumes
	 */
	public ArrayList<Album> getTodosAlbumes() {
		ArrayList<Album> lstAlbumes = albumDAO.obtenerTodos();
		return lstAlbumes;
	}

	/**
	 * Crea un album nuevo.
	 *
	 * @param album album nuevo
	 * @return true si se ha creado
	 */
	public boolean crearAlbum(Album album) {
		boolean resultado = albumDAO.insertar(album);
		return resultado;
	}

	/**
	 * Modifica un album existente.
	 *
	 * @param album album con datos nuevos
	 * @return true si se ha modificado
	 */
	public boolean modificarAlbum(Album album) {
		boolean resultado = albumDAO.modificar(album);
		return resultado;
	}

	/**
	 * Borra un album por id.
	 *
	 * @param idAlbum id del album
	 * @return true si se ha borrado
	 */
	public boolean borrarAlbum(int idAlbum) {
		boolean resultado = albumDAO.borrar(idAlbum);
		return resultado;
	}

	/**
	 * Devuelve todas las canciones.
	 *
	 * @return lista de canciones
	 */
	public ArrayList<Cancion> getTodasCanciones() {
		ArrayList<Cancion> lstCanciones = cancionDAO.obtenerTodas();
		return lstCanciones;
	}

	/**
	 * Crea una cancion nueva.
	 *
	 * @param cancion cancion a crear
	 * @return true si se ha creado
	 */
	public boolean crearCancion(Cancion cancion) {
		boolean resultado = cancionDAO.insertar(cancion);
		return resultado;
	}

	/**
	 * Modifica una cancion existente.
	 *
	 * @param cancion cancion con datos nuevos
	 * @return true si se ha modificado
	 */
	public boolean modificarCancion(Cancion cancion) {
		boolean resultado = cancionDAO.modificar(cancion);
		return resultado;
	}

	/**
	 * Borra una cancion por su id.
	 *
	 * @param idCancion id de la cancion
	 * @return true si se ha borrado
	 */
	public boolean borrarCancion(int idCancion) {
		boolean resultado = cancionDAO.borrar(idCancion);
		return resultado;
	}

	/**
	 * Devuelve todos los podcasts.
	 *
	 * @return lista de podcasts
	 */
	public ArrayList<Podcast> getTodosPodcasts() {
		ArrayList<Podcast> lstPodcasts = podcastDAO.obtenerTodos();
		return lstPodcasts;
	}

	/**
	 * Crea un podcast nuevo.
	 *
	 * @param podcast podcast a crear
	 * @return true si se ha creado
	 */
	public boolean crearPodcast(Podcast podcast) {
		boolean resultado = podcastDAO.insertar(podcast);
		return resultado;
	}

	/**
	 * Modifica un podcast existente.
	 *
	 * @param podcast podcast con datos nuevos
	 * @return true si se ha modificado
	 */
	public boolean modificarPodcast(Podcast podcast) {
		boolean resultado = podcastDAO.modificar(podcast);
		return resultado;
	}

	/**
	 * Borra un podcast por su id.
	 *
	 * @param idPodcast id del podcast
	 * @return true si se ha borrado
	 */
	public boolean borrarPodcast(int idPodcast) {
		boolean resultado = podcastDAO.borrar(idPodcast);
		return resultado;
	}

	/**
	 * Registra una reproduccion de un audio para el usuario activo.
	 *
	 * @param idAudio id del audio reproducido
	 * @return true si se ha registrado correctamente
	 */
	public boolean registrarReproduccion(int idAudio) {
		boolean resultado = false;
		if(usuarioActivo != null){
			resultado = reproduccionDAO.registrarReproduccion(usuarioActivo.getIdUsuario(), idAudio);
		}
		return resultado;
	}

	/**
	 * Obtiene un anuncio aleatorio desde la base de datos.
	 *
	 * @return anuncio aleatorio o null si no hay anuncios
	 */
	public Anuncio getAnuncioAleatorio() {
		Anuncio anuncio = anuncioDAO.obtenerAleatorio();
		return anuncio;
	}

	/**
	 * Obtiene la lista de canciones favoritas del usuario activo.
	 *
	 * @return lista de canciones favoritas
	 */
	public ArrayList<Cancion> getCancionesFavoritas() {
		ArrayList<Cancion> lstFavoritas = new ArrayList<Cancion>();
		if(usuarioActivo != null){
			lstFavoritas = favoritoDAO.obtenerFavoritos(usuarioActivo.getIdUsuario());
		}
		return lstFavoritas;
	}
	
	/**
	 * Devuelve los audios (canciones y podcasts) de una playlist.
	 *
	 * @param idPlaylist id de la playlist
	 * @return lista de audios
	 */
	public ArrayList<Audio> getAudiosPlaylist(int idPlaylist) {
	    return playlistDAO.obtenerAudiosDePlaylist(idPlaylist);
	}
}
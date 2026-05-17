package Modelo.DAO;

import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import Modelo.POO.*;
import Modelo.UTILS.*;

public class PlayListDAO {

	private UsuarioDAO usuarioDAO = new UsuarioDAO();
	private CancionDAO cancionDAO = new CancionDAO();

	/**
	 * Anadir una cancion a una playlist buscando la playlist por nombre de usuario y titulo.
	 * Comprueba primero si la cancion ya existe en la playlist.
	 *
	 * @param idUsuario      id del usuario propietario
	 * @param nombrePlaylist titulo de la playlist
	 * @param idCancion      id de la cancion a anadir
	 * @return true si se ha anadido correctamente
	 */
	public boolean anadirCancionPlaylistPorNombre(int idUsuario, String nombrePlaylist, int idCancion) {
		boolean anadido = false;
		Connection con = null;
		PreparedStatement stBuscar = null;
		PreparedStatement stExiste = null;
		PreparedStatement stInsertar = null;
		ResultSet rs = null;
		ResultSet rsExiste = null;

		try {
			con = DBUtils.getConnection();

			stBuscar = con.prepareStatement(SQL_Queries.SELECT_PLAYLIST_BY_USUARIO_NOMBRE);
			stBuscar.setInt(1, idUsuario);
			stBuscar.setString(2, nombrePlaylist);
			rs = stBuscar.executeQuery();

			if(rs.next()){
				int idPlaylist = rs.getInt("id_playlist");

				stExiste = con.prepareStatement(SQL_Queries.SELECT_CANCION_EXISTE_PLAYLIST);
				stExiste.setInt(1, idPlaylist);
				stExiste.setInt(2, idCancion);
				rsExiste = stExiste.executeQuery();

				if(!rsExiste.next()){
					stInsertar = con.prepareStatement(SQL_Queries.INSERT_CANCION_PLAYLIST);
					stInsertar.setInt(1, idPlaylist);
					stInsertar.setInt(2, idCancion);
					int filas = stInsertar.executeUpdate();
					if(filas > 0){
						anadido = true;
					}
					stInsertar.close();
				}

				rsExiste.close();
				stExiste.close();
			}

			rs.close();
			stBuscar.close();
			con.close();

		}catch(Exception e){
			String mensaje = e.getMessage();
			if(mensaje != null && mensaje.contains("FREE")){
				JOptionPane.showMessageDialog(null, mensaje, "Limite FREE", JOptionPane.WARNING_MESSAGE);
			}else{
				JOptionPane.showMessageDialog(null, "No se pudo anadir la cancion a la playlist", "Playlist", JOptionPane.WARNING_MESSAGE);
			}
		}

		return anadido;
	}

	/**
	 * Crea una nueva playlist para un usuario.
	 * El limite FREE esta controlado por un trigger en la base de datos.
	 *
	 * @param titulo    titulo de la nueva playlist
	 * @param idUsuario id del usuario propietario
	 * @return true si se ha creado correctamente
	 */
	public boolean crear(String titulo, int idUsuario) {
		boolean creado = false;
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_CREAR_PLAYLIST);
			st.setString(1, titulo);
			st.setInt(2, idUsuario);
			st.executeUpdate();
			creado = true;

		}catch(SQLException sql){
			System.out.println("Error BBDD PlayListDAO crear: " + sql.getMessage());
		}catch(Exception e){
			System.out.println("Error generico PlayListDAO crear: " + e.getMessage());
		}finally{
			cerrar(con, st, null);
		}

		return creado;
	}

	/**
	 * Borra una playlist por su id.
	 *
	 * @param idPlaylist id de la playlist a borrar
	 * @return true si se ha borrado correctamente
	 */
	public boolean borrar(int idPlaylist) {
		boolean borrado = false;
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_BORRAR_PLAYLIST);
			st.setInt(1, idPlaylist);
			st.executeUpdate();
			borrado = true;

		}catch(SQLException sql){
			System.out.println("Error BBDD PlayListDAO borrar: " + sql.getMessage());
		}catch(Exception e){
			System.out.println("Error generico PlayListDAO borrar: " + e.getMessage());
		}finally{
			cerrar(con, st, null);
		}

		return borrado;
	}

	/**
	 * Anade una cancion a una playlist.
	 * El limite FREE esta controlado por un trigger en la base de datos.
	 *
	 * @param idPlaylist id de la playlist
	 * @param idCancion  id de la cancion a anadir
	 * @return true si se ha anadido correctamente
	 */
	public boolean agregarCancion(int idPlaylist, int idCancion) {
		boolean agregado = false;
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_AGREGAR_CANCION_PLAYLIST);
			st.setInt(1, idPlaylist);
			st.setInt(2, idCancion);
			st.executeUpdate();
			agregado = true;

		}catch(SQLException sql){
			System.out.println("Error BBDD PlayListDAO agregarCancion: " + sql.getMessage());
		}catch(Exception e){
			System.out.println("Error generico PlayListDAO agregarCancion: " + e.getMessage());
		}finally{
			cerrar(con, st, null);
		}

		return agregado;
	}

	/**
	 * Quita una cancion de una playlist.
	 *
	 * @param idPlaylist id de la playlist
	 * @param idCancion  id de la cancion a quitar
	 * @return true si se ha quitado correctamente
	 */
	public boolean quitarCancion(int idPlaylist, int idCancion) {
		boolean quitado = false;
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_QUITAR_CANCION_PLAYLIST);
			st.setInt(1, idPlaylist);
			st.setInt(2, idCancion);
			st.executeUpdate();
			quitado = true;

		}catch(SQLException sql){
			System.out.println("Error BBDD PlayListDAO quitarCancion: " + sql.getMessage());
		}catch(Exception e){
			System.out.println("Error generico PlayListDAO quitarCancion: " + e.getMessage());
		}finally{
			cerrar(con, st, null);
		}

		return quitado;
	}

	/**
	 * Devuelve una playlist por su id.
	 *
	 * @param idPlaylist id de la playlist
	 * @return playlist encontrada o null si no existe
	 */
	public Playlist obtenerPorId(int idPlaylist) {
		Playlist playlist = null;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_PLAYLIST_BY_ID);
			st.setInt(1, idPlaylist);
			rs = st.executeQuery();

			if(rs.next()){
				playlist = mapearPlaylist(rs);
			}

		}catch(SQLException sql){
			System.out.println("Error BBDD PlayListDAO obtenerPorId: " + sql.getMessage());
		}catch(Exception e){
			System.out.println("Error generico PlayListDAO obtenerPorId: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

		return playlist;
	}

	/**
	 * Devuelve todas las playlists de la base de datos.
	 * Se usa para las estadisticas globales (Top Playlist).
	 *
	 * @return lista de todas las playlists ordenadas por fecha de creacion DESC
	 */
	public ArrayList<Playlist> obtenerTodas() {
		ArrayList<Playlist> lstPlaylists = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_TODAS_PLAYLISTS);
			rs = st.executeQuery();

			while(rs.next()){
				lstPlaylists.add(mapearPlaylist(rs));
			}

		}catch(SQLException sql){
			System.out.println("Error BBDD PlayListDAO obtenerTodas: " + sql.getMessage());
		}catch(Exception e){
			System.out.println("Error generico PlayListDAO obtenerTodas: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

		return lstPlaylists;
	}

	/**
	 * Devuelve todas las playlists de un usuario.
	 *
	 * @param idUsuario id del usuario
	 * @return lista de playlists del usuario
	 */
	public ArrayList<Playlist> obtenerPorUsuario(int idUsuario) {
		ArrayList<Playlist> lstPlaylists = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_PLAYLISTS_POR_USUARIO);
			st.setInt(1, idUsuario);
			rs = st.executeQuery();

			while(rs.next()){
				lstPlaylists.add(mapearPlaylist(rs));
			}

		}catch(SQLException sql){
			System.out.println("Error BBDD PlayListDAO obtenerPorUsuario: " + sql.getMessage());
		}catch(Exception e){
			System.out.println("Error generico PlayListDAO obtenerPorUsuario: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

		return lstPlaylists;
	}

	/**
	 * Cuenta cuantas playlists tiene un usuario.
	 * Se usa para el control del limite FREE.
	 *
	 * @param idUsuario id del usuario
	 * @return numero de playlists del usuario
	 */
	public int contarPorUsuario(int idUsuario) {
		int total = 0;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.COUNT_PLAYLISTS_USUARIO);
			st.setInt(1, idUsuario);
			rs = st.executeQuery();

			if(rs.next()){
				total = rs.getInt(1);
			}

		}catch(SQLException sql){
			System.out.println("Error BBDD PlayListDAO contarPorUsuario: " + sql.getMessage());
		}catch(Exception e){
			System.out.println("Error generico PlayListDAO contarPorUsuario: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

		return total;
	}

	/**
	 * Cuenta cuantas canciones tiene una playlist.
	 * Se usa para el control del limite FREE.
	 *
	 * @param idPlaylist id de la playlist
	 * @return numero de canciones en la playlist
	 */
	public int contarCanciones(int idPlaylist) {
		int total = 0;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.COUNT_CANCIONES_PLAYLIST);
			st.setInt(1, idPlaylist);
			rs = st.executeQuery();

			if(rs.next()){
				total = rs.getInt(1);
			}

		}catch(SQLException sql){
			System.out.println("Error BBDD PlayListDAO contarCanciones: " + sql.getMessage());
		}catch(Exception e){
			System.out.println("Error generico PlayListDAO contarCanciones: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

		return total;
	}

	/**
	 * Devuelve la lista de canciones de una playlist.
	 *
	 * @param idPlaylist id de la playlist
	 * @return lista de canciones
	 */
	public ArrayList<Cancion> obtenerCanciones(int idPlaylist) {
		ArrayList<Cancion> lstCanciones = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_CANCIONES_PLAYLIST);
			st.setInt(1, idPlaylist);
			rs = st.executeQuery();

			while(rs.next()){
				Cancion cancion = cancionDAO.obtenerPorId(rs.getInt("id_cancion"));
				if(cancion != null){
					lstCanciones.add(cancion);
				}
			}

		}catch(SQLException sql){
			System.out.println("Error BBDD PlayListDAO obtenerCanciones: " + sql.getMessage());
		}catch(Exception e){
			System.out.println("Error generico PlayListDAO obtenerCanciones: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

		return lstCanciones;
	}

	/**
	 * Devuelve una playlist de un usuario buscando por titulo.
	 *
	 * @param idUsuario id del usuario propietario
	 * @param titulo    titulo de la playlist
	 * @return playlist encontrada o null si no existe
	 */
	public Playlist obtenerPorUsuarioYTitulo(int idUsuario, String titulo) {
		Playlist playlist = null;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_PLAYLIST_BY_USUARIO_TITULO);
			st.setInt(1, idUsuario);
			st.setString(2, titulo);
			rs = st.executeQuery();

			if(rs.next()){
				playlist = mapearPlaylist(rs);
			}

		}catch(SQLException sql){
			System.out.println("Error BBDD PlayListDAO obtenerPorUsuarioYTitulo: " + sql.getMessage());
		}catch(Exception e){
			System.out.println("Error generico PlayListDAO obtenerPorUsuarioYTitulo: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

		return playlist;
	}

	/**
	 * Devuelve la lista de audios (canciones y podcasts) de una playlist.
	 *
	 * @param idPlaylist id de la playlist
	 * @return lista de audios (Cancion y Podcast)
	 */
	public ArrayList<Audio> obtenerAudiosDePlaylist(int idPlaylist) {
	    ArrayList<Audio> lista = new ArrayList<>();
	    Connection con = null;
	    PreparedStatement st = null;
	    ResultSet rs = null;

	    try {
	        con = DBUtils.getConnection();
	        st = con.prepareStatement(
	            "SELECT pc.id_cancion, a.tipo " +
	            "FROM playlist_cancion pc " +
	            "JOIN audio a ON pc.id_cancion = a.id_audio " +
	            "WHERE pc.id_playlist = ?");
	        st.setInt(1, idPlaylist);
	        rs = st.executeQuery();
	        
	        while (rs.next()) {
	            int idAudio = rs.getInt("id_cancion");
	            String tipo = rs.getString("tipo");
	            
	            if ("CANCION".equals(tipo)) {
	                Cancion cancion = cancionDAO.obtenerPorId(idAudio);
	                if (cancion != null) {
	                    lista.add(cancion);
	                }
	            } else if ("PODCAST".equals(tipo)) {
	                PodcastDAO podcastDAO = new PodcastDAO();
	                Podcast podcast = podcastDAO.obtenerPorId(idAudio);
	                if (podcast != null) {
	                    lista.add(podcast);
	                }
	            }
	        }
	    } catch (SQLException sql) {
	        System.out.println("Error BBDD PlayListDAO obtenerAudiosDePlaylist: " + sql.getMessage());
	    } catch (Exception e) {
	        System.out.println("Error generico PlayListDAO obtenerAudiosDePlaylist: " + e.getMessage());
	    } finally {
	        cerrar(con, st, rs);
	    }
	    return lista;
	}
	/**
	 * Convierte una fila del ResultSet en un objeto Playlist.
	 *
	 * @param rs fila del resultado de la consulta
	 * @return playlist mapeada
	 * @throws SQLException si hay error al leer el ResultSet
	 */
	private Playlist mapearPlaylist(ResultSet rs) throws SQLException {
	    Playlist playlist = new Playlist();
	    playlist.setIdPlaylist(rs.getInt("id_playlist"));
	    playlist.setTitulo(rs.getString("titulo"));
	    playlist.setFechaCreacion(rs.getDate("fecha_creacion").toLocalDate());
	    playlist.setCliente((Cliente) usuarioDAO.obtenerPorId(rs.getInt("id_usuario")));
	    playlist.setCanciones(obtenerCanciones(playlist.getIdPlaylist())); 
	    playlist.setAudios(obtenerAudiosDePlaylist(playlist.getIdPlaylist())); 
	    return playlist;
	}
	/**
	 * Cierra los recursos de base de datos de forma segura.
	 *
	 * @param con conexion a cerrar
	 * @param st  sentencia a cerrar
	 * @param rs  resultado a cerrar
	 */
	private void cerrar(Connection con, Statement st, ResultSet rs) {
		try { if(rs != null) rs.close(); } catch(Exception e) {}
		try { if(st != null) st.close(); } catch(Exception e) {}
		try { if(con != null) con.close(); } catch(Exception e) {}
	}
}
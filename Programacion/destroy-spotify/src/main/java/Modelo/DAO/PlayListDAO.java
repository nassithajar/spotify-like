package Modelo.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import Modelo.POO.Cancion;
import Modelo.POO.Cliente;
import Modelo.POO.Playlist;
import Modelo.UTILS.DBUtils;
import Modelo.UTILS.SQL_Queries;

public class PlayListDAO {
	private UsuarioDAO usuarioDAO = new UsuarioDAO();
	private CancionDAO cancionDAO = new CancionDAO();

// HAJAR --------------------------------------------------------------------------------------------------
	public boolean añadirCancionPlaylist(int idUsuario, String nombrePlaylist, int idCancion) {

		boolean ok = false;

		try {

			Connection conn = DBUtils.getConnection();

			PreparedStatement stmt1 = conn.prepareStatement(SQL_Queries.SELECT_PLAYLIST_BY_USUARIO_NOMBRE);

			stmt1.setInt(1, idUsuario);
			stmt1.setString(2, nombrePlaylist);

			ResultSet rs = stmt1.executeQuery();

			if (rs.next()) {

				int idPlaylist = rs.getInt("id_playlist");

				PreparedStatement stmtExiste = conn.prepareStatement(SQL_Queries.SELECT_CANCION_EXISTE_PLAYLIST);

				stmtExiste.setInt(1, idPlaylist);
				stmtExiste.setInt(2, idCancion);

				ResultSet rsExiste = stmtExiste.executeQuery();

				if (rsExiste.next()) {

					ok = false;

				} else {

					PreparedStatement stmt2 = conn.prepareStatement(SQL_Queries.INSERT_CANCION_PLAYLIST);

					stmt2.setInt(1, idPlaylist);
					stmt2.setInt(2, idCancion);

					int filas = stmt2.executeUpdate();

					if (filas > 0) {
						ok = true;
					}

					stmt2.close();
				}

				rsExiste.close();
				stmtExiste.close();
			}

			rs.close();
			stmt1.close();
			conn.close();

		} catch (Exception e) {

			String mensaje = e.getMessage();
			if (mensaje != null && mensaje.contains("FREE")) {

				JOptionPane.showMessageDialog(null, mensaje, "Limite FREE", JOptionPane.WARNING_MESSAGE);

			} else {

				JOptionPane.showMessageDialog(null, "No se pudo añadir la canción a la playlist", "Playlist",
						JOptionPane.WARNING_MESSAGE);
			}
		}

		return ok;
	}

//MOHAMMED -------------------------------------------------------------------------------------------
// Crear playlist (limite FREE controlado por trigger)
	public boolean crear(String titulo, int idUsuario) {
		boolean ok = false;
		Connection conn = null;
		CallableStatement stmt = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareCall(SQL_Queries.CALL_CREAR_PLAYLIST);
			stmt.setString(1, titulo);
			stmt.setInt(2, idUsuario);
			stmt.executeUpdate();
			ok = true;
		} catch (SQLException sql) {
			System.out.println("Error con BBDD " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e) {
			}
		}
		return ok;
	}

	// Borrar playlist
	public boolean borrar(int idPlaylist) {
		boolean ok = false;
		Connection conn = null;
		CallableStatement stmt = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareCall(SQL_Queries.CALL_BORRAR_PLAYLIST);
			stmt.setInt(1, idPlaylist);
			stmt.executeUpdate();
			ok = true;
		} catch (SQLException sql) {
			System.out.println("Error con BBDD " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e) {
			}
		}
		return ok;
	}

	// Anadir cancion a playlist (limite FREE controlado por trigger)
	public boolean agregarCancion(int idPlaylist, int idCancion) {
		boolean ok = false;
		Connection conn = null;
		CallableStatement stmt = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareCall(SQL_Queries.CALL_AGREGAR_CANCION_PLAYLIST);
			stmt.setInt(1, idPlaylist);
			stmt.setInt(2, idCancion);
			stmt.executeUpdate();
			ok = true;
		} catch (SQLException sql) {
			System.out.println("Error con BBDD " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e) {
			}
		}
		return ok;
	}

	// Quitar cancion de playlist
	public boolean quitarCancion(int idPlaylist, int idCancion) {
		boolean ok = false;
		Connection conn = null;
		CallableStatement stmt = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareCall(SQL_Queries.CALL_QUITAR_CANCION_PLAYLIST);
			stmt.setInt(1, idPlaylist);
			stmt.setInt(2, idCancion);
			stmt.executeUpdate();
			ok = true;
		} catch (SQLException sql) {
			System.out.println("Error con BBDD " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e) {
			}
		}
		return ok;
	}

	// Obtener una playlist por id
	public Playlist obtenerPorId(int idPlaylist) {
		Playlist playlist = null;
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.SELECT_PLAYLIST_BY_ID);
			stmt.setInt(1, idPlaylist);
			rs = stmt.executeQuery();
			if (rs.next()) {
				playlist = mapearPlaylist(rs);
			}
		} catch (SQLException sql) {
			System.out.println("Error con BBDD " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {
			}
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e) {
			}
		}
		return playlist;
	}

	// Playlists de un usuario
	public ArrayList<Playlist> obtenerPorUsuario(int idUsuario) {
		ArrayList<Playlist> lista = new ArrayList<>();
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.SELECT_PLAYLISTS_POR_USUARIO);
			stmt.setInt(1, idUsuario);
			rs = stmt.executeQuery();
			while (rs.next()) {
				lista.add(mapearPlaylist(rs));
			}
		} catch (SQLException sql) {
			System.out.println("Error con BBDD " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {
			}
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e) {
			}
		}
		return lista;
	}

	// Cuantas playlists tiene un usuario (control limite FREE)
	public int contarPorUsuario(int idUsuario) {
		int total = 0;
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.COUNT_PLAYLISTS_USUARIO);
			stmt.setInt(1, idUsuario);
			rs = stmt.executeQuery();
			if (rs.next()) {
				total = rs.getInt(1);
			}
		} catch (SQLException sql) {
			System.out.println("Error con BBDD " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {
			}
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e) {
			}
		}
		return total;
	}

	// Cuantas canciones tiene una playlist (control limite FREE)
	public int contarCanciones(int idPlaylist) {
		int total = 0;
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.COUNT_CANCIONES_PLAYLIST);
			stmt.setInt(1, idPlaylist);
			rs = stmt.executeQuery();
			if (rs.next()) {
				total = rs.getInt(1);
			}
		} catch (SQLException sql) {
			System.out.println("Error con BBDD " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {
			}
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e) {
			}
		}
		return total;
	}

	// Lista de canciones de la playlist
	public ArrayList<Cancion> obtenerCanciones(int idPlaylist) {
		ArrayList<Cancion> lista = new ArrayList<>();
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.SELECT_CANCIONES_PLAYLIST);
			stmt.setInt(1, idPlaylist);
			rs = stmt.executeQuery();
			while (rs.next()) {
				Cancion c = cancionDAO.obtenerPorId(rs.getInt("id_cancion"));
				if (c != null) {
					lista.add(c);
				}
			}
		} catch (SQLException sql) {
			System.out.println("Error con BBDD " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {
			}
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e) {
			}
		}
		return lista;
	}

	private Playlist mapearPlaylist(ResultSet rs) throws SQLException {
		Playlist playlist = new Playlist();
		playlist.setIdPlaylist(rs.getInt("id_playlist"));
		playlist.setTitulo(rs.getString("titulo"));
		playlist.setFechaCreacion(rs.getDate("fecha_creacion").toLocalDate());
		playlist.setCliente((Cliente) usuarioDAO.obtenerPorId(rs.getInt("id_usuario")));
		playlist.setCanciones(obtenerCanciones(playlist.getIdPlaylist()));
		return playlist;
	}

	/**
	 * Obtiene una playlist concreta de un usuario por su titulo.
	 *
	 * @param idUsuario identificador del usuario propietario de la playlist
	 * @param titulo    titulo de la playlist que se quiere buscar
	 * @return playlist encontrada o null si no existe
	 */
	public Playlist obtenerPorUsuarioYTitulo(int idUsuario, String titulo) {

		Playlist playlist = null;
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {

			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.SELECT_PLAYLIST_BY_USUARIO_TITULO);
			stmt.setInt(1, idUsuario);
			stmt.setString(2, titulo);

			rs = stmt.executeQuery();

			if (rs.next()) {
				playlist = mapearPlaylist(rs);
			}

		} catch (SQLException sql) {

			System.out.println("Error con BBDD " + sql.getMessage());

		} catch (Exception e) {

			System.out.println("Error generico " + e.getMessage());

		} finally {

			try {
				if (rs != null) {
					rs.close();
				}
			} catch (Exception e) {
			}

			try {
				if (stmt != null) {
					stmt.close();
				}
			} catch (Exception e) {
			}

			try {
				if (conn != null) {
					conn.close();
				}
			} catch (Exception e) {
			}
		}

		return playlist;
	}

}

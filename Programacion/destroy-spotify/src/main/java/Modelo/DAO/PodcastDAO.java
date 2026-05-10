package Modelo.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Modelo.POO.Podcast;
import Modelo.POO.Podcaster;
import Modelo.UTILS.DBUtils;
import Modelo.UTILS.SQL_Queries;

public class PodcastDAO {

	private ArtistaDAO artistaDAO = new ArtistaDAO();

	// Insertar podcast (audio + podcast)
	public boolean insertar(Podcast podcast) {
		boolean ok = false;
		Connection conn = null;
		CallableStatement stmt = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareCall(SQL_Queries.CALL_INSERTAR_PODCAST);
			stmt.setString(1, podcast.getTitulo());
			stmt.setInt(2, podcast.getDuracion());
			stmt.setString(3, podcast.getImagen());
			stmt.setInt(4, podcast.getPodcaster().getIdArtista());
			stmt.setString(5, podcast.getColaboradores());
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

	// Modificar podcast
	public boolean modificar(Podcast podcast) {
		boolean ok = false;
		Connection conn = null;
		CallableStatement stmt = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareCall(SQL_Queries.CALL_MODIFICAR_PODCAST);
			stmt.setInt(1, podcast.getIdAudio());
			stmt.setString(2, podcast.getTitulo());
			stmt.setInt(3, podcast.getDuracion());
			stmt.setString(4, podcast.getImagen());
			stmt.setInt(5, podcast.getPodcaster().getIdArtista());
			stmt.setString(6, podcast.getColaboradores());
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

	// Borrar podcast (cascade en audio)
	public boolean borrar(int idAudio) {
		boolean ok = false;
		Connection conn = null;
		CallableStatement stmt = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareCall(SQL_Queries.CALL_BORRAR_PODCAST);
			stmt.setInt(1, idAudio);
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

	// Obtener podcast por id
	public Podcast obtenerPorId(int idAudio) {
		Podcast podcast = null;
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.SELECT_PODCAST_BY_ID);
			stmt.setInt(1, idAudio);
			rs = stmt.executeQuery();
			if (rs.next()) {
				podcast = mapearPodcast(rs);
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
		return podcast;
	}

	// Lista de todos los podcasts
	public ArrayList<Podcast> obtenerTodos() {
		ArrayList<Podcast> lista = new ArrayList<>();
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.SELECT_TODOS_PODCASTS);
			rs = stmt.executeQuery();
			while (rs.next()) {
				lista.add(mapearPodcast(rs));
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

	// Podcasts de un podcaster
	public ArrayList<Podcast> obtenerPorPodcaster(int idPodcaster) {
		ArrayList<Podcast> lista = new ArrayList<>();
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.SELECT_PODCASTS_POR_PODCASTER);
			stmt.setInt(1, idPodcaster);
			rs = stmt.executeQuery();
			while (rs.next()) {
				lista.add(mapearPodcast(rs));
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

	private Podcast mapearPodcast(ResultSet rs) throws SQLException {
		Podcast podcast = new Podcast();
		podcast.setIdAudio(rs.getInt("id_audio"));
		podcast.setTitulo(rs.getString("titulo"));
		podcast.setDuracion(rs.getInt("duracion"));
		podcast.setImagen(rs.getString("imagen"));
		podcast.setPodcaster((Podcaster) artistaDAO.obtenerPorId(rs.getInt("id_podcaster")));
		podcast.setArchivoAudio(rs.getString("archivo_podcast"));
		podcast.setColaboradores(rs.getString("colaboradores"));
		return podcast;
	}
}

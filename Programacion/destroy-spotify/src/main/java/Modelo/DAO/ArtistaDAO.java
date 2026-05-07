package Modelo.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Modelo.POO.Artista;
import Modelo.POO.Musico;
import Modelo.POO.Podcaster;
import Modelo.POO.enums.TipoMusico;
import Modelo.UTILS.DBUtils;
import Modelo.UTILS.SQL_Queries;

public class ArtistaDAO {
	/**
	 * Obtiene la lista de todos los músicos desde la base de datos.
	 * 
	 * @return ArrayList<Musico> lista de músicos disponibles
	 */
	public ArrayList<Musico> getMusicos() {
		ArrayList<Musico> lista = new ArrayList<>();

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.SELECT_MUSICOS);
			rs = stmt.executeQuery();

			while (rs.next()) {
				int id = rs.getInt("id_artista");
				String nombre = rs.getString("nombre");
				String imagen = rs.getString("imagen");
				String genero = rs.getString("genero");
				String descripcion = rs.getString("descripcion");
				String tipoMusicoStr = rs.getString("tipo_musico");

				TipoMusico tipoMusico = TipoMusico.valueOf(tipoMusicoStr);

				Musico m = new Musico(id, nombre, imagen, genero, descripcion, tipoMusico);
				lista.add(m);
			}

		} catch (Exception e) {
			System.out.println("Error getMusicos: " + e.getMessage());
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
	/**
	 * Calcula el número total de reproducciones de un artista.
	 * 
	 * @param idArtista id del artista
	 * @return int total de reproducciones
	 */

	public int getReproduccionesArtista(int idArtista) {
		int total = 0;

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.SELECT_REPRODUCCIONES_ARTISTA);
			stmt.setInt(1, idArtista);
			rs = stmt.executeQuery();

			if (rs.next()) {
				total = rs.getInt("total");
			}

		} catch (Exception e) {
			System.out.println("Error reproducciones: " + e.getMessage());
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
	/**
	 * Obtiene un artista específico a partir de su id.
	 * 
	 * @param idArtista id del artista
	 * @return Artista objeto artista encontrado o null si no existe
	 */

	public Artista getArtistaById(int idArtista) {
		Artista artista = null;

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.SELECT_ARTISTA_BY_ID);
			stmt.setInt(1, idArtista);
			rs = stmt.executeQuery();

			if (rs.next()) {
				int id = rs.getInt("id_artista");
				String nombre = rs.getString("nombre");
				String imagen = rs.getString("imagen");
				String genero = rs.getString("genero");
				String descripcion = rs.getString("descripcion");
				String tipoMusicoStr = rs.getString("tipo_musico");

				TipoMusico tipoMusico = TipoMusico.valueOf(tipoMusicoStr);

				artista = new Musico(id, nombre, imagen, genero, descripcion, tipoMusico);
			}

		} catch (Exception e) {
			System.out.println("Error getArtistaById: " + e.getMessage());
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

		return artista;
	}
	public ArrayList<String> getAlbumesPorArtista(int idArtista) {
	    ArrayList<String> lista = new ArrayList<>();

	    Connection conn = null;
	    PreparedStatement stmt = null;
	    ResultSet rs = null;

	    try {
	        conn = DBUtils.getConnection();
	        stmt = conn.prepareStatement(SQL_Queries.SELECT_ALBUMES_POR_ARTISTA);
	        stmt.setInt(1, idArtista);

	        rs = stmt.executeQuery();

	        while (rs.next()) {
	            String titulo = rs.getString("titulo");
	            int anio = rs.getInt("anio_publicacion");

	            lista.add(titulo + " (" + anio + ")");
	        }

	    } catch (Exception e) {
	        System.out.println("Error albums: " + e.getMessage());
	    } finally {
	        try { if (rs != null) rs.close(); } catch (Exception e) {}
	        try { if (stmt != null) stmt.close(); } catch (Exception e) {}
	        try { if (conn != null) conn.close(); } catch (Exception e) {}
	    }

	    return lista;
	}
// Metodos MOHAMMED ------------------------------------------------

// Lista solo de podcasters (para "Descubrir podcast")
	public ArrayList<Podcaster> obtenerPodcasters() {
		ArrayList<Podcaster> lista = new ArrayList<>();
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.SELECT_PODCASTERS);
			rs = stmt.executeQuery();
			while (rs.next()) {
				lista.add((Podcaster) mapearArtista(rs));
			}
		} catch (SQLException sql) {
			System.out.println("Error con BBDD " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try { if (rs != null) rs.close(); } catch (Exception e) {}
			try { if (stmt != null) stmt.close(); } catch (Exception e) {}
			try { if (conn != null) conn.close(); } catch (Exception e) {}
		}
		return lista;
	}

	// Mapear fila a Musico o Podcaster
	private Artista mapearArtista(ResultSet rs) throws SQLException {
		int id = rs.getInt("id_artista");
		String nombre = rs.getString("nombre");
		String imagen = rs.getString("imagen");
		String genero = rs.getString("genero");
		String desc = rs.getString("descripcion");
		String tipo = rs.getString("tipo");

		if ("MUSICO".equals(tipo)) {
			String tm = rs.getString("tipo_musico");
			TipoMusico tipoMus = (tm != null) ? TipoMusico.valueOf(tm) : TipoMusico.SOLISTA;
			return new Musico(id, nombre, imagen, genero, desc, tipoMus);
		} else {
			return new Podcaster(id, nombre, imagen, genero, desc);
		}
	}


	public Artista obtenerPorId(int idArtista) {

		Artista artista = null;

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {

			conn = DBUtils.getConnection();

			stmt = conn.prepareStatement(SQL_Queries.SELECT_ARTISTA_BY_ID);
			stmt.setInt(1, idArtista);

			rs = stmt.executeQuery();

			if (rs.next()) {

				if ("MUSICO".equals(rs.getString("tipo"))) {

					Musico musico = new Musico();
					musico.setIdArtista(rs.getInt("id_artista"));
					musico.setNombre(rs.getString("nombre"));
					musico.setImagen(rs.getString("imagen"));
					musico.setGenero(rs.getString("genero"));
					musico.setDescripcion(rs.getString("descripcion"));
					artista = musico;

				} else {

					Podcaster podcaster = new Podcaster();
					podcaster.setIdArtista(rs.getInt("id_artista"));
					podcaster.setNombre(rs.getString("nombre"));
					podcaster.setImagen(rs.getString("imagen"));
					podcaster.setGenero(rs.getString("genero"));
					podcaster.setDescripcion(rs.getString("descripcion"));
					artista = podcaster;
				}
			}

		} catch (Exception e) {

			System.out.println("Error ArtistaDAO obtenerPorId: " + e.getMessage());

		} finally {

			try {

				if (rs != null) {
					rs.close();
				}

				if (stmt != null) {
					stmt.close();
				}

				if (conn != null) {
					conn.close();
				}

			} catch (Exception e) {

				System.out.println(e.getMessage());
			}
		}

		return artista;
	}



}

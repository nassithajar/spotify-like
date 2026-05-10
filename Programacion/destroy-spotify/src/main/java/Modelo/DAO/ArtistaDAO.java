package Modelo.DAO;

import java.sql.*;
import java.util.ArrayList;
import Modelo.POO.*;
import Modelo.POO.enums.TipoMusico;
import Modelo.UTILS.*;

public class ArtistaDAO {

	/**
	 * Obtiene la lista de todos los musicos desde la base de datos.
	 * 
	 * @return lista de musicos disponibles
	 */
	public ArrayList<Musico> getMusicos() {
		ArrayList<Musico> lstMusico = new ArrayList<>();

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_MUSICOS);
			rs = st.executeQuery();

			while (rs.next()) {
				int id = rs.getInt("id_artista");
				String nombre = rs.getString("nombre");
				String imagen = rs.getString("imagen");
				String genero = rs.getString("genero");
				String descripcion = rs.getString("descripcion");
				String tipoMusicoStr = rs.getString("tipo_musico");

				TipoMusico tipoMusico = TipoMusico.valueOf(tipoMusicoStr);

				Musico m = new Musico(id, nombre, imagen, genero, descripcion, tipoMusico);
				lstMusico.add(m);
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
				if (st != null)
					st.close();
			} catch (Exception e) {
			}
			try {
				if (con != null)
					con.close();
			} catch (Exception e) {
			}
		}

		return lstMusico;
	}

	/**
	 * Calcula el numero total de reproducciones de un artista.
	 * 
	 * @param id del artista
	 * @return total de reproducciones
	 */

	public int getReproduccionesArtista(int idArtista) {
		int total = 0;

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_REPRODUCCIONES_ARTISTA);
			st.setInt(1, idArtista);
			rs = st.executeQuery();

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
				if (st != null)
					st.close();
			} catch (Exception e) {
			}
			try {
				if (con != null)
					con.close();
			} catch (Exception e) {
			}
		}

		return total;
	}

	/**
	 * Obtiene un artista específico a partir de su id.
	 * 
	 * @param id del artista
	 * @return artista encontrado o null si no existe
	 */

	public Artista getArtistaById(int idArtista) {
		Artista artista = null;

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_ARTISTA_BY_ID);
			st.setInt(1, idArtista);
			rs = st.executeQuery();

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
				if (st != null)
					st.close();
			} catch (Exception e) {
			}
			try {
				if (con != null)
					con.close();
			} catch (Exception e) {
			}
		}

		return artista;
	}

	/**
	 * obtenir Albumes Por Artista
	 * 
	 * @param idArtista
	 * @return
	 */
	public ArrayList<String> getAlbumesPorArtista(int idArtista) {
		ArrayList<String> lstAlbumArt = new ArrayList<>();

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_ALBUMES_POR_ARTISTA);
			st.setInt(1, idArtista);

			rs = st.executeQuery();

			while (rs.next()) {
				String titulo = rs.getString("titulo");
				int anio = rs.getInt("anio_publicacion");

				lstAlbumArt.add(titulo + " (" + anio + ")");
			}

		} catch (Exception e) {
			System.out.println("Error albums: " + e.getMessage());
		} finally {
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {
			}
			try {
				if (st != null)
					st.close();
			} catch (Exception e) {
			}
			try {
				if (con != null)
					con.close();
			} catch (Exception e) {
			}
		}

		return lstAlbumArt;
	}

	/*
	 * Lista solo de podcasters para "Descubrir podcast"
	 */
	public ArrayList<Podcaster> obtenerPodcasters() {

		ArrayList<Podcaster> lstPodcasters = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_PODCASTERS);
			rs = st.executeQuery();

			while (rs.next()) {
				lstPodcasters.add((Podcaster) mapearArtista(rs));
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
				if (st != null)
					st.close();
			} catch (Exception e) {
			}
			try {
				if (con != null)
					con.close();
			} catch (Exception e) {
			}
		}
		return lstPodcasters;
	}

	/**
	 * Mapear fila a Musico o Podcaster
	 * 
	 * @param rs
	 * @return Artista
	 * @throws SQLException
	 */
	private Artista mapearArtista(ResultSet rs) throws SQLException {
		Artista artista = null;
		int id = rs.getInt("id_artista");
		String nombre = rs.getString("nombre");
		String imagen = rs.getString("imagen");
		String genero = rs.getString("genero");
		String desc = rs.getString("descripcion");
		String tipo = rs.getString("tipo");

		if ("MUSICO".equals(tipo)) {
			String tm = rs.getString("tipo_musico");
			TipoMusico tipoMus;

			if (tm != null) {
				tipoMus = TipoMusico.valueOf(tm);
			} else {
				tipoMus = TipoMusico.SOLISTA;
			}

			artista = new Musico(id, nombre, imagen, genero, desc, tipoMus);
		} else {
			artista = new Podcaster(id, nombre, imagen, genero, desc);
		}

		return artista;
	}

	/**
	 * obtenir artista por id
	 * 
	 * @param idArtista
	 * @return
	 */
	public Artista obtenerPorId(int idArtista) {
		Artista artista = null;

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_ARTISTA_BY_ID);
			st.setInt(1, idArtista);

			rs = st.executeQuery();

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
				if (st != null) {
					st.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}
		return artista;
	}

	/**
	 * Inserta un artista (musico o podcaster) usando el procedimiento almacenado
	 * insertar_artista.
	 *
	 * @param artista a insertar
	 * @return true si se ha insertado correctamente
	 */
	public boolean insertar(Artista artista) {
		boolean insertar = false;
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_INSERTAR_ARTISTA);
			st.setString(1, artista.getNombre());
			st.setString(2, artista.getImagen());
			st.setString(3, artista.getGenero());
			st.setString(4, artista.getDescripcion());
			st.setString(5, artista.getTipo().name()); // MUSICO o PODCASTER

			// Solo si es musico se manda el tipo_musico, sino NULL
			if (artista instanceof Musico) {
				Musico m = (Musico) artista;
				if (m.getTipomusic() != null) {
					st.setString(6, m.getTipomusic().name());
				} else {
					st.setNull(6, java.sql.Types.VARCHAR);
				}
			} else {
				st.setNull(6, java.sql.Types.VARCHAR);
			}

			st.executeUpdate();
			insertar = true;

		} catch (SQLException sql) {
			System.out.println("Error BBDD insertar artista: " + sql.getMessage()) ;
		}catch (Exception e) {
			System.out.println("Error generico insertar artista: " + e.getMessage()) ;
		} finally{
			try {
				if (st != null)
					st.close();
			} catch (Exception e){
			}
			try{
				if(con != null)
					con.close();
			}catch (Exception e) {
			}
		}
		return insertar;
	}

	/**
	 * Modifica un artista existente.
	 *
	 * @param artista con los nuevos datos (id obligatorio)
	 * @return true si se ha modificado correctamente
	 */
	public  boolean modificar(Artista artista) {
		boolean modificado = false;
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_MODIFICAR_ARTISTA);
			st.setInt(1, artista.getIdArtista());
			st.setString(2, artista.getNombre());
			st.setString(3, artista.getImagen());
			st.setString(4, artista.getGenero());
			st.setString(5, artista.getDescripcion());

			if (artista instanceof Musico) {
				Musico m = (Musico) artista;
				
				if (m.getTipomusic() != null) {
					st.setString(6, m.getTipomusic().name());
				}else{
					st.setNull(6, java.sql.Types.VARCHAR);
				}
			} else{
				st.setNull(6, java.sql.Types.VARCHAR);
			}

			st.executeUpdate();
			modificado = true;
			
		}catch (SQLException sql) {
			System.out.println("Error BBDD modificar artista: " + sql.getMessage());
		} catch(Exception e) {
			System.out.println("Error generico modificar artista: " + e.getMessage());
		} finally{
			try {
				if (st != null)
					st.close();
			} catch (Exception e) {
			}
			try {
				if(con != null)
					con.close();
			}catch (Exception e){
			}
		}
		return modificado;
	}

	/**
	 * Borra un artista por su id.
	 *
	 * @param idArtista  del artista
	 * @return true si se ha borrado correctamente
	 */
	public boolean borrar(int idArtista) {
		boolean borrado = false;
		
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_BORRAR_ARTISTA);
			st.setInt(1, idArtista);
			st.executeUpdate();
			borrado = true;
			
		} catch (SQLException sql) {
			System.out.println("Error BBDD borrar artista: " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico borrar artista: " + e.getMessage());
		} finally {
			try{
				if (st != null)
					st.close();
			}catch (Exception e) {
			}
			try {
				if (con != null)
					con.close();
			} catch (Exception e){
			}
		}
	return borrado;
	}

	/**
	 * Devuelve el ultimo id (mas grande) insertado en la tabla artista. Util para
	 * refrescar la lista despues de un insert.
	 *
	 * @return id del ultimo artista o -1 si no hay
	 */
	public int getUltimoId() {
		int id = -1;
		
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.GET_ULTIMO_ID_ARTISTA);
			rs = st.executeQuery();
			if (rs.next()) {
				id = rs.getInt(1);
			}
		}catch (Exception e) {
			System.out.println("Error getUltimoId artista: " + e.getMessage());
		} finally {
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {
			}
			try {
				if (st != null)
					st.close();
			} catch (Exception e) {
			}
			try {
				if (con != null)
					con.close();
			}catch (Exception e) {
			}
		}
		return id;
	}	
}

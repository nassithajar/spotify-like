package Modelo.DAO;

import java.sql.*;
import java.util.ArrayList;
import Modelo.POO.*;
import Modelo.UTILS.*;

public class CancionDAO {

	/**
	 * Obtiene las canciones de un album.
	 *
	 * @param idAlbum id del album
	 * @return lista de canciones del album
	 */
	public ArrayList<Cancion> getCancionesPorAlbum(int idAlbum) {
		ArrayList<Cancion> lstCanciones = new ArrayList<>();

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_CANCIONES_POR_ALBUM);
			st.setInt(1, idAlbum);
			rs = st.executeQuery();

			while (rs.next()) {
				Album album = new Album();
				album.setIdAlbum(rs.getInt("id_album"));

				Cancion c = new Cancion(rs.getInt("id_audio"), rs.getString("titulo"), rs.getInt("duracion"),
						rs.getString("imagen"), album, new ArrayList<>());

				lstCanciones.add(c);
			}

		} catch (SQLException e) {
			System.out.println("Error SQL getCancionesPorAlbum: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Error general getCancionesPorAlbum: " + e.getMessage());
		}finally {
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
			try{
				if (con != null)
					con.close();
			} catch(Exception e) {
			}
		}

		return lstCanciones;
	}

	/**
	 * Obtiene una cancion por su id.
	 *
	 * @param idCancion id de la cancion
	 * @return cancion encontrada o null
	 */
	public Cancion obtenerPorId( int idCancion) {
		Cancion cancion = null;
		
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try{
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_CANCION_BY_ID);
			st.setInt(1, idCancion);
			rs = st.executeQuery();

			if (rs.next()) {
				Album album = new Album();
				album.setIdAlbum(rs.getInt("id_album"));

				cancion = new Cancion();
				cancion.setIdAudio(rs.getInt("id_audio"));
				cancion.setTitulo(rs.getString("titulo"));
				cancion.setDuracion(rs.getInt("duracion"));
				cancion.setImagen(rs.getString("imagen"));
				cancion.setAlbum(album);
				cancion.setArtistasInvitados(new ArrayList<>());
			}

		}catch (SQLException e) {
			System.out.println("Error SQL obtenerPorId: " + e.getMessage());
		} catch(Exception e) {
			System.out.println("Error general obtenerPorId: " + e.getMessage());
		}finally {
			try{
				if (rs != null)
					rs.close();
			}catch (Exception e) {
			}
			try {
				if (st != null)
					st.close();
			} catch (Exception e) {
			}
			try {
				if(con != null)
					con.close();
			}catch (Exception e) {
			}
		}

	return cancion;
	}

	/**
	 * Devuelve todas las canciones de la base de datos.
	 *
	 * @return lista de canciones
	 */
	public ArrayList< Cancion> obtenerTodas() {
		ArrayList<Cancion> lstCanciones = new ArrayList<>();
		Connection con = null ;
		PreparedStatement st = null;
		ResultSet rs = null ;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_TODAS_CANCIONES);
			rs = st.executeQuery();

			while (rs.next()) {
				Album album = new Album();
				album.setIdAlbum(rs.getInt("id_album"));

				Cancion c = new Cancion(rs.getInt("id_audio"), rs.getString("titulo"), rs.getInt("duracion"),
						rs.getString("imagen"), album, new ArrayList<>());
				
				lstCanciones.add(c);
			}

		} catch (SQLException e) {
			System.out.println("Error SQL obtenerTodas: " + e.getMessage());
		}catch (Exception e) {
			System.out.println("Error general obtenerTodas: " + e.getMessage());
		} finally{
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {
			}
			try {
				if (st != null)
					st.close();
			}catch(Exception e) {
			}
			try {
				if (con != null)
					con.close();
			} catch (Exception e) {
			}
		}

		return lstCanciones;
	}

	/**
	 * Inserta una cancion en la base de datos. Tambien inserta los artistas
	 * invitados si los hay.
	 *
	 * @param cancion cancion a insertar
	 * @return true si se ha insertado correctamente
	 */
	public boolean  insertar(Cancion cancion) {
		boolean exito = false;
		
		Connection con = null;
		CallableStatement st = null;
		PreparedStatement stInv = null;
		PreparedStatement stId = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();

			// Insertar cancion
			st = con.prepareCall(SQL_Queries.CALL_INSERTAR_CANCION);
			st.setString(1, cancion.getTitulo());
			st.setInt(2, cancion.getDuracion());
			st.setString(3, cancion.getImagen());
			st.setInt(4, cancion.getAlbum().getIdAlbum());
			st.executeUpdate();

			// Obtener el ID generado
			stId = con.prepareStatement("SELECT LAST_INSERT_ID()");
			rs = stId.executeQuery();
			int nuevoId = -1;
			if (rs.next()) {
				nuevoId = rs.getInt(1);
			}
			rs.close();
			stId.close();

			//Insertar artistas invitados
			if (nuevoId > 0 && cancion.getArtistasInvitados() != null) {
				for (Artista a : cancion.getArtistasInvitados()) {
					stInv = con.prepareStatement(SQL_Queries.INSERT_INVITADO);
					stInv.setInt(1, nuevoId);
					stInv.setInt(2, a.getIdArtista());
					stInv.executeUpdate();
					stInv.close();
				}
			}
			exito = true;

		} catch (SQLException e) {
			System.out.println("Error SQL insertar cancion: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Error general insertar cancion: " + e.getMessage());
		} finally {
			try {
				if (rs != null)
					rs.close();
			} catch(Exception e) {
			}
			try {
				if(stId != null)
					stId.close();
			} catch(Exception e) {
			}
			try{
				if (stInv != null)
					stInv.close();
			} catch (Exception e) {
			}
			try {
				if (st != null)
					st.close();
			}catch (Exception e) {
			}
			try {
				if (con != null)
					con.close();
			}catch (Exception e) {
			}
		}

		return exito;
	}

	/**
	 * Modifica una cancion existente.
	 *
	 * @param cancion cancion con los nuevos datos
	 * @return true si se ha modificado correctamente
	 */
	public boolean modificar( Cancion cancion) {
		boolean exito = false;
		
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_MODIFICAR_CANCION);
			st.setInt(1, cancion.getIdAudio());
			st.setString(2, cancion.getTitulo());
			st.setInt(3, cancion.getDuracion());
			st.setString(4, cancion.getImagen());
			st.setInt(5, cancion.getAlbum().getIdAlbum());
			st.executeUpdate();
			exito = true;

		} catch (SQLException e) {
			System.out.println("Error SQL modificar cancion: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Error general modificar cancion: " + e.getMessage());
		} finally {
			try {
				if (st != null)
					st.close();
			} catch(Exception e) {
			}
			try{
				if (con != null)
					con.close();
			}catch (Exception e) {
			}
		}

	return exito;
	}

	/**
	 * Borra una cancion por su id.
	 *
	 * @param idAudio id de la cancion
	 * @return true si se ha borrado correctamente
	 */
	public boolean borrar( int idAudio) {
		boolean exito = false;
		
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_BORRAR_CANCION);
			st.setInt(1, idAudio);
			st.executeUpdate();
			exito = true;

		} catch (SQLException e) {
			System.out.println("Error SQL borrar cancion: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Error general borrar cancion: " + e.getMessage());
		} finally {
			try {
				if (st != null)
					st.close();
			} catch (Exception e) {
			}
			try{
				if (con != null)
					con.close();
			}catch (Exception e) {
			}
		}

		return exito;
	}
}
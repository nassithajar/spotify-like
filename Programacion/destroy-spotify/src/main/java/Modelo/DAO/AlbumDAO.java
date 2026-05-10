package Modelo.DAO;

import java.sql.*;
import java.util.ArrayList;
import Modelo.POO.*;
import Modelo.UTILS.*;

public class AlbumDAO {

/*
 * Devuelve la lista completa de albumes por musico .
 *
 */
	public ArrayList<Album> getAlbumesPorArtista(int idArtista ){

		ArrayList<Album> lista = new ArrayList<>() ;

		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs  = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_ALBUMES_POR_ARTISTA );
			st.setInt(1, idArtista);
			 rs = st.executeQuery();

			while ( rs.next()) {
				Musico m = new Musico();
				m.setIdArtista(rs.getInt("id_artista"));
				m.setNombre(rs.getString("nombre_artista"));

				Album a = new Album(rs.getInt("id_album"), rs.getString("titulo"), rs.getString("genero"),
						rs.getString("descripcion"), rs.getInt("anio_publicacion"), rs.getString("imagen_portada"), m);

				lista.add(a);
			}

		}catch (Exception e) {
			System.out.println("Error AlbumDAO: " + e.getMessage());
		}finally {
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

		return lista ;
	}

/*
 * obtener Album Por Id
 */
	public  Album obtenerPorId( int idAlbum){

		Album album = null;

		Connection con = null;
		 PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			stmt = con.prepareStatement( SQL_Queries.SELECT_ALBUM_BY_ID_CON_ARTISTA);
			stmt.setInt(1, idAlbum);
			rs = stmt.executeQuery();

			if(rs.next()) {
				Musico musico = new Musico() ;
				musico.setIdArtista(rs.getInt("id_artista"));
				musico.setNombre(rs.getString("nombre_artista"));
				
				album = new Album(rs.getInt("id_album"), rs.getString("titulo"), rs.getString("genero"),
						rs.getString("descripcion"), rs.getInt("anio_publicacion"), rs.getString("imagen_portada"),
						musico);
			}
		} catch(Exception e) {
			System.out.println("Error AlbumDAO obtenerPorId: " + e.getMessage());
		}finally {
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try{
				if (con != null)
					con.close();
			} catch (Exception e){
			}
		}

		return album ;
	}

	/**
	 * Devuelve la lista completa de albumes con su musico asociado.
	 *
	 * @return lista de albumes
	 */
	public ArrayList<Album> obtenerTodos(){
		
		ArrayList<Album> lista = new ArrayList<>() ;
		
		Connection con = null;
		PreparedStatement  st = null;
		ResultSet rs = null ;
		
		try{
			con = DBUtils.getConnection();
			st = con.prepareStatement( SQL_Queries.SELECT_TODOS_ALBUMES_CON_ARTISTA) ;
			rs = st.executeQuery();
			
			while(rs.next()) {
				Musico m = new Musico();
				m.setIdArtista(rs.getInt("id_artista"));
				m.setNombre(rs.getString("nombre_artista"));

				Album a = new Album(rs.getInt("id_album"), rs.getString("titulo"), rs.getString("genero"),
						rs.getString("descripcion"), rs.getInt("anio_publicacion"), rs.getString("imagen_portada"), m);
				lista.add(a) ;
			}
		}catch (Exception e) {
			System.out.println("Error AlbumDAO obtenerTodos: " + e.getMessage());
		} finally {
			try {
				if (rs != null)
					rs.close();
			} catch(Exception e) {
			}
			try{
				if (st != null)
					st.close();
			} catch(Exception e) {
			}
			try {
				if (con != null)
					con.close();
			}catch (Exception e) {
			}
		}
	return lista;
	}

	/**
	 * Inserta un album llamando al procedimiento insertar_album.
	 *
	 * @param album a insertar 
	 * @return true si se ha insertado
	 */
	public boolean insertar( Album album) {
		boolean insertado = false;
		Connection con = null;
		CallableStatement st = null;
		
		try{
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_INSERTAR_ALBUM);
			
			st.setString(1, album.getTitulo());
			st.setString(2, album.getGenero());
			st.setString(3, album.getDescripcion());
			st.setInt(4, album.getAnioPublicacion());
			st.setString(5, album.getImagenPortada());
			st.setInt(6, album.getArtista().getIdArtista());
			st.executeUpdate();
			
			insertado = true;
			
		} catch (SQLException sql) {
			System.out.println("Error BBDD insertar album: " + sql.getMessage());
		} catch(Exception e) {
			System.out.println("Error generico insertar album: " + e.getMessage());
		}finally {
			try {
				if (st != null)
					st.close();
			} catch(Exception e) {
			}
			try {
				if (con != null)
					con.close();
			} catch (Exception e){
			}
		}
		return insertado ;
	}

	/**
	 * Modifica un album existente.
	 *
	 * @param album album con los nuevos datos (id obligatorio)
	 * @return true si se ha modificado
	 */
	public  boolean modificar(Album album) {
		boolean modificado = false;
		Connection con = null;
		CallableStatement st = null;
		PreparedStatement stArt = null;
		
		try{
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_MODIFICAR_ALBUM);
			
			st.setInt(1, album.getIdAlbum()) ;
			st.setString(2, album.getTitulo());
			st.setString(3, album.getGenero());
			st.setString(4, album.getDescripcion());
			st.setInt(5, album.getAnioPublicacion()) ;
			st.setString(6, album.getImagenPortada());
			st.executeUpdate() ;

			if(album.getArtista() != null && album.getArtista().getIdArtista() > 0){
				stArt = con.prepareStatement(SQL_Queries.MODIFICAR_ALBUM_SET_ID_ARTISTA);
				stArt.setInt(1, album.getArtista().getIdArtista());
				stArt.setInt(2, album.getIdAlbum());
				stArt.executeUpdate();
			}
			modificado = true;
			
		} catch (SQLException sql) {
			System.out.println("Error BBDD modificar album: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico modificar album: " + e.getMessage());
		} finally {
			try {
				if (stArt != null)
					stArt.close();
			}catch (Exception e) {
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
		return modificado;
	}

	/**
	 * Borra un album por id.
	 *
	 * @param  id del album
	 * @return true si se ha borrado
	 */
	public boolean borrar( int idAlbum){
		
		boolean borrado = false;
		Connection con = null;
		CallableStatement st = null;
		
		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_BORRAR_ALBUM);
			
			st.setInt(1, idAlbum);
			st.executeUpdate();
			
			borrado = true;
			
		} catch (SQLException sql) {
			System.out.println("Error BBDD borrar album: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico borrar album: " + e.getMessage());
		} finally{
			try {
				if (st != null)
					st.close();
			} catch(Exception e) {
			}
			try {
				if(con != null)
					con.close();
			}catch (Exception e){
			}
		}
	return borrado;
	}

}
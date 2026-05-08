package Modelo.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Modelo.POO.Album;
import Modelo.POO.Musico;
import Modelo.UTILS.DBUtils;
import Modelo.UTILS.SQL_Queries;

public class AlbumDAO {

	public ArrayList<Album> getAlbumesPorArtista(int idArtista) {

		ArrayList<Album> lista = new ArrayList<>();

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {

			conn = DBUtils.getConnection();

			stmt = conn.prepareStatement(SQL_Queries.SELECT_ALBUMES_POR_ARTISTA);

			stmt.setInt(1, idArtista);

			rs = stmt.executeQuery();

			while (rs.next()) {

				Musico m = new Musico();

				m.setIdArtista(rs.getInt("id_artista"));

				// CAMBIO: cargamos también el nombre del artista
				m.setNombre(rs.getString("nombre_artista"));

				Album a = new Album(
						rs.getInt("id_album"),
						rs.getString("titulo"),
						rs.getString("genero"),
						rs.getString("descripcion"),
						rs.getInt("anio_publicacion"),
						rs.getString("imagen_portada"),
						m
				);

				lista.add(a);
			}

		} catch (Exception e) {

			System.out.println("Error AlbumDAO: " + e.getMessage());
		}

		return lista;
	}
	public Album obtenerPorId(int idAlbum) {

		Album album = null;

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {

			conn = DBUtils.getConnection();

			stmt = conn.prepareStatement(SQL_Queries.SELECT_ALBUM_BY_ID_CON_ARTISTA);

			stmt.setInt(1, idAlbum);

			rs = stmt.executeQuery();

			if (rs.next()) {

				Musico musico = new Musico();

				musico.setIdArtista(rs.getInt("id_artista"));
				musico.setNombre(rs.getString("nombre_artista"));

				album = new Album(
						rs.getInt("id_album"),
						rs.getString("titulo"),
						rs.getString("genero"),
						rs.getString("descripcion"),
						rs.getInt("anio_publicacion"),
						rs.getString("imagen_portada"),
						musico
				);
			}

		} catch (Exception e) {

			System.out.println("Error AlbumDAO obtenerPorId: " + e.getMessage());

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

		return album;
	}
}
package Modelo.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Modelo.POO.Album;
import Modelo.POO.Cancion;
import Modelo.UTILS.DBUtils;
import Modelo.UTILS.SQL_Queries;

public class CancionDAO {
	public ArrayList<Cancion> getCancionesPorAlbum(int idAlbum) {
		ArrayList<Cancion> lista = new ArrayList<>();

		try {
			Connection conn = DBUtils.getConnection();
			PreparedStatement stmt = conn.prepareStatement(SQL_Queries.SELECT_CANCIONES_POR_ALBUM);
			stmt.setInt(1, idAlbum);

			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Album album = new Album();
				album.setIdAlbum(rs.getInt("id_album"));

				Cancion c = new Cancion(
						rs.getInt("id_audio"),
						rs.getString("titulo"),
						rs.getInt("duracion"),
						rs.getString("imagen"),
						album,
						new ArrayList<>()
					);

					c.setArchivoAudio(rs.getString("archivo_audio"));

					lista.add(c);
			}

			rs.close();
			stmt.close();
			conn.close();
			

		} catch (Exception e) {
			System.out.println("Error CancionDAO: " + e.getMessage());
		}

		return lista;
	}

	public Cancion obtenerPorId(int idCancion) {

		Cancion cancion = null;

		try {

			Connection conn = DBUtils.getConnection();

			PreparedStatement stmt = conn.prepareStatement(SQL_Queries.SELECT_CANCION_BY_ID);

			stmt.setInt(1, idCancion);

			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {

				Album album = new Album();
				album.setIdAlbum(rs.getInt("id_album"));

				cancion = new Cancion();

				cancion.setIdAudio(rs.getInt("id_audio"));
				cancion.setTitulo(rs.getString("titulo"));
				cancion.setDuracion(rs.getInt("duracion"));
				cancion.setImagen(rs.getString("imagen"));
				cancion.setArchivoAudio(rs.getString("archivo_audio"));
				cancion.setAlbum(album);
				cancion.setArtistasInvitados(new ArrayList<>());
			}

			rs.close();
			stmt.close();
			conn.close();

		} catch (Exception e) {

			System.out.println("Error CancionDAO obtenerPorId: " + e.getMessage());
		}

		return cancion;
	}
}

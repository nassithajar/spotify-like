package Modelo.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Modelo.UTILS.DBUtils;
import Modelo.UTILS.SQL_Queries;

public class PlayListDAO {
	public boolean añadirCancionPlaylist(int idUsuario, String nombrePlaylist, int idCancion) {

		try {

			Connection conn = DBUtils.getConnection();

			PreparedStatement stmt1 = conn.prepareStatement(
					SQL_Queries.SELECT_PLAYLIST_BY_USUARIO_NOMBRE);

			stmt1.setInt(1, idUsuario);
			stmt1.setString(2, nombrePlaylist);

			ResultSet rs = stmt1.executeQuery();

			if (rs.next()) {

				int idPlaylist = rs.getInt("id_playlist");

				PreparedStatement stmt2 = conn.prepareStatement(
						SQL_Queries.INSERT_CANCION_PLAYLIST);

				stmt2.setInt(1, idPlaylist);
				stmt2.setInt(2, idCancion);

				int filas = stmt2.executeUpdate();

				return filas > 0;
			}

		} catch (Exception e) {

			System.out.println(e.getMessage());
		}

		return false;
	}
}

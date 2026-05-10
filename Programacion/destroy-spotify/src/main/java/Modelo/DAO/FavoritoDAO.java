package Modelo.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Modelo.POO.Cancion;
import Modelo.UTILS.DBUtils;
import Modelo.UTILS.SQL_Queries;

public class FavoritoDAO {
	private CancionDAO cancionDAO = new CancionDAO();
	public boolean marcarFavorito(int idUsuario, int idCancion) {
		try {
			Connection conn = DBUtils.getConnection();
			CallableStatement stmt = conn.prepareCall(SQL_Queries.CALL_MARCAR_FAVORITO);

			stmt.setInt(1, idUsuario);
			stmt.setInt(2, idCancion);

			stmt.execute();

			stmt.close();
			conn.close();

			return true;

		} catch (Exception e) {
			System.out.println("Error marcarFavorito: " + e.getMessage());
			return false;
		}
	}
	

	public ArrayList<Cancion> obtenerFavoritos(int idUsuario) {

		ArrayList<Cancion> lista = new ArrayList<Cancion>();

		try {
			Connection conn = DBUtils.getConnection();

			PreparedStatement stmt = conn.prepareStatement(SQL_Queries.SELECT_CANCIONES_FAVORITAS);
			stmt.setInt(1, idUsuario);

			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Cancion c = cancionDAO.obtenerPorId(rs.getInt("id_cancion"));

				if (c != null) {
					lista.add(c);
				}
			}

			rs.close();
			stmt.close();
			conn.close();

		} catch (Exception e) {
			System.out.println("Error obteniendo favoritos: " + e.getMessage());
		}

		return lista;
	}
}

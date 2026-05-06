package Modelo.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;

import Modelo.UTILS.DBUtils;
import Modelo.UTILS.SQL_Queries;

public class FavoritoDAO {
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
}

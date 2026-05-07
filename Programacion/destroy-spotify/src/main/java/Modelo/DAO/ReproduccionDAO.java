package Modelo.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Modelo.UTILS.DBUtils;
import Modelo.UTILS.SQL_Queries;

public class ReproduccionDAO {
	public int contarReproduccionesAudio(int idAudio) {

		int total = 0;

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {

			conn = DBUtils.getConnection();

			stmt = conn.prepareStatement(SQL_Queries.COUNT_REPRODUCCIONES_AUDIO);

			stmt.setInt(1, idAudio);

			rs = stmt.executeQuery();

			if (rs.next()) {

				total = rs.getInt(1);
			}

		} catch (Exception e) {

			System.out.println("Error contando reproducciones: " + e.getMessage());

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

		return total;
	}
}

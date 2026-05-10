package Modelo.DAO;

import java.sql.*;
import Modelo.UTILS.*;

public class FavoritoDAO {

	/**
	 * Marca una cancion como favorita.
	 *
	 * @param idUsuario id del usuario
	 * @param idCancion id de la cancion
	 * @return true si se ha marcado correctamente
	 */
	public boolean marcarFavorito(int idUsuario, int idCancion) {
		boolean exito = false;

		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_MARCAR_FAVORITO);
			st.setInt(1, idUsuario);
			st.setInt(2, idCancion);
			st.executeUpdate();

			exito = true;

		} catch (SQLException e) {
			System.out.println("Error SQL marcarFavorito: " + e.getMessage());
		}catch (Exception e) {
			System.out.println("Error general marcarFavorito: " + e.getMessage());
		} finally{
			try {
				if (st != null)
					st.close();
			} catch(Exception e) {
			}
			try {
				if(con != null)
					con.close();
			}catch (Exception e) {
			}
		}
		return exito;
	}

}

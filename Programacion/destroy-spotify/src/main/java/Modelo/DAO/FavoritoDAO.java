package Modelo.DAO;

import java.sql.*;
import java.util.ArrayList;
import Modelo.POO.*;
import Modelo.UTILS.*;

public class FavoritoDAO {

	private CancionDAO cancionDAO = new CancionDAO();

	/**
	 * Marca una cancion como favorita para un usuario.
	 *
	 * @param idUsuario id del usuario
	 * @param idCancion id de la cancion
	 * @return true si se ha marcado correctamente
	 */
	public boolean marcarFavorito(int idUsuario, int idCancion) {
		boolean marcado = false;
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_MARCAR_FAVORITO);
			st.setInt(1, idUsuario);
			st.setInt(2, idCancion);
			st.execute();
			marcado = true;

		}catch(Exception e){
			System.out.println("Error FavoritoDAO marcarFavorito: " + e.getMessage());
		}finally{
			cerrar(con, st, null);
		}

		return marcado;
	}

	/**
	 * Devuelve las canciones favoritas de un usuario.
	 *
	 * @param idUsuario id del usuario
	 * @return lista de canciones favoritas
	 */
	public ArrayList<Cancion> obtenerFavoritos(int idUsuario) {
		ArrayList<Cancion> lstFavoritos = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_FAVORITOS_USUARIO);
			st.setInt(1, idUsuario);
			rs = st.executeQuery();

			while(rs.next()){
				Cancion cancion = cancionDAO.obtenerPorId(rs.getInt("id_cancion"));
				if(cancion != null){
					lstFavoritos.add(cancion);
				}
			}

		}catch(Exception e){
			System.out.println("Error FavoritoDAO obtenerFavoritos: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

		return lstFavoritos;
	}

	/**
	 * Cierra los recursos de base de datos de forma segura.
	 *
	 * @param con conexion a cerrar
	 * @param st  sentencia a cerrar
	 * @param rs resultado a cerrar
	 */
	private void cerrar(Connection con, Statement st, ResultSet rs) {
		try { if(rs != null) rs.close(); } catch(Exception e) {}
		try { if(st != null) st.close(); } catch(Exception e) {}
		try { if(con != null) con.close(); } catch(Exception e) {}
	}
}
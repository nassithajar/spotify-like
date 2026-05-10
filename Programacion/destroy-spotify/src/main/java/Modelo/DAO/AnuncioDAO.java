package Modelo.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Modelo.POO.Anuncio;
import Modelo.UTILS.DBUtils;
import Modelo.UTILS.SQL_Queries;

public class AnuncioDAO {
	/**
	 * Obtiene un anuncio aleatorio desde la base de datos.
	 *
	 * @return anuncio aleatorio o null si no existe
	 */
	public Anuncio obtenerAleatorio() {

		Anuncio anuncio = null;

		try {

			Connection conn = DBUtils.getConnection();

			PreparedStatement stmt = conn.prepareStatement(SQL_Queries.SELECT_ANUNCIO_ALEATORIO);

			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {

				anuncio = new Anuncio();

				anuncio.setIdAnuncio(rs.getInt("id_anuncio"));
				anuncio.setTitulo(rs.getString("titulo"));
				anuncio.setDescripcion(rs.getString("descripcion"));
				anuncio.setImagen(rs.getString("imagen"));
				anuncio.setArchivoAudio(rs.getString("archivo_audio"));
			}

			rs.close();
			stmt.close();
			conn.close();

		} catch (Exception e) {

			System.out.println("Error AnuncioDAO obtenerAleatorio: " + e.getMessage());
		}

		return anuncio;
	}
}

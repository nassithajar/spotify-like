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
}

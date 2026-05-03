package Modelo.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;

import Modelo.POO.Admin;
import Modelo.POO.Cliente;
import Modelo.POO.ClienteFree;
import Modelo.POO.ClientePremium;
import Modelo.POO.Usuario;
import Modelo.POO.enums.TipoUsuario;
import Modelo.POO.excepciones.LoginIncorrectoException;
import Modelo.POO.excepciones.RegistroInvalidoException;
import Modelo.UTILS.DBUtils;
import Modelo.UTILS.SQL_Queries;

public class UsuarioDAO {

	public Usuario login(String username, String password) throws LoginIncorrectoException {
		Usuario usuario = null;
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.SELECT_USUARIO_LOGIN);
			stmt.setString(1, username);
			stmt.setString(2, password);
			rs = stmt.executeQuery();

			if (rs.next()) {
				usuario = convertirAusuario(rs);
			}
		} catch (SQLException sql) {
			System.out.println("Error con BBDD " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {
			}
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e) {
			}
		}

		if (usuario == null) {
			throw new LoginIncorrectoException("Usuario o contraseña incorrectos");
		}

		return usuario;
	}

	// Registrar cliente FREE o PREMIUM
	public void registrarCliente(Cliente cliente, String password) throws RegistroInvalidoException {
		if (cliente.getTipo() == TipoUsuario.ADMIN) {
			throw new RegistroInvalidoException("No se puede registrar un usuario ADMIN");
		}
		if (existeUsername(cliente.getUsername())) {
			throw new RegistroInvalidoException("El nombre de usuario ya existe");
		}

		Connection conn = null;
		CallableStatement stmt = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareCall(SQL_Queries.CALL_REGISTRAR_CLIENTE);

			stmt.setString(1, cliente.getNombre());
			stmt.setString(2, cliente.getApellido());
			stmt.setString(3, cliente.getIdioma());
			stmt.setString(4, cliente.getUsername());
			stmt.setString(5, password);
			stmt.setDate(6, Date.valueOf(cliente.getFechaNacimiento()));

			String tipoBD = (cliente.getTipo() == TipoUsuario.FREE) ? "FREE" : "PREMIUM";
			stmt.setString(7, tipoBD);

			if (cliente instanceof ClientePremium) {
				ClientePremium p = (ClientePremium) cliente;
				if (p.getFechaRenovacionPremium() != null) {
					stmt.setDate(8, Date.valueOf(p.getFechaRenovacionPremium()));
				} else {
					stmt.setNull(8, Types.DATE);
				}
			} else {
				stmt.setNull(8, Types.DATE);
			}

			stmt.executeUpdate();
		} catch (SQLException sql) {
			throw new RegistroInvalidoException("Error en registro: " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e) {
			}
		}
	}

	// Modificar datos del usuario
	public boolean modificar(int idUsuario, String nombre, String apellido, String idioma, String password) {
		boolean ok = false;
		Connection conn = null;
		CallableStatement stmt = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareCall(SQL_Queries.CALL_MODIFICAR_USUARIO);
			stmt.setInt(1, idUsuario);
			stmt.setString(2, nombre);
			stmt.setString(3, apellido);
			stmt.setString(4, idioma);
			stmt.setString(5, password);
			stmt.executeUpdate();
			ok = true;
		} catch (SQLException sql) {
			System.out.println("Error con BBDD " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e) {
			}
		}
		return ok;
	}

	// Activar / renovar Premium
	public boolean activarPremium(int idUsuario, LocalDate fechaRenovacion) {
		boolean ok = false;
		Connection conn = null;
		CallableStatement stmt = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareCall(SQL_Queries.CALL_ACTIVAR_PREMIUM);
			stmt.setInt(1, idUsuario);
			stmt.setDate(2, Date.valueOf(fechaRenovacion));
			stmt.executeUpdate();
			ok = true;
		} catch (SQLException sql) {
			System.out.println("Error con BBDD " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e) {
			}
		}
		return ok;
	}

	// Obtener un usuario por id
	public Usuario obtenerPorId(int idUsuario) {
		Usuario usuario = null;
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.SELECT_USUARIO_BY_ID);
			stmt.setInt(1, idUsuario);
			rs = stmt.executeQuery();

			if (rs.next()) {
				usuario = convertirAusuario(rs);
			}
		} catch (SQLException sql) {
			System.out.println("Error con BBDD " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {
			}
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e) {
			}
		}
		return usuario;
	}

	// Comprobar si un username ya existe
	public boolean existeUsername(String username) {
		boolean existe = false;
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DBUtils.getConnection();
			stmt = conn.prepareStatement(SQL_Queries.SELECT_USUARIO_BY_USERNAME);
			stmt.setString(1, username);
			rs = stmt.executeQuery();
			existe = rs.next();
		} catch (SQLException sql) {
			System.out.println("Error con BBDD " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico " + e.getMessage());
		} finally {
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {
			}
			try {
				if (stmt != null)
					stmt.close();
			} catch (Exception e) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e) {
			}
		}
		return existe;
	}

	// Convierte una fila en la subclase correspondiente
	private Usuario convertirAusuario(ResultSet rs) throws SQLException {
		Usuario usuario = null;
		String tipo = rs.getString("tipo");

		int id = rs.getInt("id_usuario");
		String nombre = rs.getString("nombre");
		String apellido = rs.getString("apellido");
		String idioma = rs.getString("idioma");
		String username = rs.getString("username");
		String password = rs.getString("password");
		LocalDate fNac = rs.getDate("fecha_nacimiento").toLocalDate();
		LocalDate fReg = rs.getDate("fecha_registro").toLocalDate();

		if ("ADMIN".equals(tipo)) {
			usuario = new Admin(id, nombre, apellido, idioma, username, password, fNac, 0, fReg);
		} else if ("PREMIUM".equals(tipo)) {
			Date fRen = rs.getDate("fecha_renovacion_premium");

			LocalDate fechaRen = null;
			if (fRen != null) {
				fechaRen = fRen.toLocalDate();
			}

			usuario = new ClientePremium(id, nombre, apellido, idioma, username, password, fNac, fReg, fechaRen);
		} else {
			usuario = new ClienteFree(id, nombre, apellido, idioma, username, password, fNac, fReg);
		}

		return usuario;
	}

}

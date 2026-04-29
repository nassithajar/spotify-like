package Modelo.POO;

import java.time.LocalDate;

import Modelo.POO.enums.TipoUsuario;

public abstract class Cliente extends Usuario {

	public Cliente() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Cliente(int idUsuario, String nombre, String apellido, String idioma, String username, String password,
			LocalDate fechaNacimiento, int edad, LocalDate fechaRegistro, TipoUsuario tipo) {
		super(idUsuario, nombre, apellido, idioma, username, password, fechaNacimiento, edad, fechaRegistro, tipo);
		// TODO Auto-generated constructor stub
	}

	public abstract boolean saltarCancion();

	public abstract boolean reproduceAleatorio();

	public abstract boolean muestraAnuncio();

	public abstract boolean crearPlaylist(int totalPlaylists);

}

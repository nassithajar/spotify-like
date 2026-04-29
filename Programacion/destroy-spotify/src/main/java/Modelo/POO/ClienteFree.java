package Modelo.POO;

import java.time.LocalDate;

import Modelo.POO.enums.TipoUsuario;

public class ClienteFree extends Cliente {

	public ClienteFree() {
		super();
		this.tipo=TipoUsuario.FREE;
	}

	public ClienteFree(int idUsuario, String nombre, String apellido, String idioma, String username, String password,
			LocalDate fechaNacimiento, int edad, LocalDate fechaRegistro) {
		super(idUsuario, nombre, apellido, idioma, username, password,
				fechaNacimiento, edad, fechaRegistro, TipoUsuario.FREE);
		// TODO Auto-generated constructor stub
	}
	

	@Override
	public boolean crearPlaylist(int totalPlaylists) {
		return totalPlaylists<3;
	}
	
	@Override
	public boolean saltarCancion() {
		return false;
	}

	@Override
	public boolean reproduceAleatorio() {
		return true;
	}

	@Override
	public boolean muestraAnuncio() {
		return true;
	}

}

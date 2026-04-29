package Modelo.POO;

import java.time.LocalDate;

import Modelo.POO.enums.TipoUsuario;

public class ClientePremium extends Cliente{

	private LocalDate fechaRenovacionPremium;
	public ClientePremium() {
		super();
		this.tipo=TipoUsuario.PREMUIM;
	}

	public ClientePremium(int idUsuario, String nombre, String apellido, String idioma, String username,
			String password, LocalDate fechaNacimiento, int edad, LocalDate fechaRegistro,LocalDate fechaRenovacionPremium) {
		super(idUsuario, nombre, apellido, idioma, username, password, fechaNacimiento, edad, fechaRegistro, TipoUsuario.PREMUIM);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean saltarCancion() {
		return true;
	}

	@Override
	public boolean reproduceAleatorio() {
		return false;
	}

	@Override
	public boolean muestraAnuncio() {
		return false;
	}

	@Override
	public boolean crearPlaylist(int totalPlaylists) {
		return true;
	}

	public LocalDate getFechaRenovacionPremium() {
		return fechaRenovacionPremium;
	}

	public void setFechaRenovacionPremium(LocalDate fechaRenovacionPremium) {
		this.fechaRenovacionPremium = fechaRenovacionPremium;
	}

}

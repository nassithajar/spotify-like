package Modelo.POO;

import Modelo.POO.enums.TipoAudio;
import Modelo.POO.interfaces.Reproducible;

public abstract class Audio implements Reproducible {
	protected int idAudio;
	protected String titulo;
	protected int duracion;
	protected String imagen;
	protected TipoAudio tipo;
	protected boolean reproduciendo;
	protected int segundoActual;

	public Audio() {
		super();
	}

	public Audio(int idAudio, String titulo, int duracion, String imagen, TipoAudio tipo) {
		this.idAudio = idAudio;
		this.titulo = titulo;
		this.duracion = duracion;
		this.imagen = imagen;
		this.tipo = tipo;
		this.reproduciendo = false;
		this.segundoActual = 0;
	}

	public int getIdAudio() {
		return idAudio;
	}

	public void setIdAudio(int idAudio) {
		this.idAudio = idAudio;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	@Override
	public int getDuracion() {
		return duracion;
	}

	public void setDuracion(int duracion) {
		this.duracion = duracion;
	}

	public String getImagen() {
		return imagen;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	public TipoAudio getTipo() {
		return tipo;
	}

	protected void setTipo(TipoAudio tipo) {
		this.tipo = tipo;
	}

	public boolean isReproduciendo() {
		return reproduciendo;
	}

	public int getSegundoActual() {
		return segundoActual;
	}

	public void setSegundoActual(int segundoActual) {
		this.segundoActual = segundoActual;
	}

	@Override
	public void reproducir() {
		this.reproduciendo = true;
	}

	@Override
	public void pausar() {
		this.reproduciendo = false;
	}

	@Override
	public void detener() {
		this.reproduciendo = false;
		this.segundoActual = 0;
	}

	@Override
	public String toString() {
		return titulo;
	}

}

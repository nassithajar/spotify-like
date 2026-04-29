package Modelo.POO;

import Modelo.POO.enums.TipoArtista;

public abstract class Artista {
	protected int idArtista;
	protected String nombre;
	protected String imagen;
	protected String genero;
	protected String descripcion;
	protected TipoArtista tipo;
	
	public Artista() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Artista(int idArtista, String nombre, String imagen, String genero, String descripcion, TipoArtista tipo) {
		this.idArtista = idArtista;
		this.nombre = nombre;
		this.imagen = imagen;
		this.genero = genero;
		this.descripcion = descripcion;
		this.tipo = tipo;
	}

	public int getIdArtista() {
		return idArtista;
	}

	public void setIdArtista(int idArtista) {
		this.idArtista = idArtista;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getImagen() {
		return imagen;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public TipoArtista getTipo() {
		return tipo;
	}

	public void setTipo(TipoArtista tipo) {
		this.tipo = tipo;
	}

	@Override
	public String toString() {
		return nombre;
	}

	
}

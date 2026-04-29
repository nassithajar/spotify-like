package Modelo.POO;

public class Album {
	private int idAlbum;
    private String titulo;
    private String genero;
    private String descripcion;
    private int anioPublicacion;
    private String imagenPortada;
    private Musico artista;
	public Album() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Album(int idAlbum, String titulo, String genero, String descripcion, int anioPublicacion,
			String imagenPortada, Musico artista) {
		this.idAlbum = idAlbum;
		this.titulo = titulo;
		this.genero = genero;
		this.descripcion = descripcion;
		this.anioPublicacion = anioPublicacion;
		this.imagenPortada = imagenPortada;
		this.artista = artista;
	}
	public int getIdAlbum() {
		return idAlbum;
	}
	public void setIdAlbum(int idAlbum) {
		this.idAlbum = idAlbum;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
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
	public int getAnioPublicacion() {
		return anioPublicacion;
	}
	public void setAnioPublicacion(int anioPublicacion) {
		this.anioPublicacion = anioPublicacion;
	}
	public String getImagenPortada() {
		return imagenPortada;
	}
	public void setImagenPortada(String imagenPortada) {
		this.imagenPortada = imagenPortada;
	}
	public Musico getArtista() {
		return artista;
	}
	public void setArtista(Musico artista) {
		this.artista = artista;
	}
	@Override
	public String toString() {
		return titulo;
	}
    

}

package Modelo.POO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Playlist {
	private int idPlaylist;
	private String titulo;
	private LocalDate fechaCreacion;
	private Cliente cliente;
	private List<Cancion> canciones;

	public Playlist() {
		this.canciones = new ArrayList<Cancion>();
	}

	public Playlist(int idPlaylist, String titulo, LocalDate fechaCreacion, Cliente cliente) {
		this.idPlaylist = idPlaylist;
		this.titulo = titulo;
		this.fechaCreacion = fechaCreacion;
		this.cliente = cliente;
		this.canciones = new ArrayList<Cancion>();
	}

	public int getIdPlaylist() {
		return idPlaylist;
	}

	public void setIdPlaylist(int idPlaylist) {
		this.idPlaylist = idPlaylist;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public LocalDate getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(LocalDate fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public List<Cancion> getCanciones() {
		return canciones;
	}

	public void setCanciones(List<Cancion> canciones) {
		this.canciones = canciones;
	}

	public void anadirCancion(Cancion cancion) {
		canciones.add(cancion);
	}

	public void eliminarCancion(Cancion cancion) {
		canciones.remove(cancion);
	}

	@Override
	public String toString() {
		return  titulo ;
	}
	
}

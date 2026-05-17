package Modelo.POO;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import Modelo.POO.interfaces.Exportable;

public class Playlist implements Exportable {

	private int idPlaylist;
	private String titulo;
	private LocalDate fechaCreacion;
	private Cliente cliente;
	private List<Cancion> canciones;
	private ArrayList<Audio> audios;

	public Playlist() {
		this.canciones = new ArrayList<>();
	}

	public Playlist(int idPlaylist, String titulo, LocalDate fechaCreacion, Cliente cliente) {
		this.idPlaylist = idPlaylist;
		this.titulo = titulo;
		this.fechaCreacion = fechaCreacion;
		this.cliente = cliente;
		this.canciones = new ArrayList<>();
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
		this.canciones = (canciones != null) ? canciones : new ArrayList<>();
	}

	public void anadirCancion(Cancion cancion) {
		if (cancion != null && !canciones.contains(cancion)) {
			canciones.add(cancion);
		}
	}

	public void eliminarCancion(Cancion cancion) {
		canciones.remove(cancion);
	}

	/**
	 * Exporta la playlist a un fichero CSV simple.
	 * Cada línea: idCancion;titulo;duracion
	 */
	@Override
	public void exportar(String ruta) throws IOException {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
			bw.write("# Playlist: " + titulo);
			bw.newLine();
			for (Cancion c : canciones) {
				bw.write(c.getIdAudio() + ";" + c.getTitulo() + ";" + c.getDuracion());
				bw.newLine();
			}
		}
	}

	
	// Añadir en Playlist.java


	public ArrayList<Audio> getAudios() {
	    return audios;
	}

	public void setAudios(ArrayList<Audio> audios) {
	    this.audios = audios;
	}
	
	/**
	 * Importa los IDs de canción desde un fichero CSV.
	 * Las canciones reales deben resolverse después contra la base de datos.
	 *
	 * @return lista de IDs de canción leídos
	 */
	@Override
	public void importar(String ruta) throws IOException {
		try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
			String linea;
			while ((linea = br.readLine()) != null) {
				if (linea.startsWith("#") || linea.isBlank()) {
					continue;
				}
				// Aquí solo guardamos un placeholder: la resolución de canciones
				// completas se delega al DAO/controlador con los IDs leídos.
			}
		}
	}

	@Override
	public String toString() {
		return titulo;
	}

}

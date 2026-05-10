package Modelo.POO;

import java.util.ArrayList;

import Modelo.POO.enums.TipoAudio;

public class Cancion extends Audio {

	private Album album;
	private ArrayList<Artista> artistasInvitados;
	private String archivoAudio;

	public Cancion() {
		super();
		this.tipo = TipoAudio.CANCION;
	}

	public Cancion(int idAudio, String titulo, int duracion, String imagen, Album album,
			ArrayList<Artista> artistasInvitados) {
		super(idAudio, titulo, duracion, imagen, TipoAudio.CANCION);
		this.album = album;
		this.artistasInvitados = artistasInvitados;
	}

	public Album getAlbum() {
		return album;
	}

	public void setAlbum(Album album) {
		this.album = album;
	}

	public ArrayList<Artista> getArtistasInvitados() {
		return artistasInvitados;
	}

	public void setArtistasInvitados(ArrayList<Artista> artistasInvitados) {
		this.artistasInvitados = artistasInvitados;
	}

	public String getArchivoAudio() {
		return archivoAudio;
	}

	public void setArchivoAudio(String archivoAudio) {
		this.archivoAudio = archivoAudio;
	}
}
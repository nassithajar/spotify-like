package Modelo.POO;

import Modelo.POO.enums.TipoAudio;

public class Podcast extends Audio {

	private Podcaster podcaster;
	private String colaboradores;
	private String archivoAudio;

	public Podcast() {
		super();
		this.tipo = TipoAudio.PODCAST;
	}

	public Podcast(int idAudio, String titulo, int duracion, String imagen, Podcaster podcaster,
			String colaboradores, String archivoAudio) {
		super(idAudio, titulo, duracion, imagen, TipoAudio.PODCAST);
		this.podcaster = podcaster;
		this.colaboradores = colaboradores;
		this.archivoAudio = archivoAudio;
	}

	public Podcaster getPodcaster() {
		return podcaster;
	}

	public void setPodcaster(Podcaster podcaster) {
		this.podcaster = podcaster;
	}

	public String getColaboradores() {
		return colaboradores;
	}

	public void setColaboradores(String colaboradores) {
		this.colaboradores = colaboradores;
	}

	public String getArchivoAudio() {
		return archivoAudio;
	}

	public void setArchivoAudio(String archivoAudio) {
		this.archivoAudio = archivoAudio;
	}
}
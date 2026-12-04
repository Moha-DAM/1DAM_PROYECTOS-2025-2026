package Modelo.POO;

import Modelo.POO.enums.TipoAudio;

public class Podcast extends Audio {

	private Podcaster podcaster;
	private String colaboradores;


	public Podcast() {
        super();
        this.tipo = TipoAudio.PODCAST;
    }

    public Podcast(int idAudio, String titulo, int duracion, String imagen, String archivoAudio, Podcaster podcaster, String colaboradores) {
        
        super(idAudio, titulo, duracion, imagen, archivoAudio, TipoAudio.PODCAST);
        this.podcaster = podcaster;
        this.colaboradores = colaboradores; 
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
}
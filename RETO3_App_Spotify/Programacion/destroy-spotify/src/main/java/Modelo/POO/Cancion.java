package Modelo.POO;

import java.util.ArrayList;

import Modelo.POO.enums.TipoAudio;

public class Cancion extends Audio {

	private Album album;
	private ArrayList< Artista > artistasInvitados;

	public Cancion() {
        super();
        this.tipo = TipoAudio.CANCION;
        this.artistasInvitados = new ArrayList<>(); 
    }

    public Cancion(int idAudio, String titulo, int duracion, String imagen, String archivoAudio,   Album album, ArrayList<Artista> artistasInvitados) {
      
        super(idAudio, titulo, duracion, imagen, archivoAudio, TipoAudio.CANCION);
        this.album = album;
        this.artistasInvitados = artistasInvitados ;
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
        this.artistasInvitados = artistasInvitados ;
    }
}
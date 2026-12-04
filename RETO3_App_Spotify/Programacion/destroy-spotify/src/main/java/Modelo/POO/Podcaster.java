package Modelo.POO;

import Modelo.POO.enums.TipoArtista;

public class Podcaster extends Artista{

	public Podcaster() {
		super();
		this.tipo=TipoArtista.PODCASTER;
	}

	 public Podcaster(int idArtista, String nombre, String imagen, String genero,int anioInicio, String descripcion) {
		 			super(idArtista, nombre, imagen, genero, anioInicio, descripcion, TipoArtista.PODCASTER);
	}
	
	
}

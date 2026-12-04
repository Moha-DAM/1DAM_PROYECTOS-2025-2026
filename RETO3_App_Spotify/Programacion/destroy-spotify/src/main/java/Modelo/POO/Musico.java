package Modelo.POO;

import Modelo.POO.enums.TipoArtista;
import Modelo.POO.enums.TipoMusico;


public class Musico extends Artista{
	
private TipoMusico tipomusic;	


	public Musico() {
		super();
		this.tipo=TipoArtista.MUSICO;
	}

		public Musico(int idArtista, String nombre, String imagen, String genero,int anioInicio, String descripcion,TipoMusico tipomusic ) {
		super(idArtista, nombre, imagen, genero, anioInicio, descripcion,TipoArtista.MUSICO );
		this.tipomusic=tipomusic;
	}

	public TipoMusico getTipomusic() {
		return tipomusic;
	}

	public void setTipomusic(TipoMusico tipomusic) {
		this.tipomusic = tipomusic;
	}

}

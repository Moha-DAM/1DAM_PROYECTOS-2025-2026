package Modelo.POO;

public class Anuncio {
	private int idAnuncio;
	private String titulo;
	private String descripcion;
	private String imagen;
	private String archivoAudio;

	public Anuncio() {
	}

	public Anuncio(int idAnuncio, String titulo, String descripcion, String imagen, String archivoAudio) {
		this.idAnuncio = idAnuncio;
		this.titulo = titulo;
		this.descripcion = descripcion;
		this.imagen = imagen;
		this.archivoAudio = archivoAudio;
	}

	public int getIdAnuncio() {
		return idAnuncio;
	}

	public void setIdAnuncio(int idAnuncio) {
		this.idAnuncio = idAnuncio;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getImagen() {
		return imagen;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	public String getArchivoAudio() {
		return archivoAudio;
	}

	public void setArchivoAudio(String archivoAudio) {
		this.archivoAudio = archivoAudio;
	}
}

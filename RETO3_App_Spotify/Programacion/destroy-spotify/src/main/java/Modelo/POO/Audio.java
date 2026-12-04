package Modelo.POO;

import Modelo.POO.enums.TipoAudio;

public abstract class Audio {
    protected int idAudio;
    protected String titulo;
    protected int duracion; 
    protected String imagen;
    protected String archivoAudio; 
    protected TipoAudio tipo;

    public Audio() {
        super();
    }

    public Audio(int idAudio, String titulo, int duracion, String imagen, String archivoAudio, TipoAudio tipo) {
        this.idAudio = idAudio;
        this.titulo = titulo;
        this.duracion = duracion;
        this.imagen = imagen;
        this.archivoAudio = archivoAudio;
        this.tipo = tipo;
    }

    public int getIdAudio() {
        return idAudio;
    }

    public void setIdAudio(int idAudio) {
        this.idAudio = idAudio;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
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

    public TipoAudio getTipo() {
        return tipo;
    }

}
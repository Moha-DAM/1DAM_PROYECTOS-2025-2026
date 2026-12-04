package Modelo.POO.interfaces;

/**
 * Define el comportamiento de un elemento reproducible.
 * Implementado por las subclases de Audio (Cancion, Podcast).
 */
public interface Reproducible {

	
	/**
	 * Inicia o continua la reproduccion del audio.
	 */
	void reproducir();

	
	/**
	 * Pausa la reproducción.
	 */
	void pausar();

	
	/**
	 * Detiene la reproduccion y reinicia el contador.
	 */
	void detener();

	
	
	/**
	 * @return duracion total del audio en segundos
	 */
	int getDuracion();

}

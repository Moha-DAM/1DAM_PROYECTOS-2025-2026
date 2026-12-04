package Modelo.POO.interfaces;

import java.io.IOException;


/**
 * Define la capacidad de importar y exportar a fichero.
 * Usado para Playlist según el enunciado
 */

public interface Exportable {

	/**
	 * Exporta los datos a un fichero.
	 * @param ruta ruta del fichero destino
	 * @throws IOException si falla la escritura
	 */
	void exportar(String ruta) throws IOException;

	/**
	 * Importa los datos desde un fichero.
	 * @param ruta ruta del fichero origen
	 * @throws IOException si falla la lectura
	 */
	void importar(String ruta) throws IOException;

}

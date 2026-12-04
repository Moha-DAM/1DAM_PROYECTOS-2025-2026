package Modelo.POO;

import java.time.LocalDate;

import Modelo.POO.enums.TipoUsuario;

public abstract class Cliente extends Usuario {

	public Cliente() {
		super();
	}

	public Cliente(int idUsuario, String nombre, String apellido, String idioma, String username, String password,
						LocalDate fechaNacimiento, LocalDate fechaRegistro, TipoUsuario tipo) {
		super(idUsuario, nombre, apellido, idioma, username, password, fechaNacimiento, idUsuario, fechaRegistro, tipo);
	}

	/**
	 * Indica si el cliente puede saltar a la siguiente canciOn.
	 *
	 * @param segundosDesdeUltimoSalto segundos transcurridos desde el ultimo salto
	 * @return true si puede saltar
	 */
	public abstract  boolean saltarCancion(long segundosDesdeUltimoSalto);

	/**
	 * @return true si las canciones se reproducen en orden aleatorio
	 */
	public  abstract boolean reproduceAleatorio();

	/**
	 * @return true si se debe mostrar un anuncio tras cada canción
	 */
	 public abstract boolean muestraAnuncio();

	/**
	 * Indica si el cliente puede crear una nueva playlist.
	 * @param totalPlaylists numero de playlists actuales
	 * @return true si puede crear una nueva
	 */
	public  abstract boolean crearPlaylist( int totalPlaylists);

	/**
	 * Indica si el cliente puede anadir otra cancion a la playlist.
	 *
	 * @param cancionesEnPlaylist numero actual de canciones en la playlist
	 * @return true si puede anadir otra cancion
	 */
	 public  abstract boolean puedeAnadirCancionAPlaylist( int cancionesEnPlaylist);

}

package Modelo.POO;

import java.time.LocalDate;

import Modelo.POO.enums.TipoUsuario;

public class ClienteFree extends Cliente {

	
	public static final long SEGUNDOS_ENTRE_SALTOS = 600; // 10 minutos
	public static final int MAX_PLAYLISTS = 3;
	public static final int MAX_CANCIONES_POR_PLAYLIST = 3;

	public ClienteFree() {
		super();
		this.tipo = TipoUsuario.FREE;
	}

	public ClienteFree(int idUsuario, String nombre, String apellido, String idioma, String username, String password,
						LocalDate fechaNacimiento, LocalDate fechaRegistro) {
		super(idUsuario, nombre, apellido, idioma, username, password,
				fechaNacimiento, fechaRegistro, TipoUsuario.FREE);
	}

	@Override
	public boolean crearPlaylist( int totalPlaylists) {
		return totalPlaylists < MAX_PLAYLISTS;
	}

	@Override
	public  boolean puedeAnadirCancionAPlaylist(int cancionesEnPlaylist) {
		return cancionesEnPlaylist < MAX_CANCIONES_POR_PLAYLIST;
	}

	@Override
	public boolean saltarCancion(long segundosDesdeUltimoSalto) {
		return segundosDesdeUltimoSalto >= SEGUNDOS_ENTRE_SALTOS;
	}

	@Override
	public boolean reproduceAleatorio() {
		return true;
	}

	@Override
	public boolean muestraAnuncio() {
		return true;
	}

}

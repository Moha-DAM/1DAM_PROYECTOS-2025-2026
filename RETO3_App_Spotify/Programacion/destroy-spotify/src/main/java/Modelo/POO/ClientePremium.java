package Modelo.POO;

import java.time.LocalDate;

import Modelo.POO.enums.TipoUsuario;

public class ClientePremium extends Cliente {

	private LocalDate fechaRenovacionPremium;

	public ClientePremium() {
		super();
		this.tipo = TipoUsuario.PREMIUM;
	}

	public ClientePremium(int idUsuario, String nombre, String apellido, String idioma, String username,
			String password, LocalDate fechaNacimiento, LocalDate fechaRegistro,LocalDate fechaRenovacionPremium) {
		super(idUsuario, nombre, apellido, idioma, username, password, fechaNacimiento, fechaRegistro,TipoUsuario.PREMIUM);
		this.fechaRenovacionPremium = fechaRenovacionPremium;
	}

	@Override
	public boolean saltarCancion(long segundosDesdeUltimoSalto) {
	 return true;
	}

	@Override
	public boolean reproduceAleatorio() {
		return false;
	}

	@Override
	public boolean muestraAnuncio() {
		return false;
	}

	@Override
	public boolean crearPlaylist(int totalPlaylists) {
		return true;
	}

	@Override
	public boolean puedeAnadirCancionAPlaylist(int cancionesEnPlaylist) {
		return true;
	}

	public LocalDate getFechaRenovacionPremium() {
		return fechaRenovacionPremium;
	}

	public void setFechaRenovacionPremium(LocalDate fechaRenovacionPremium) {
		this.fechaRenovacionPremium = fechaRenovacionPremium;
	}

}

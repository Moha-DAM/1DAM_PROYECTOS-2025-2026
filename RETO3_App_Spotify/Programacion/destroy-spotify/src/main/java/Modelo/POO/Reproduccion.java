package Modelo.POO;

import java.time.LocalDateTime;

public class Reproduccion {
	private int idReproduccion;
	private Cliente cliente;
	private Audio audio;
	private LocalDateTime fecha;

	public Reproduccion() {
		super();
	}

	public Reproduccion(int idReproduccion, Cliente cliente, Audio audio, LocalDateTime fecha) {
		this.idReproduccion = idReproduccion;
		this.cliente = cliente;
		this.audio = audio;
		this.fecha = fecha;
	}

	public int getIdReproduccion() {
		return idReproduccion;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public Audio getAudio() {
		return audio;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

}

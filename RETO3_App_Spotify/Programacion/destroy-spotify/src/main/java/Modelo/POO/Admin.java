package Modelo.POO;

import java.time.LocalDate;

import Modelo.POO.enums.TipoUsuario;

public class Admin extends Usuario{

	public Admin() {
		super();
		this.tipo=TipoUsuario.ADMIN;
	}

	public Admin(int idUsuario, String nombre, String apellido, String idioma, String username, String password,
			LocalDate fechaNacimiento, int edad, LocalDate fechaRegistro ) {
		super(idUsuario, nombre, apellido, idioma, username, password, fechaNacimiento, edad, fechaRegistro, TipoUsuario.ADMIN);
	}
	
}

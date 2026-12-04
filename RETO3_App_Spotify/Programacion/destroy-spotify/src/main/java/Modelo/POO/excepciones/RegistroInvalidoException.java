package Modelo.POO.excepciones;


/**
 * Excepcion que se lanza durante el registro cuando
 * El nombre de usuario ya existe
 * Algun campo obligatorio esta vacio
 * Las contrasenas no coinciden
 */

 public class RegistroInvalidoException extends Exception {

	private static final long serialVersionUID = 1L;

	public RegistroInvalidoException() {
		super("Datos de registro invalidos");
	}

	public RegistroInvalidoException(String mensaje) {
		super(mensaje);
	}

}

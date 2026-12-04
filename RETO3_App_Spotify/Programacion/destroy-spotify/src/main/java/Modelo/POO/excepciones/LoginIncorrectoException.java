package Modelo.POO.excepciones;


/**
 * Excepcion que se lanza cuando el login falla
 * (usuario no existe o contrasena incorrecta)
 */

public class LoginIncorrectoException extends Exception {

	private static final long serialVersionUID = 1L;

	public LoginIncorrectoException() {
		super("Usuario o contrasena incorrectos");
	}

	public LoginIncorrectoException(String mensaje) {
		super(mensaje);
	}

}

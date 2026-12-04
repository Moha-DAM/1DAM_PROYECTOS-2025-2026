package Modelo.POO.excepciones;


/**
 * Excepcion que se lanza cuando un cliente FREE intenta
 * superar los limites permitidos
 */
public class LimiteFreeException extends Exception {

	private static final long serialVersionUID = 1L;

	public LimiteFreeException() {
		super("Has alcanzado el limite del plan FREE. Hazte Premium para mas opciones");
	}

	public LimiteFreeException( String mensaje) {
		super(mensaje);
	}

}

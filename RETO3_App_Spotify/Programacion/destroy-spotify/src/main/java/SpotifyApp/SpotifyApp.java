package SpotifyApp;
import java.awt.EventQueue;

import Controlador.Controlador;
import Vista.VentanaLogin;

// ================== PARA INICIAR SECION =======================
// administracion :   usuario = admin  / contrasena = admin123
// Cliente        :   usuario = koldo  / contrasena = 123
// ==============================================================

/**
 * Clase principal de la aplicacion Destroy-Spotify.
 * Arranca el Controlador y muestra la ventana de Login.
 */
public class SpotifyApp {

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				try {
					Controlador controlador = new Controlador();
					VentanaLogin login = new VentanaLogin(controlador);
					login.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
}
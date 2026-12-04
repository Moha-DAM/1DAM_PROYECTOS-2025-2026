package Modelo.UTILS;

import java.util.Locale;
import java.util.ResourceBundle;

public class IdiomaManager {

	private static Locale locale = new Locale("es");
	private static ResourceBundle bundle = ResourceBundle.getBundle("idiomas.messages", locale);

	public static void cambiarIdioma(String idioma) {
		
		if("English".equals(idioma)){
			locale = new Locale("en");
		}else if("Euskara".equals(idioma)){
			locale = new Locale("eu");
		}else{
			locale = new Locale("es");
		}

	 bundle = ResourceBundle.getBundle("idiomas.messages", locale);
	}

	public static String getTexto(String clave) {
		
		return bundle.getString(clave);
	}
}
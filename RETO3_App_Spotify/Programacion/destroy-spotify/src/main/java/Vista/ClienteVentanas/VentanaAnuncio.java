package Vista.ClienteVentanas;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;

import Modelo.POO.Anuncio;
import javazoom.jl.player.Player;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.InputStream;

public class VentanaAnuncio extends JFrame {

	private static final long serialVersionUID = 1L;

	private Player player;
	private Thread hiloAudio;

	/**
	 * Constructor con Anuncio. Inicializa la ventana, muestra la imagen y reproduce el audio.
	 * La ventana se cierra automaticamente en 5 segundos.
	 *
	 * @param anuncio anuncio a mostrar
	 */
	public VentanaAnuncio(Anuncio anuncio) {
		setTitle("Publicidad");
		setSize(500, 400);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel panel = new JPanel();
		panel.setBorder(new EmptyBorder(20, 20, 20, 20));
		panel.setLayout(new BorderLayout());

		JLabel lblTitulo = new JLabel(anuncio.getTitulo());
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
		panel.add(lblTitulo, BorderLayout.NORTH);

		JLabel lblImagen = new JLabel("Imagen no disponible");
		lblImagen.setHorizontalAlignment(SwingConstants.CENTER);

		String rutaImagen = "/images/anuncios/" + anuncio.getImagen();

		if (getClass().getResource(rutaImagen) != null) {
			ImageIcon icon = new ImageIcon(getClass().getResource(rutaImagen));
			Image img = icon.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
			lblImagen.setIcon(new ImageIcon(img));
			lblImagen.setText("");
		}

		panel.add(lblImagen, BorderLayout.CENTER);

		JLabel lblDescripcion = new JLabel(anuncio.getDescripcion());
		lblDescripcion.setHorizontalAlignment(SwingConstants.CENTER);
		lblDescripcion.setFont(new Font("Arial", Font.PLAIN, 16));
		panel.add(lblDescripcion, BorderLayout.SOUTH);

		getContentPane().add(panel);

		reproducirAudio(anuncio);
		
		Timer timerCerrar = new Timer(5000, e -> {
			pararAudio();
			dispose();
		});

		timerCerrar.setRepeats(false);
		timerCerrar.start();
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				pararAudio();
			}

			@Override
			public void windowClosed(WindowEvent e) {
				pararAudio();
			}
		});
	}

	/**
	 * Reproduce el audio del anuncio.
	 *
	 * @param anuncio anuncio que contiene el archivo de audio
	 */
	private void reproducirAudio(Anuncio anuncio) {
		try {
			if(anuncio != null && anuncio.getArchivoAudio() != null) {
				String rutaAudio = "/audios/anuncios/" + anuncio.getArchivoAudio();
				InputStream inputStream = getClass().getResourceAsStream(rutaAudio);
				
				if(inputStream != null) {
					player = new Player(inputStream);
					hiloAudio = new Thread(new Runnable() {
						@Override
						public void run() {
							try {
								player.play();
							} catch(Exception e) {
								System.out.println("Error reproduciendo anuncio: " + e.getMessage());
							}
						}
					});
					hiloAudio.start();
				} else {
					System.out.println("Audio de anuncio no encontrado: " + rutaAudio);
				}
			}
		} catch(Exception e) {
			System.out.println("Error audio anuncio: " + e.getMessage());
		}
	}

	/**
	 * Detiene el audio del anuncio.
	 */
	private void pararAudio() {
		
		try {
			if(player != null) {
				player.close();
			}
		} catch(Exception e) {
			System.out.println("Error parando anuncio: " + e.getMessage());
		}
	}
}
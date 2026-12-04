package Vista.ClienteVentanas;

import java.awt.*;
import java.awt.event.*;
import java.io.InputStream;
import java.util.*;
import javax.swing.*;
import javax.swing.Timer;
import javax.swing.border.*;
import Controlador.Controlador;
import Modelo.POO.*;
import Modelo.POO.enums.*;
import javazoom.jl.player.Player;

public class VentanaReproduccionPodcast extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Controlador controlador;
	private Podcast podcastSeleccionado;
	private Podcaster podcaster;
	private ArrayList<Podcast> podcasts;
	private int posicionActual;
	private int segundosActuales = 0;
	private int duracionTotal = 0;
	private int contadorSalto = 0;
	private static final int TIEMPO_ENTRE_SALTOS_FREE = 600;
	private Timer timer;
	private JLabel lblContador;
	private JProgressBar progressBar;
	private boolean isPlaying = false;
	private JLabel lblPlay;
	private JComboBox<String> comboVelocidad;
	private Player player;
	private Thread hiloAudio;
	private boolean reproduccionRegistrada = false;
	private Playlist playlistOrigen = null;

	/**
	 * Crea la ventana de reproduccion de podcasts.
	 *
	 * @param controlador    controlador de la aplicacion
	 * @param podcasts       lista de podcasts disponibles
	 * @param posicionActual posicion del podcast seleccionado en la lista
	 * @param podcaster      podcaster del podcast
	 */
	public VentanaReproduccionPodcast(Controlador controlador, ArrayList<Podcast> podcasts, int posicionActual, Podcaster podcaster) {
		this.controlador = controlador;
		this.podcasts = podcasts;
		this.posicionActual = posicionActual;
		this.podcaster = podcaster;
		this.podcastSeleccionado = podcasts.get(posicionActual);

		if(podcastSeleccionado != null && podcastSeleccionado.getDuracion() > 0) {
			this.duracionTotal = podcastSeleccionado.getDuracion();
		}

		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Ventana Reproduccion Podcast");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 800, 750);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

//CABECERA ---------------------------------------------------------------------
		JPanel panelHeader = new JPanel();
		panelHeader.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel labelTitulo = new JLabel("REPRODUCCION PODCAST");
		labelTitulo.setForeground(new Color(240, 248, 255));
		labelTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		labelTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		labelTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(labelTitulo);

		JLabel labelIconMusic = new JLabel("");
		labelIconMusic.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/music.png")));
		labelIconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		labelIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(labelIconMusic, BorderLayout.WEST);

		String nombreUsuario = "Usuario";
		if (controlador.getUsuarioActivo() != null) {
			nombreUsuario = controlador.getUsuarioActivo().getNombre();
		}

		JLabel labelIconUser = new JLabel(nombreUsuario);
		labelIconUser.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		labelIconUser.setHorizontalAlignment(SwingConstants.CENTER);
		labelIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(labelIconUser, BorderLayout.EAST);

//FOOTER --------------------------------------------------------------------------
		JPanel panelFooter = new JPanel();
		panelFooter.setBackground(new Color(153, 204, 153));
		panelFooter.setPreferredSize(new Dimension(0, 70));
		panelFooter.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
		panelFooter.setLayout(new BorderLayout(0, 0));
		contentPane.add(panelFooter, BorderLayout.SOUTH);

		JPanel panelLeft = new JPanel();
		panelLeft.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelLeft.setOpaque(false);
		panelLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
		panelFooter.add(panelLeft, BorderLayout.WEST);

		//Atras
		JButton btnAtras = new JButton("Atras");
		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				volverAtras();
			}
		});
		btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
		btnAtras.setForeground(new Color(51, 153, 0));
		btnAtras.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/iconAtras (1).png")));
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelLeft.add(btnAtras);

		JPanel panelRight = new JPanel();
		panelRight.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelRight.setOpaque(false);
		panelFooter.add(panelRight, BorderLayout.EAST);
		panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));

		//Perfil
		JButton btnPerfil = new JButton("Perfil");
		btnPerfil.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarPerfil();
			}
		});
		btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
		btnPerfil.setForeground(new Color(51, 153, 0));
		btnPerfil.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelRight.add(btnPerfil);

//CENTRO ------------------------------------------------------------------------------------
		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(0, 0, 0, 0));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

		JPanel panelHeaderCenter = new JPanel();
		panelHeaderCenter.setLayout(new GridLayout(1, 3, 5, 5));
		panelHeaderCenter.setBorder(new EmptyBorder(10, 20, 10, 20));
		panelCentro.add(panelHeaderCenter, BorderLayout.NORTH);

		JLabel lblFichero = new JLabel("Exportar a Fichero");
		lblFichero.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				exportarPodcastAFichero();
			}
		});
		lblFichero.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblFichero.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/exportar.png")));
		lblFichero.setHorizontalAlignment(SwingConstants.LEFT);
		lblFichero.setFont(new Font("Arial", Font.BOLD, 15));
		lblFichero.setForeground(new Color(0, 100, 0));
		panelHeaderCenter.add(lblFichero);

		JLabel lblFavorito = new JLabel("Favorito");
		lblFavorito.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				anadirPodcastAFavoritos();
			}
		});
		lblFavorito.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblFavorito.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/favorito.png")));
		lblFavorito.setHorizontalAlignment(SwingConstants.CENTER);
		lblFavorito.setFont(new Font("Arial", Font.BOLD, 15));
		lblFavorito.setForeground(new Color(0, 100, 0));
		panelHeaderCenter.add(lblFavorito);

		JLabel lblAnadir = new JLabel("Anadir a playlist");
		lblAnadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				anadirPodcastAPlaylist();
			}
		});
		lblAnadir.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblAnadir.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/añadir.png")));
		lblAnadir.setVerticalAlignment(SwingConstants.TOP);
		lblAnadir.setFont(new Font("Arial", Font.BOLD, 15));
		lblAnadir.setForeground(new Color(0, 100, 0));
		lblAnadir.setHorizontalAlignment(SwingConstants.RIGHT);
		panelHeaderCenter.add(lblAnadir);

		JPanel panelCardsCenter = new JPanel();
		panelCardsCenter.setBorder(new EmptyBorder(20, 20, 20, 20));
		panelCentro.add(panelCardsCenter, BorderLayout.CENTER);
		panelCardsCenter.setLayout(new BoxLayout(panelCardsCenter, BoxLayout.Y_AXIS));

		// Imagen del podcaster
		JPanel panelImage = new JPanel();
		panelImage.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelImage.setBackground(new Color(240, 240, 240));
		panelImage.setPreferredSize(new Dimension(220, 220));
		panelImage.setMaximumSize(new Dimension(220, 220));
		panelImage.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelCardsCenter.add(panelImage);

		JLabel lblImage = new JLabel("");
		if (podcaster != null) {
			String rutaImagen = "/images/podcasters/" + podcaster.getImagen();
			if (VentanaReproduccionPodcast.class.getResource(rutaImagen) != null) {
				ImageIcon icon = new ImageIcon(VentanaReproduccionPodcast.class.getResource(rutaImagen));
				Image img = icon.getImage();
				Image imgEscalada = img.getScaledInstance(220, 220, Image.SCALE_SMOOTH);
				lblImage.setIcon(new ImageIcon(imgEscalada));
			} else {
				lblImage.setText("Imagen no disponible");
			}
		}
		lblImage.setPreferredSize(new Dimension(220, 220));
		lblImage.setMaximumSize(new Dimension(220, 220));
		panelImage.add(lblImage);

		panelCardsCenter.add(Box.createVerticalStrut(20));

		// Botones de control (Anterior, Play, Siguiente)
		JPanel panelPlay = new JPanel();
		panelPlay.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelPlay.setBackground(new Color(240, 240, 240));
		panelPlay.setPreferredSize(new Dimension(800, 70));
		panelPlay.setMaximumSize(new Dimension(2147483647, 70));
		panelPlay.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelCardsCenter.add(panelPlay);
		panelPlay.setLayout(new BoxLayout(panelPlay, BoxLayout.X_AXIS));

		// Anterior
		JPanel panelAnterior = new JPanel();
		panelAnterior.setBorder(new LineBorder(new Color(0, 128, 0)));
		panelAnterior.setBackground(new Color(240, 240, 240));
		panelAnterior.setAlignmentX(Component.LEFT_ALIGNMENT);
		panelAnterior.setPreferredSize(new Dimension(200, 40));
		panelAnterior.setMaximumSize(new Dimension(200, 40));
		panelAnterior.setLayout(new BorderLayout(0, 0));
		panelPlay.add(panelAnterior);

		JLabel lblAnterior = new JLabel("            Anterior");
		lblAnterior.setHorizontalAlignment(SwingConstants.CENTER);
		lblAnterior.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblAnterior.setOpaque(true);
		lblAnterior.setBackground(new Color(240, 240, 240));
		lblAnterior.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/anterior.png")));
		lblAnterior.setFont(new Font("Arial", Font.BOLD, 15));
		lblAnterior.setForeground(new Color(0, 100, 0));
		lblAnterior.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				lblAnterior.setBackground(new Color(153, 204, 153));
			}
			@Override
			public void mouseExited(MouseEvent e) {
				lblAnterior.setBackground(new Color(240, 240, 240));
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				irPodcastAnterior();
			}
		});
		panelAnterior.add(lblAnterior, BorderLayout.CENTER);

		panelPlay.add(Box.createHorizontalGlue());

		// Play/Pause
		JPanel panelPlayCenter = new JPanel();
		panelPlayCenter.setBorder(new LineBorder(new Color(0, 128, 0)));
		panelPlayCenter.setBackground(new Color(240, 240, 240));
		panelPlayCenter.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelPlayCenter.setPreferredSize(new Dimension(200, 40));
		panelPlayCenter.setMaximumSize(new Dimension(200, 40));
		panelPlay.add(panelPlayCenter);
		panelPlayCenter.setLayout(new GridLayout(0, 1, 0, 0));

		lblPlay = new JLabel("Play");
		lblPlay.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblPlay.setOpaque(true);
		lblPlay.setBackground(new Color(240, 240, 240));
		lblPlay.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/play.png")));
		lblPlay.setHorizontalAlignment(SwingConstants.CENTER);
		lblPlay.setFont(new Font("Arial", Font.BOLD, 15));
		lblPlay.setForeground(new Color(0, 100, 0));
		lblPlay.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				controlarPlayPause();
			}
			@Override
			public void mouseEntered(MouseEvent e) {
				lblPlay.setBackground(new Color(153, 204, 153));
			}
			@Override
			public void mouseExited(MouseEvent e) {
				lblPlay.setBackground(new Color(240, 240, 240));
			}
		});
		panelPlayCenter.add(lblPlay);

		panelPlay.add(Box.createHorizontalGlue());

		// Siguiente
		JPanel panelSiguiente = new JPanel();
		panelSiguiente.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				panelSiguiente.setBackground(new Color(153, 204, 153));
			}
			@Override
			public void mouseExited(MouseEvent e) {
				panelSiguiente.setBackground(new Color(240, 240, 240));
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				irPodcastSiguiente();
			}
		});
		panelSiguiente.setCursor(new Cursor(Cursor.HAND_CURSOR));
		panelSiguiente.setOpaque(true);
		panelSiguiente.setBorder(new LineBorder(new Color(0, 100, 0)));
		panelSiguiente.setBackground(new Color(240, 240, 240));
		panelSiguiente.setAlignmentX(Component.RIGHT_ALIGNMENT);
		panelSiguiente.setPreferredSize(new Dimension(200, 40));
		panelSiguiente.setMaximumSize(new Dimension(200, 40));
		panelPlay.add(panelSiguiente);
		panelSiguiente.setLayout(new GridLayout(0, 2, 0, 0));

		JLabel lblSiguiente = new JLabel("Siguiente");
		lblSiguiente.setHorizontalAlignment(SwingConstants.RIGHT);
		lblSiguiente.setFont(new Font("Arial", Font.BOLD, 15));
		lblSiguiente.setForeground(new Color(0, 100, 0));
		panelSiguiente.add(lblSiguiente);

		JLabel lblSimbolo = new JLabel("");
		lblSimbolo.setHorizontalAlignment(SwingConstants.RIGHT);
		lblSimbolo.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/siguiente.png")));
		panelSiguiente.add(lblSimbolo);

		panelCardsCenter.add(Box.createVerticalStrut(20));

		// Informacion del podcast
		JPanel panelInformacion = new JPanel();
		panelInformacion.setBorder(new LineBorder(new Color(0, 128, 0)));
		panelInformacion.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelInformacion.setLayout(new GridLayout(0, 1, 0, 0));
		panelCardsCenter.add(panelInformacion);
		cargarInformacionPodcast(panelInformacion);

		panelCardsCenter.add(Box.createVerticalStrut(10));

		// Contador
		lblContador = new JLabel("0:00 / " + formatearTiempo(duracionTotal));
		lblContador.setHorizontalAlignment(SwingConstants.CENTER);
		lblContador.setFont(new Font("Arial", Font.BOLD, 14));
		lblContador.setForeground(new Color(0, 100, 0));
		lblContador.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelCardsCenter.add(lblContador);

		panelCardsCenter.add(Box.createVerticalStrut(8));

		// Barra de progreso y combo de velocidad
		progressBar = new JProgressBar(0, duracionTotal);
		progressBar.setValue(0);
		progressBar.setStringPainted(false);
		progressBar.setPreferredSize(new Dimension(500, 12));
		progressBar.setMaximumSize(new Dimension(500, 12));
		progressBar.setAlignmentX(Component.CENTER_ALIGNMENT);

		comboVelocidad = new JComboBox<>(new String[] { "0.5x", "1x", "1.5x" });
		comboVelocidad.setSelectedItem("1x");
		comboVelocidad.setFont(new Font("Arial", Font.BOLD, 12));
		comboVelocidad.setForeground(new Color(0, 100, 0));
		comboVelocidad.setMaximumSize(new Dimension(80, 30));
		comboVelocidad.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String seleccion = (String) comboVelocidad.getSelectedItem();
				if(seleccion.equals("0.5x")) {
					timer.setDelay(2000);
				} else if(seleccion.equals("1x")) {
					timer.setDelay(1000);
				} else if(seleccion.equals("1.5x")) {
					timer.setDelay(667);
				}
			}
		});

		JPanel panelBarra = new JPanel();
		panelBarra.setLayout(new BoxLayout(panelBarra, BoxLayout.X_AXIS));
		panelBarra.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelBarra.setMaximumSize(new Dimension(620, 40));
		panelBarra.add(progressBar);
		panelBarra.add(Box.createHorizontalStrut(10));
		panelBarra.add(comboVelocidad);
		panelCardsCenter.add(panelBarra);

		timer = new Timer(1000, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				actualizarTiempoPodcast();
			}
		});
	}

	/**
	 * Carga la informacion del podcast seleccionado en el panel dado.
	 */
	private void cargarInformacionPodcast(JPanel panelInformacion) {
		JTextArea textAreaInformacion = new JTextArea();
		textAreaInformacion.setRows(5);
		textAreaInformacion.setEditable(false);

		String tituloPodcast = "";
		String nombrePodcaster = "";
		String descripcion = "";

		if (podcastSeleccionado != null) {
			tituloPodcast = podcastSeleccionado.getTitulo();
			descripcion = podcastSeleccionado.getColaboradores();
			if (descripcion == null) {
				descripcion = "";
			}
		}

		if (podcaster != null) {
			nombrePodcaster = podcaster.getNombre();
		}

		textAreaInformacion.setText("INFORMACION" + "\nPodcast: " + tituloPodcast + "\nPodcaster: " + nombrePodcaster
				+ "\nDescripcion: " + descripcion + "\nDuracion: " + formatearTiempo(duracionTotal));
		panelInformacion.add(textAreaInformacion);
	}

	/**
	 * Vuelve a la ventana anterior y detiene el audio actual.
	 * Si viene de una playlist, vuelve a VentanaPlaylist; si no, a VentanaPodcast.
	 */
	private void  volverAtras() {
		timer.stop();
		pararMP3();
		if(playlistOrigen != null) {
			
			ArrayList<Podcast> lstPodcasts;
			if(playlistOrigen.getIdPlaylist() > 0) {
				lstPodcasts = controlador.getPodcastsPlaylist(playlistOrigen.getIdPlaylist());
			} else {
				lstPodcasts = controlador.getPodcastsFavoritos();
				playlistOrigen.setCanciones(new ArrayList<>(controlador.getCancionesFavoritas()));
			}
			VentanaPlaylist ventanaPlaylist = new VentanaPlaylist(controlador, playlistOrigen, lstPodcasts);
			ventanaPlaylist.setVisible(true);
		} else {
			VentanaPodcast ventanaPodcast = new VentanaPodcast(controlador, podcaster);
			ventanaPodcast.setVisible(true);
		}
		dispose();
	}

	/**
	 * Exporta la informacion del podcast seleccionado a un fichero de texto.
	 * 
	 */
	private void exportarPodcastAFichero() {
		
		if(podcastSeleccionado != null) {
			try {
				controlador.exportarPodcastAFichero(podcastSeleccionado, podcaster, duracionTotal);
				JOptionPane.showMessageDialog(null, "Fichero exportado correctamente en carpeta 'Fichero'",
						"Exportar", JOptionPane.INFORMATION_MESSAGE);
			} catch(Exception ex) {
				JOptionPane.showMessageDialog(null, "Error exportando fichero: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		} else {
			JOptionPane.showMessageDialog(null, "No hay podcast seleccionado", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	/**
	 * Anade el podcast seleccionado a favoritos del usuario activo.
	 * 
	 */
	private  void anadirPodcastAFavoritos() {
		
	    if(controlador.getUsuarioActivo() ==null || podcastSeleccionado == null) {
	        JOptionPane.showMessageDialog(null, "No hay usuario o podcast seleccionado", "Error", JOptionPane.ERROR_MESSAGE);
	    }else {
	        int idUsuario = controlador.getUsuarioActivo().getIdUsuario();
	        int idPodcast = podcastSeleccionado.getIdAudio();
	        boolean yaEsFavorito = controlador.esFavorito(idUsuario, idPodcast);
	        
	        if(yaEsFavorito){
	            JOptionPane.showMessageDialog(null, "Este podcast ya esta en tus favoritos",  "Favoritos", JOptionPane.INFORMATION_MESSAGE);
	        } else {
	            boolean anadido = controlador.marcarFavorito(idUsuario, idPodcast);
	            
	            if(anadido) {
	                JOptionPane.showMessageDialog(null, "Podcast anadido a favoritos", "Favoritos", JOptionPane.INFORMATION_MESSAGE);
	            }else{
	                JOptionPane.showMessageDialog(null,"No se pudo anadir a favoritos.\nAsegurate de que la BD admite podcasts en favoritos.",
	                									"Error", JOptionPane.ERROR_MESSAGE);
	            }
	        }
	    }
	}
	/**
	 * Muestra las playlists del usuario activo y anade el podcast a la playlist elegida.
	 */
	private void anadirPodcastAPlaylist() {
		if ( controlador.getUsuarioActivo() ==null || podcastSeleccionado ==null) {JOptionPane.showMessageDialog(null, "No hay usuario o podcast seleccionado",
			"Error", JOptionPane.ERROR_MESSAGE);
			return;
		}

		ArrayList<Playlist> lstPlaylists = controlador.getPlaylistsUsuario();
		if (lstPlaylists ==null || lstPlaylists.isEmpty()) {
			JOptionPane.showMessageDialog(null, "No tienes playlists creadas", "Playlist", JOptionPane.WARNING_MESSAGE);
			return;
		}

		JComboBox<String> comboPlaylists = new JComboBox<String>();
		for (Playlist playlist : lstPlaylists) {
			comboPlaylists.addItem(playlist.getTitulo());
		}

		int respuesta = JOptionPane.showConfirmDialog(null, comboPlaylists, "Selecciona una playlist",
				JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

		if (respuesta == JOptionPane.OK_OPTION) {
			String nombrePlaylist = (String) comboPlaylists.getSelectedItem();
			
			if (nombrePlaylist != null && !nombrePlaylist.isEmpty()) {
				int idUsuario = controlador.getUsuarioActivo().getIdUsuario();
				int idPodcast = podcastSeleccionado.getIdAudio();

					int resultado = controlador.anadirAudioPlaylistPorNombre(idUsuario, nombrePlaylist, idPodcast);
				if (resultado == 1) {
					JOptionPane.showMessageDialog(null, "Podcast anadido a la playlist","Playlist", JOptionPane.INFORMATION_MESSAGE);
				} else if (resultado == 0) {
					JOptionPane.showMessageDialog(null, "Este podcast ya esta en esta playlist","Playlist", JOptionPane.WARNING_MESSAGE);
				} else {
					JOptionPane.showMessageDialog(null,"No se pudo anadir el podcast.\nAsegurate de que la BD admite podcasts en playlists.",
									"Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		}
	}

	/**
	 * Abre el podcast anterior si existe.
	 */
	private void irPodcastAnterior() {
		boolean puedeSaltar = true ;
		
		if (controlador.getUsuarioActivo().getTipo() == TipoUsuario.FREE) {
			if (contadorSalto < TIEMPO_ENTRE_SALTOS_FREE) {
				puedeSaltar = false;
				JOptionPane.showMessageDialog(null, "Usuario FREE: tienes que esperar 10 minutos para saltar otro podcast");
			}
		}
		
		if (puedeSaltar && posicionActual > 0) {
			contadorSalto = 0;
			pararMP3();
			VentanaReproduccionPodcast ventanaReproduccion = new VentanaReproduccionPodcast(controlador, podcasts, posicionActual - 1, podcaster);
			ventanaReproduccion.setPlaylistOrigen(playlistOrigen);
			ventanaReproduccion.setVisible(true);
			dispose();
		}
	}

	/**
	 * Abre el podcast siguiente si existe.
	 */
	private void irPodcastSiguiente() {
		boolean puedeSaltar = true;
		
		if (controlador.getUsuarioActivo().getTipo() == TipoUsuario.FREE) {
			if (contadorSalto < TIEMPO_ENTRE_SALTOS_FREE) {
				puedeSaltar = false;
				JOptionPane.showMessageDialog(null, "Usuario FREE: tienes que esperar 10 minutos para saltar otro podcast");
			}
		}
		if (puedeSaltar) {
			int siguientePosicion;
			
			if (controlador.getUsuarioActivo().getTipo() == TipoUsuario.FREE) {
				Random random = new Random();
				siguientePosicion = random.nextInt(podcasts.size());
			} else {
				siguientePosicion = posicionActual + 1;
			}
			
			if (siguientePosicion < podcasts.size() && siguientePosicion >= 0) {
				contadorSalto = 0;
				pararMP3();
				VentanaReproduccionPodcast ventanaReproduccion = new VentanaReproduccionPodcast(controlador, podcasts, siguientePosicion, podcaster);
				ventanaReproduccion.setPlaylistOrigen(playlistOrigen);
				ventanaReproduccion.setVisible(true);
				dispose();
			}
		}
	}

	/**
	 * Reproduce el archivo mp3 del podcast seleccionado.
	 */
	private void reproducirMP3() {
		
		try {
			if (podcastSeleccionado != null && podcastSeleccionado.getArchivoAudio() != null) {
				String ruta = "/audios/podcasts/" + podcastSeleccionado.getArchivoAudio();
				InputStream inputStream = VentanaReproduccionPodcast.class.getResourceAsStream(ruta);
				
				if (inputStream != null) {
					player = new Player(inputStream);
					hiloAudio = new Thread(new Runnable() {
						@Override
						public void run() {
							try {
								player.play();
								SwingUtilities.invokeLater(new Runnable() {
									@Override
									public void run() {
										if(isPlaying) {
											timer.stop();
											isPlaying = false;
											mostrarAnuncioFree();
											lblPlay.setText("Play");
											lblPlay.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/play.png")));
										}
									}
								});
							} catch (Exception e) {
								System.out.println("Error reproduciendo podcast: " + e.getMessage());
							}
						}
					});
					hiloAudio.start();
				} else {
					System.out.println("Podcast no encontrado: " + ruta);
				}
			}
		} catch (Exception e) {
			System.out.println("Error MP3 podcast: " + e.getMessage());
		}
	}

	/**
	 * Para la reproduccion del mp3 actual.
	 */
	private void pararMP3() {
		try {
			if (player != null) {
				player.close();
			}
		} catch (Exception e) {
			System.out.println("Error parando podcast: " + e.getMessage());
		}
	}

	/**
	 * Controla el Play y Pause del podcast.
	 */
	private void controlarPlayPause() {
		
		if (!isPlaying) {
			isPlaying = true;
			lblPlay.setText("Pause");
			lblPlay.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/pause.png")));
			if (!reproduccionRegistrada) {
				controlador.registrarReproduccion(podcastSeleccionado.getIdAudio());
				reproduccionRegistrada = true;
			}
			reproducirMP3();
			timer.start();
			
		} else {
			isPlaying = false;
			lblPlay.setText("Play");
			lblPlay.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/play.png")));
			pararMP3();
			timer.stop();
		}
	}

	/**
	 * Actualiza el contador y la barra de progreso del podcast.
	 */
	private void actualizarTiempoPodcast() {
		segundosActuales++;
		contadorSalto++;
		lblContador.setText(formatearTiempo((int) segundosActuales) + " / " + formatearTiempo(duracionTotal));
		progressBar.setValue((int) segundosActuales);
		
		if(duracionTotal >0 && segundosActuales >=duracionTotal) {
			timer.stop();
			pararMP3();
			isPlaying = false;
			mostrarAnuncioFree();
			lblPlay.setText("Play");
			lblPlay.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/play.png")));
		}
	}

	/**
	 * Muestra un anuncio aleatorio para usuarios FREE al terminar el podcast.
	 */
	 private void mostrarAnuncioFree() {
		if(controlador.getUsuarioActivo().getTipo() == TipoUsuario.FREE) {
			Anuncio anuncio = controlador.getAnuncioAleatorio();
			
			if (anuncio !=null) {
				VentanaAnuncio ventanaAnuncio =new VentanaAnuncio(anuncio);
				ventanaAnuncio.setVisible(true);
			}
		}
	}

	/**
	 * Convierte segundos a formato minutos:segundos.
	 */
	private String formatearTiempo(int segundos) {
		int minutos = segundos / 60;
		int seg = segundos % 60;
		String tiempoFormateado = minutos + ":" + String.format("%02d", seg);
		
	return tiempoFormateado;
	}

	/**
	 * Muestra el perfil del Usuario activo.
	 */
	private void mostrarPerfil() {
		String mensaje;
		String titulo;
		int tipo;

		Cliente cliente = controlador.getClienteActivo();
		if (cliente ==null) {
			mensaje = "Perfil de Administrador\nUsuario: " + controlador.getUsuarioActivo().getUsername();
			titulo = "Perfil";
			tipo = JOptionPane.INFORMATION_MESSAGE;
		} else {
			String tipoCliente = "FREE";
			
			if (cliente.getTipo() == TipoUsuario.PREMIUM) {
				tipoCliente = "PREMIUM";
			}
			
			mensaje = "Nombre: " + cliente.getNombre() + " " + cliente.getApellido() + "\n"
					+ "Usuario: " + cliente.getUsername() + "\n"
					+ "Idioma: " + cliente.getIdioma() + "\n"
					+ "Tipo: " + tipoCliente;
			titulo = "Perfil";
			tipo = JOptionPane.INFORMATION_MESSAGE;
		}
		JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
	}

	/**
	 * Devuelve el controlador asociado a esta ventana.
	 *
	 * @return controlador compartido
	 */
	public Controlador getControlador() {
		Controlador controladorActual = this.controlador;
		return controladorActual;
	}

	/**
	 * Establece el controlador asociado a esta ventana.
	 *
	 * @param controlador controlador compartido
	 */
	public void setControlador(Controlador controlador) {
		this.controlador = controlador;
	}

	/**
	 * Devuelve el podcast seleccionado.
	 *
	 * @return podcast seleccionado
	 */
	public Podcast getPodcastSeleccionado() {
		Podcast podcast = this.podcastSeleccionado;
		return podcast;
	}

	/**
	 * Establece el podcast seleccionado.
	 *
	 * @param podcastSeleccionado podcast a asignar
	 */
	public void setPodcastSeleccionado(Podcast podcastSeleccionado) {
		this.podcastSeleccionado = podcastSeleccionado;
	}

	/**
	 * Devuelve el podcaster asociado.
	 *
	 * @return podcaster
	 */
	public Podcaster getPodcaster() {
		Podcaster podcasterActual = this.podcaster;
		return podcasterActual;
	}

	/**
	 * Establece el podcaster asociado.
	 *
	 * @param podcaster podcaster a asignar
	 */
	public void setPodcaster(Podcaster podcaster) {
		this.podcaster = podcaster;
	}

	/**
	 * Devuelve la lista de podcasts.
	 *
	 * @return lista de podcasts
	 */
	public ArrayList<Podcast> getPodcasts() {
		ArrayList< Podcast > lstPodcasts = this.podcasts;
		
		return lstPodcasts;
	}

	/**
	 * Establece la lista de podcasts.
	 *
	 * @param podcasts lista de podcasts
	 */
	public void setPodcasts(ArrayList<Podcast> podcasts) {
		this.podcasts = podcasts;
	}

	/**
	 * Devuelve la posicion actual en la lista de podcasts.
	 *
	 * @return posicion actual
	 */
	public int getPosicionActual() {
		int posicion = this.posicionActual;
		
	return posicion;
	}

	/**
	 * Establece la posicion actual en la lista de podcasts.
	 *
	 * @param posicionActual posicion a asignar
	 */
	public void setPosicionActual(int  posicionActual) {
		this.posicionActual = posicionActual;
	}

	/**
	 * Devuelve la playlist de origen si se accede desde una playlist.
	 *
	 * @return playlist de origen
	 */
	public Playlist getPlaylistOrigen() {
		Playlist playlist = this.playlistOrigen;
		
	return playlist;
	}

	/**
	 * Establece la playlist de origen.
	 *
	 * @param playlistOrigen playlist de origen
	 */
	public void setPlaylistOrigen(Playlist playlistOrigen) {
		this.playlistOrigen = playlistOrigen;
	}
}
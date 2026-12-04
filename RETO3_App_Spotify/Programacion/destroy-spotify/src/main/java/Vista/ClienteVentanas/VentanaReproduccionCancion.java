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

public class VentanaReproduccionCancion extends JFrame {

	private Controlador controlador;
	private Cancion cancionSeleccionada;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private int segundosActuales = 0;
	private int duracionTotal = 0;
	private int contadorSalto = 0;
	private static final int TIEMPO_ENTRE_SALTOS_FREE = 600;
	private Timer timer;
	private JLabel lblContador;
	private JProgressBar progressBar;
	private boolean isPlaying = false;
	private JLabel lblPlay;
	private ArrayList<Cancion> lstCanciones;
	private int posicionActual;
	private Player player;
	private Thread hiloAudio;
	private boolean reproduccionRegistrada = false;
	private Playlist playlistOrigen = null;

	/**
	 * Crea la ventana de reproduccion de canciones.
	 *
	 * @param controlador    controlador de la aplicacion
	 * @param lstCanciones   lista de canciones disponibles
	 * @param posicionActual posicion de la cancion seleccionada en la lista
	 */
	public VentanaReproduccionCancion(Controlador controlador, ArrayList<Cancion> lstCanciones, int posicionActual) {
		this.controlador = controlador;
		this.setLstCanciones(lstCanciones);
		this.setPosicionActual(posicionActual);
		this.cancionSeleccionada = lstCanciones.get(posicionActual);

		if(cancionSeleccionada !=null && cancionSeleccionada.getDuracion() > 0) {
			this.duracionTotal = cancionSeleccionada.getDuracion();
		}

		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Ventana Reproduccion");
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

		JLabel labelTitulo = new JLabel("REPRODUCCION MUSICAL");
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
		if(controlador.getUsuarioActivo() !=null) {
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
				exportarCancionAFichero();
			}
		});
		lblFichero.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblFichero.setIcon(new ImageIcon(VentanaReproduccionCancion.class.getResource("/images/icones/exportar.png")));
		lblFichero.setHorizontalAlignment(SwingConstants.LEFT);
		lblFichero.setFont(new Font("Arial", Font.BOLD, 15));
		lblFichero.setForeground(new Color(0, 100, 0));
		panelHeaderCenter.add(lblFichero);

		JLabel lblFavorito = new JLabel("Favorito");
		lblFavorito.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				anadirCancionAFavoritos();
			}
		});
		lblFavorito.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblFavorito.setIcon(new ImageIcon(VentanaReproduccionCancion.class.getResource("/images/icones/favorito.png")));
		lblFavorito.setHorizontalAlignment(SwingConstants.CENTER);
		lblFavorito.setFont(new Font("Arial", Font.BOLD, 15));
		lblFavorito.setForeground(new Color(0, 100, 0));
		panelHeaderCenter.add(lblFavorito);

		JLabel lblAnadir = new JLabel("Anadir a playlist");
		lblAnadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				anadirCancionAPlaylist();
			}
		});
		lblAnadir.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblAnadir.setIcon(new ImageIcon(VentanaReproduccionCancion.class.getResource("/images/icones/añadir.png")));
		lblAnadir.setVerticalAlignment(SwingConstants.TOP);
		lblAnadir.setFont(new Font("Arial", Font.BOLD, 15));
		lblAnadir.setForeground(new Color(0, 100, 0));
		lblAnadir.setHorizontalAlignment(SwingConstants.RIGHT);
		panelHeaderCenter.add(lblAnadir);

		JPanel panelCardsCenter = new JPanel();
		panelCardsCenter.setBorder(new EmptyBorder(20, 20, 20, 20));
		panelCentro.add(panelCardsCenter, BorderLayout.CENTER);
		panelCardsCenter.setLayout(new BoxLayout(panelCardsCenter, BoxLayout.Y_AXIS));

		JPanel panelImage = new JPanel();
		panelImage.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelImage.setBackground(new Color(240, 240, 240));
		panelImage.setPreferredSize(new Dimension(220, 220));
		panelImage.setMaximumSize(new Dimension(220, 220));
		panelImage.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelCardsCenter.add(panelImage);

		JLabel lblImage = new JLabel("");
		
		if(cancionSeleccionada !=null && cancionSeleccionada.getAlbum() !=null){
			String rutaImagen = "/images/albumes/" + cancionSeleccionada.getAlbum().getImagenPortada();
			
			if(VentanaReproduccionCancion.class.getResource(rutaImagen) !=null) {
				ImageIcon icon = new ImageIcon(VentanaReproduccionCancion.class.getResource(rutaImagen));
				Image img = icon.getImage();
				Image imgEscalada = img.getScaledInstance(220, 220, Image.SCALE_SMOOTH);
				lblImage.setIcon(new ImageIcon(imgEscalada));
			}else{
				lblImage.setText("Imagen no disponible");
			}
		}
		
		lblImage.setPreferredSize(new Dimension(220, 220));
		lblImage.setMaximumSize(new Dimension(220, 220));
		panelImage.add(lblImage);

		panelCardsCenter.add(Box.createVerticalStrut(20));

		//Botones
		JPanel panelPlay = new JPanel();
		panelPlay.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelPlay.setBackground(new Color(240, 240, 240));
		panelPlay.setPreferredSize(new Dimension(800, 70));
		panelPlay.setMaximumSize(new Dimension(2147483647, 70));
		panelPlay.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelCardsCenter.add(panelPlay);
		panelPlay.setLayout(new BoxLayout(panelPlay, BoxLayout.X_AXIS));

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
		lblAnterior.setIcon(new ImageIcon(VentanaReproduccionCancion.class.getResource("/images/icones/anterior.png")));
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
				irCancionAnterior();
			}
		});
		panelAnterior.add(lblAnterior, BorderLayout.CENTER);

		panelPlay.add(Box.createHorizontalGlue());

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
		lblPlay.setIcon(new ImageIcon(VentanaReproduccionCancion.class.getResource("/images/icones/play.png")));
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
				irCancionSiguiente();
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
		lblSimbolo.setIcon(new ImageIcon(VentanaReproduccionCancion.class.getResource("/images/icones/siguiente.png")));
		panelSiguiente.add(lblSimbolo);

		panelCardsCenter.add(Box.createVerticalStrut(20));

		JPanel panelInformacion = new JPanel();
		panelInformacion.setBorder(new LineBorder(new Color(0, 128, 0)));
		panelInformacion.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelInformacion.setLayout(new GridLayout(0, 1, 0, 0));
		panelCardsCenter.add(panelInformacion);
		cargarInformacionCancion(panelInformacion);

		panelCardsCenter.add(Box.createVerticalStrut(10));

		lblContador = new JLabel("0:00 / " + formatearTiempo(duracionTotal));
		lblContador.setHorizontalAlignment(SwingConstants.CENTER);
		lblContador.setFont(new Font("Arial", Font.BOLD, 14));
		lblContador.setForeground(new Color(0, 100, 0));
		lblContador.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelCardsCenter.add(lblContador);

		panelCardsCenter.add(Box.createVerticalStrut(8));

		progressBar = new JProgressBar(0, duracionTotal);
		progressBar.setValue(0);
		progressBar.setStringPainted(false);
		progressBar.setPreferredSize(new Dimension(500, 12));
		progressBar.setMaximumSize(new Dimension(500, 12));
		progressBar.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelCardsCenter.add(progressBar);

		timer = new Timer(1000, new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				actualizarTiempoCancion();
			}
		});
	}

	/**
	 * Carga la informacion de la cancion seleccionada en el panel dado.
	 * Tambien controla posibles valores null para evitar errores de ejecucion.
	 *
	 * @param panelInformacion panel donde se anadira el JTextArea
	 */
	private void cargarInformacionCancion(JPanel panelInformacion) {
		JTextArea textAreaInformacion = new JTextArea();
		textAreaInformacion.setRows(5);
		textAreaInformacion.setEditable(false);

		String tituloCancion = "";
		String tituloAlbum = "";
		String artista = "";

		if(cancionSeleccionada !=null) {
			tituloCancion = cancionSeleccionada.getTitulo();
			if(cancionSeleccionada.getAlbum() !=null) {
				tituloAlbum = cancionSeleccionada.getAlbum().getTitulo();
				if(cancionSeleccionada.getAlbum().getMusico() !=null) {
					artista = cancionSeleccionada.getAlbum().getMusico().getNombre();
				}
			}
		}

		textAreaInformacion.setText("INFORMACION" + "\nCancion: " + tituloCancion + "\nAlbum: " + tituloAlbum
				+ "\nArtista: " + artista + "\nDuracion: " + formatearTiempo(duracionTotal));
		panelInformacion.add(textAreaInformacion);
	}

	/**
	 * Reproduce el archivo mp3 de la cancion seleccionada.
	 */
	private void reproducirMP3() {
		try{
			if(cancionSeleccionada !=null && cancionSeleccionada.getArchivoAudio() !=null) {
				String ruta = "/audios/canciones/" + cancionSeleccionada.getArchivoAudio();
				InputStream inputStream = VentanaReproduccionCancion.class.getResourceAsStream(ruta);
				
				if(inputStream !=null) {
					player = new Player(inputStream);
					hiloAudio = new Thread(new Runnable() {
						@Override
						public void run() {
							try {
								player.play();
							} catch(Exception e) {
								System.out.println("Error reproduciendo audio: " + e.getMessage());
							}
						}
					});
					hiloAudio.start();
				}else{
					System.out.println("Audio no encontrado: " + ruta);
				}
			}
		}catch(Exception e) {
			System.out.println("Error MP3: " + e.getMessage());
		}
	}

	/**
	 * Para la reproduccion del mp3 actual.
	 */
	private void pararMP3() {
		try{
			if(player !=null) {
				player.close();
			}
		}catch(Exception e) {
			System.out.println("Error parando audio: " + e.getMessage());
		}
	}

	/**
	 * Vuelve a la ventana anterior.
	 * Si se abrio desde una playlist, vuelve a esa playlist.
	 * Si la cancion pertenece a un album, abre la ventana del album.
	 * Si no hay album ni playlist de origen, vuelve al menu principal.
	 */
	private void  volverAtras() {
		timer.stop();
		pararMP3();
		
		if(playlistOrigen !=null) {
			ArrayList<Podcast> lstPodcasts;
			
			if(playlistOrigen.getIdPlaylist() > 0) {
				lstPodcasts = controlador.getPodcastsPlaylist(playlistOrigen.getIdPlaylist());
			}else{
				lstPodcasts = controlador.getPodcastsFavoritos();
				playlistOrigen.setCanciones(new ArrayList<>(controlador.getCancionesFavoritas()));
			}
			VentanaPlaylist ventanaPlaylist = new VentanaPlaylist(controlador, playlistOrigen, lstPodcasts);
			ventanaPlaylist.setVisible(true);
			
		}else if(cancionSeleccionada !=null && cancionSeleccionada.getAlbum() !=null) {
			VentanaAlbum ventanaAlbum = new VentanaAlbum(controlador, cancionSeleccionada.getAlbum());
			ventanaAlbum.setVisible(true);
		}else{
			VentanaMenu ventanaMenu = new VentanaMenu(controlador);
			ventanaMenu.setVisible(true);
		}
	dispose();
	}

	/**
	 * Exporta la informacion de la cancion seleccionada a un fichero de texto.
	 */
	private void exportarCancionAFichero() {
		
		if(cancionSeleccionada !=null) {
			try {
				controlador.exportarCancionAFichero(cancionSeleccionada, duracionTotal);JOptionPane.showMessageDialog(null, "Fichero exportado correctamente en carpeta 'Fichero'",
						"Exportar", JOptionPane.INFORMATION_MESSAGE);
			}catch(Exception ex) {
				JOptionPane.showMessageDialog(null, "Error exportando fichero: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		}else{
			JOptionPane.showMessageDialog(null, "No hay cancion seleccionada", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	/**
	 * Anade la cancion seleccionada a favoritos del usuario activo.
	 */
	private void anadirCancionAFavoritos() {
		
		if(controlador.getUsuarioActivo() !=null && cancionSeleccionada !=null) {
			
			int idUsuario = controlador.getUsuarioActivo().getIdUsuario();
			int idCancion = cancionSeleccionada.getIdAudio();
			boolean anadido = controlador.marcarFavorito(idUsuario, idCancion);
			
			if(anadido) {
				JOptionPane.showMessageDialog(null, "Cancion anadida a favoritos");
			}else{
				JOptionPane.showMessageDialog(null, "No se pudo anadir a favoritos");
			}
		}else{
			JOptionPane.showMessageDialog(null, "No hay usuario o cancion seleccionada");
		}
	}

	/**
	 * Muestra las playlists del usuario activo en un JComboBox y anade
	 * la cancion seleccionada a la playlist elegida.
	 */
	private void anadirCancionAPlaylist() {
		
		if(controlador.getUsuarioActivo() !=null && cancionSeleccionada !=null) {
			ArrayList<Playlist> lstPlaylists = controlador.getPlaylistsUsuario();

			if(lstPlaylists ==null || lstPlaylists.isEmpty()) {
				JOptionPane.showMessageDialog(null, "No tienes playlists creadas", "Playlist", JOptionPane.WARNING_MESSAGE);
			}else{
				JComboBox<String> comboPlaylists = new JComboBox<String>();

				for(Playlist playlist : lstPlaylists) {
					comboPlaylists.addItem(playlist.getTitulo());
				}
				int respuesta = JOptionPane.showConfirmDialog(null, comboPlaylists, "Selecciona una playlist", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

				if(respuesta ==JOptionPane.OK_OPTION) {
					String nombrePlaylist = (String) comboPlaylists.getSelectedItem();
					
					if(nombrePlaylist !=null && !nombrePlaylist.isEmpty()) {
						int idUsuario = controlador.getUsuarioActivo().getIdUsuario();
						int idCancion = cancionSeleccionada.getIdAudio();
						int resultado = controlador.anadirAudioPlaylistPorNombre(idUsuario, nombrePlaylist, idCancion);
						if(resultado == 1){
							JOptionPane.showMessageDialog(null, "Cancion anadida a la playlist", "Playlist", JOptionPane.INFORMATION_MESSAGE);
						}else if(resultado == 0){
							JOptionPane.showMessageDialog(null, "Esta cancion ya esta en esta playlist", "Playlist", JOptionPane.WARNING_MESSAGE);
						}else{
							JOptionPane.showMessageDialog(null, "No se pudo anadir la cancion", "Error", JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			}
		}else{
			JOptionPane.showMessageDialog(null, "No hay usuario o cancion seleccionada");
		}
	}

	/**
	 * Abre la cancion anterior si existe.
	 * Si el usuario es FREE, solo puede saltar cada 10 minutos.
	 */
	private void irCancionAnterior() {
		boolean puedeSaltar = true;

		if(controlador.getUsuarioActivo().getTipo() ==TipoUsuario.FREE) {
			if(contadorSalto < TIEMPO_ENTRE_SALTOS_FREE) {
				puedeSaltar = false;
				JOptionPane.showMessageDialog(null, "Usuario FREE: tienes que esperar 10 minutos para saltar otra cancion");
			}
		}
		if(puedeSaltar && posicionActual > 0) {
			contadorSalto = 0;
			pararMP3();
			VentanaReproduccionCancion ventanaReproduccionCancion = new VentanaReproduccionCancion(controlador, lstCanciones, posicionActual - 1);
			ventanaReproduccionCancion.setVisible(true);
			dispose();
		}
	}

	/**
	 * Abre la cancion siguiente si existe.
	 * Si el usuario es FREE, solo puede saltar cada 10 minutos
	 * y la siguiente cancion se elige aleatoriamente.
	 */
	private void irCancionSiguiente() {
		boolean puedeSaltar = true;

		if(controlador.getUsuarioActivo().getTipo() ==TipoUsuario.FREE) {
			if(contadorSalto < TIEMPO_ENTRE_SALTOS_FREE) {
				puedeSaltar = false;
				JOptionPane.showMessageDialog(null, "Usuario FREE: tienes que esperar 10 minutos para saltar otra cancion");
			}
		}
		if(puedeSaltar) {
			int siguientePosicion;

			if(controlador.getUsuarioActivo().getTipo() ==TipoUsuario.FREE) {
				Random random = new Random();
				siguientePosicion = random.nextInt(lstCanciones.size());
			}else{
				siguientePosicion = posicionActual + 1;
			}

			if(siguientePosicion < lstCanciones.size() && siguientePosicion >= 0) {
				contadorSalto = 0;
				pararMP3();
				VentanaReproduccionCancion ventanaReproduccionCancion = new VentanaReproduccionCancion(controlador, lstCanciones, siguientePosicion);
				ventanaReproduccionCancion.setVisible(true);
				dispose();
			}
		}
	}

	/**
	 * Controla el Play y Pause de la cancion.
	 * Tambien registra la reproduccion una sola vez.
	 */
	private void controlarPlayPause() {
		if(!isPlaying){
			isPlaying = true;
			lblPlay.setText("Pause");
			lblPlay.setIcon(new ImageIcon(VentanaReproduccionCancion.class.getResource("/images/icones/pause.png")));

			if(!reproduccionRegistrada) {
				controlador.registrarReproduccion(cancionSeleccionada.getIdAudio());
				reproduccionRegistrada = true;
			}
			reproducirMP3();
			timer.start();
		}else{
			isPlaying = false;
			lblPlay.setText("Play");
			lblPlay.setIcon(new ImageIcon(VentanaReproduccionCancion.class.getResource("/images/icones/play.png")));
			pararMP3();
			timer.stop();
		}
	}

	/**
	 * Actualiza el contador y la barra de progreso de la cancion.
	 */
	private void actualizarTiempoCancion() {
		segundosActuales++;
		contadorSalto++;
		lblContador.setText(formatearTiempo(segundosActuales) + " / " + formatearTiempo(duracionTotal));
		progressBar.setValue(segundosActuales);

		if(duracionTotal > 0 && segundosActuales >= duracionTotal) {
			timer.stop();
			pararMP3();
			isPlaying = false;
			mostrarAnuncioFree();
			lblPlay.setText("Play");
			lblPlay.setIcon(new ImageIcon(VentanaReproduccionCancion.class.getResource("/images/icones/play.png")));
		}
	}

	/**
	 * Convierte segundos a formato minutos:segundos.
	 *
	 * @param segundos cantidad total de segundos
	 * @return texto con formato m:ss
	 */
	private String formatearTiempo(int segundos) {
		int minutos = segundos / 60;
		int seg = segundos % 60;
		String tiempoFormateado = minutos + ":" + String.format("%02d", seg);
		return tiempoFormateado;
	}

	/**
	 * Muestra un anuncio aleatorio para usuarios FREE al terminar la cancion.
	 */
	private void mostrarAnuncioFree() {
		if(controlador.getUsuarioActivo().getTipo() ==TipoUsuario.FREE) {
			Anuncio anuncio = controlador.getAnuncioAleatorio();
			if(anuncio !=null){
				VentanaAnuncio ventanaAnuncio = new VentanaAnuncio(anuncio);
				ventanaAnuncio.setVisible(true);
			}
		}
	}

	/**
	 * Devuelve el controlador de la aplicacion.
	 *
	 * @return controlador
	 */
	public Controlador getControlador() {
		return controlador;
	}

	/**
	 * Establece el controlador de la aplicacion.
	 *
	 * @param controlador controlador a establecer
	 */
	public void setControlador(Controlador controlador) {
		this.controlador = controlador;
	}

	/**
	 * Devuelve la cancion seleccionada actualmente.
	 *
	 * @return cancion seleccionada
	 */
	public Cancion getCancionSeleccionada() {
		return cancionSeleccionada;
	}

	/**
	 * Establece la cancion seleccionada.
	 *
	 * @param cancionSeleccionada cancion a establecer
	 */
	public void setCancionSeleccionada(Cancion cancionSeleccionada) {
		this.cancionSeleccionada = cancionSeleccionada;
	}

	/**
	 * Devuelve la lista de canciones disponibles.
	 *
	 * @return lista de canciones
	 */
	public ArrayList<Cancion> getLstCanciones() {
		return lstCanciones;
	}

	/**
	 * Establece la lista de canciones disponibles.
	 *
	 * @param lstCanciones lista de canciones a establecer
	 */
	public void setLstCanciones(ArrayList<Cancion> lstCanciones) {
		this.lstCanciones = lstCanciones;
	}

	/**
	 * Devuelve la posicion actual en la lista de canciones.
	 *
	 * @return posicion actual
	 */
	public int getPosicionActual() {
		return posicionActual;
	}

	/**
	 * Establece la posicion actual en la lista de canciones.
	 *
	 * @param posicionActual posicion a establecer
	 */
	public void setPosicionActual(int posicionActual) {
		this.posicionActual = posicionActual;
	}

	/**
	 * Devuelve la playlist de origen si se navego desde una playlist.
	 *
	 * @return playlist de origen o null si no aplica
	 */
	public Playlist getPlaylistOrigen() {
		return playlistOrigen;
	}

	/**
	 * Establece la playlist de origen para que al pulsar Atras vuelva a ella.
	 * Llamar antes de setVisible(true).
	 *
	 * @param playlistOrigen playlist desde la que se abrio esta ventana
	 */
	public void setPlaylistOrigen(Playlist playlistOrigen) {
		this.playlistOrigen = playlistOrigen;
	}

	/**
	 * Muestra el perfil del Usuario activo.
	 */
	private void mostrarPerfil() {
		String mensaje;
		String titulo;
		int tipo;

		Cliente cliente = controlador.getClienteActivo();
		if(cliente ==null){
			mensaje = "Perfil de Administrador\nUsuario: " + controlador.getUsuarioActivo().getUsername();
			titulo = "Perfil";
			tipo = JOptionPane.INFORMATION_MESSAGE;
		}else{
			String tipoCliente = "FREE";
			if(cliente.getTipo() ==TipoUsuario.PREMIUM){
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
}

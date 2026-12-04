package Vista.ClienteVentanas;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import Controlador.Controlador;
import Modelo.POO.*;
import Modelo.POO.enums.TipoUsuario;


public class VentanaPlaylist extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Controlador controlador;
	private Playlist playlist;
	private ArrayList<Cancion> lstCanciones;
	private ArrayList<Podcast> lstPodcasts;
	private JPanel panelCanciones;
	
	
	/**
	 * Constructor principal. Admite canciones y podcasts.
	 *
	 * @param controlador   controlador compartido
	 * @param playlist      playlist seleccionada (id=0 para Favoritos)
	 * @param lstPodcastsIn lista de podcasts a mostrar
	 */
	public  VentanaPlaylist(Controlador controlador, Playlist playlist, ArrayList< Podcast > lstPodcastsIn) {
		
		this.controlador = controlador;
		this.playlist = playlist;
		this.lstCanciones = new ArrayList<Cancion>();
		
		if (lstPodcastsIn != null) {
			this.lstPodcasts = lstPodcastsIn;
		} else {
			this.lstPodcasts = new ArrayList<Podcast>();
		}
		
		if (playlist !=null) {
			if (playlist.getIdPlaylist() > 0) {
				this.lstCanciones = controlador.getCancionesPlaylist(playlist.getIdPlaylist());
				if (this.lstPodcasts.isEmpty()) {
					this.lstPodcasts = controlador.getPodcastsPlaylist(playlist.getIdPlaylist());
				}
			} else {
				
				if (playlist.getCanciones() != null) {
					this.lstCanciones = new ArrayList<Cancion>(playlist.getCanciones());
				} else {
					this.lstCanciones = new ArrayList<Cancion>();
				}
			}
		}
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		String tituloVentana = "Playlist";
		
		if (playlist !=null) {
			tituloVentana = playlist.getTitulo();
		}
		setTitle(tituloVentana);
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
		String tituloPantalla = "FAVORITOS";
		
		if (playlist != null) {
			tituloPantalla = playlist.getTitulo().toUpperCase();
		}
		
		JLabel lblTitulo = new JLabel(tituloPantalla);
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo);
		JLabel lblIconMusic = new JLabel("");
		lblIconMusic.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/music.png")));
		lblIconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);
		String nombreUsuario = "Usuario";
		
		if (controlador.getUsuarioActivo() != null) {
			nombreUsuario = controlador.getUsuarioActivo().getNombre();
		}
		
		JLabel lblIconUser = new JLabel(nombreUsuario);
		lblIconUser.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		lblIconUser.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconUser, BorderLayout.EAST);
		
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
		JButton btnAtras = new JButton("Atras");
		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VentanaGestionPlaylist ventanaGestionPlaylist = new VentanaGestionPlaylist(controlador);
				ventanaGestionPlaylist.setVisible(true);
				dispose();
			}
		});
		btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
		btnAtras.setForeground(new Color(51, 153, 0));
		btnAtras.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/iconAtras (1).png")));
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelLeft.add(btnAtras);
		JPanel panelFooterRight = new JPanel();
		panelFooterRight.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelFooterRight.setOpaque(false);
		panelFooter.add(panelFooterRight, BorderLayout.EAST);
		panelFooterRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));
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
		panelFooterRight.add(btnPerfil);
		
//CENTRO ------------------------------------------------------------------------------------
		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(20, 30, 20, 30));
		panelCentro.setBackground(new Color(240, 240, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));
		panelCanciones = new JPanel();
		panelCanciones.setLayout(new BoxLayout(panelCanciones, BoxLayout.Y_AXIS));
		panelCanciones.setBackground(Color.WHITE);

		boolean esFavoritos = (playlist == null || playlist.getIdPlaylist() <= 0);
		boolean hayContenido = (lstCanciones != null && !lstCanciones.isEmpty())|| (lstPodcasts != null && !lstPodcasts.isEmpty());
	
		if (!hayContenido) {
			JLabel lblVacio = new JLabel("No hay canciones ni podcasts en esta playlist");
			lblVacio.setFont(new Font("Arial", Font.BOLD, 14));
			lblVacio.setForeground(new Color(0, 100, 0));
			lblVacio.setBorder(new EmptyBorder(20, 20, 20, 20));
			panelCanciones.add(lblVacio);
			
		} else {
			
			if (lstCanciones != null && !lstCanciones.isEmpty()) {
				JLabel lblSecCanciones = new JLabel("  CANCIONES");
				lblSecCanciones.setFont(new Font("Arial", Font.BOLD, 13));
				lblSecCanciones.setForeground(new Color(46, 139, 87));
				lblSecCanciones.setBorder(new EmptyBorder(8, 8, 4, 8));
				panelCanciones.add(lblSecCanciones);
				ArrayList<Album> lstAlbumes = controlador.getTodosAlbumes();
				
				for (Cancion cancion : lstCanciones) {
					JPanel fila = new JPanel();
					fila.setBackground(Color.WHITE);
					fila.setBorder(BorderFactory.createCompoundBorder(new LineBorder(new Color(220, 220, 220)),new EmptyBorder(8, 12, 8, 12)));
					fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
					fila.setLayout(new BorderLayout(10, 0));
					String musico = "-";
					
					if (cancion.getAlbum() != null) {
						int idAlbum = cancion.getAlbum().getIdAlbum();
						
						for(Album album : lstAlbumes) {
							
							if (album.getIdAlbum() == idAlbum) {
								cancion.setAlbum(album);
								
								if(album.getMusico() != null) {
									musico = album.getMusico().getNombre();
								}
								break;
							}
						}
					}
					int reproducciones = controlador.getReproduccionesDe(cancion.getIdAudio());
					int duracion = cancion.getDuracion();
					String tiempo = (duracion / 60) + ":" + String.format("%02d", duracion % 60);
					String texto = cancion.getTitulo() + " - " + musico + " - " + reproducciones + " Reproducciones - "+ tiempo;
					JLabel lblCancion = new JLabel(texto);
					lblCancion.addMouseListener(new MouseAdapter() {
						@Override
						public void mouseClicked(MouseEvent evento) {
							int indice = lstCanciones.indexOf(cancion);
							
							if (indice >= 0) {
								VentanaReproduccionCancion ventanaReproduccion = new VentanaReproduccionCancion(controlador, lstCanciones, indice);
								ventanaReproduccion.setPlaylistOrigen(playlist);
								ventanaReproduccion.setVisible(true);
								dispose();
							}
						}
					});
					
					lblCancion.setFont(new Font("Arial", Font.BOLD, 14));
					lblCancion.setForeground(new Color(46, 100, 46));
					lblCancion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
					fila.add(lblCancion, BorderLayout.CENTER);
					
					JPanel panelBotones = new JPanel();
					panelBotones.setOpaque(false);
					panelBotones.setLayout(new FlowLayout(FlowLayout.RIGHT, 5, 0));
					
					// Boton Compartir
					JButton btnCompartir = new JButton("Compartir");
					btnCompartir.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
							String enlace = "spotify://cancion/" + cancion.getIdAudio();
							java.awt.datatransfer.StringSelection seleccion = new java.awt.datatransfer.StringSelection(enlace);
							Toolkit.getDefaultToolkit().getSystemClipboard().setContents(seleccion, null);
							JOptionPane.showMessageDialog(null, "Enlace copiado al portapapeles:\n" + enlace,"Compartir", JOptionPane.INFORMATION_MESSAGE);
						}
					});
					
					btnCompartir.setFont(new Font("Arial", Font.BOLD, 11));
					btnCompartir.setForeground(Color.WHITE);
					btnCompartir.setBackground(new Color(46, 139, 87));
					btnCompartir.setFocusPainted(false);
					btnCompartir.setPreferredSize(new Dimension(95, 30));
					panelBotones.add(btnCompartir);
					
					// Boton Borrar
					JButton btnBorrar = new JButton("Borrar");
					btnBorrar.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
							int confirmacion = JOptionPane.showConfirmDialog(null,	"Borrar \"" + cancion.getTitulo() + "\"?", "Confirmar", JOptionPane.YES_NO_OPTION);
						
							if (confirmacion == JOptionPane.YES_OPTION) {
								boolean resultado;
								
								if (esFavoritos) {
									resultado = controlador.quitarFavorito(cancion.getIdAudio());
								} else {
									resultado = controlador.quitarCancionPlaylist(playlist.getIdPlaylist(),	cancion.getIdAudio());
								}
								
								if (resultado) {
									lstCanciones.remove(cancion);
									
									if (playlist != null)
										playlist.setCanciones(new ArrayList<>(lstCanciones));
									VentanaPlaylist ventanaPlaylist = new VentanaPlaylist(controlador, playlist,	lstPodcasts);
									ventanaPlaylist.setVisible(true);
									dispose();
								} else {
									JOptionPane.showMessageDialog(null, "No se pudo borrar", "Error",JOptionPane.ERROR_MESSAGE);
								}
							}
						}
					});
					btnBorrar.setFont(new Font("Arial", Font.BOLD, 11));
					btnBorrar.setForeground(Color.WHITE);
					btnBorrar.setBackground(Color.RED);
					btnBorrar.setFocusPainted(false);
					btnBorrar.setPreferredSize(new Dimension(90, 30));
					panelBotones.add(btnBorrar);
					fila.add(panelBotones, BorderLayout.EAST);
					panelCanciones.add(fila);
					panelCanciones.add(Box.createVerticalStrut(2));
				}
			}
			if (lstPodcasts !=null && !lstPodcasts.isEmpty()) {
				
				panelCanciones.add(Box.createVerticalStrut(8));
				JLabel lblSecPodcasts = new JLabel("  PODCASTS");
				lblSecPodcasts.setFont(new Font("Arial", Font.BOLD, 13));
				lblSecPodcasts.setForeground(new Color(46, 139, 87));
				lblSecPodcasts.setBorder(new EmptyBorder(8, 8, 4, 8));
				panelCanciones.add(lblSecPodcasts);
				
				for(Podcast podcast :  lstPodcasts) {
					JPanel fila = new JPanel();
					fila.setBackground(new Color(250, 255, 250));
					fila.setBorder(BorderFactory.createCompoundBorder(new LineBorder(new Color(200, 230, 200)),new EmptyBorder(8, 12, 8, 12)));
					fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
					fila.setLayout(new BorderLayout(10, 0));
					int duracion = podcast.getDuracion();
					String tiempo = (duracion / 60) + ":" + String.format("%02d", duracion % 60);
					int reproducciones = controlador.getReproduccionesDe(podcast.getIdAudio());
					String texto = "[Podcast] " + podcast.getTitulo() + " - " + reproducciones + " Reproducciones - "+ tiempo;
					JLabel lblPodcast = new JLabel(texto);
					
					lblPodcast.addMouseListener(new MouseAdapter() {
						@Override
						public void mouseClicked(MouseEvent evento) {
							if (evento.getClickCount() == 2) {
								int indice = lstPodcasts.indexOf(podcast);
								
								if (indice >= 0) {
									VentanaReproduccionPodcast ventanaReproduccion = new VentanaReproduccionPodcast(controlador, lstPodcasts, indice, podcast.getPodcaster());
									ventanaReproduccion.setPlaylistOrigen(playlist);
									ventanaReproduccion.setVisible(true);
									dispose();
								}
							}
						}
					});
					lblPodcast.setFont(new Font("Arial", Font.BOLD, 14));
					lblPodcast.setForeground(new Color(0, 80, 120));
					lblPodcast.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
					fila.add(lblPodcast, BorderLayout.CENTER);
					
					JPanel panelBotones = new JPanel();
					panelBotones.setOpaque(false);
					panelBotones.setLayout(new FlowLayout(FlowLayout.RIGHT, 5, 0));
					
					// Boton Compartir podcast
					JButton btnCompartirPodcast = new JButton("Compartir");
					btnCompartirPodcast.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
							String enlace = "spotify://podcast/" + podcast.getIdAudio();
							java.awt.datatransfer.StringSelection seleccion = new java.awt.datatransfer.StringSelection(enlace);
							Toolkit.getDefaultToolkit().getSystemClipboard().setContents(seleccion, null);
							JOptionPane.showMessageDialog(null, "Enlace copiado al portapapeles:\n" + enlace,"Compartir", JOptionPane.INFORMATION_MESSAGE);
						}
					});
					btnCompartirPodcast.setFont(new Font("Arial", Font.BOLD, 11));
					btnCompartirPodcast.setForeground(Color.WHITE);
					btnCompartirPodcast.setBackground(new Color(46, 139, 87));
					btnCompartirPodcast.setFocusPainted(false);
					btnCompartirPodcast.setPreferredSize(new Dimension(95, 30));
					panelBotones.add(btnCompartirPodcast);
					
					// Boton Borrar podcast
					JButton btnBorrarPodcast = new JButton("Borrar");
					btnBorrarPodcast.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
							int confirmacion = JOptionPane.showConfirmDialog(null,"Borrar \"" + podcast.getTitulo() + "\"?", "Confirmar", JOptionPane.YES_NO_OPTION);
							if (confirmacion == JOptionPane.YES_OPTION) {
								boolean resultado;
								
								if(esFavoritos){
									resultado = controlador.quitarFavorito(podcast.getIdAudio());
								}else {
									resultado = controlador.quitarCancionPlaylist(playlist.getIdPlaylist(),
											podcast.getIdAudio());
								}
								
								if (resultado) {
									lstPodcasts.remove(podcast);
									if (playlist != null)
										playlist.setCanciones(new ArrayList<>(lstCanciones));
									VentanaPlaylist ventanaPlaylist = new VentanaPlaylist(controlador, playlist,	lstPodcasts);
									ventanaPlaylist.setVisible(true);
									dispose();
								} else {
									JOptionPane.showMessageDialog(null, "No se pudo borrar", "Error",JOptionPane.ERROR_MESSAGE);
								}
							}
						}
					});
					btnBorrarPodcast.setFont(new Font("Arial", Font.BOLD, 11));
					btnBorrarPodcast.setForeground(Color.WHITE);
					btnBorrarPodcast.setBackground(Color.RED);
					btnBorrarPodcast.setFocusPainted(false);
					btnBorrarPodcast.setPreferredSize(new Dimension(90, 30));
					panelBotones.add(btnBorrarPodcast);
					fila.add(panelBotones, BorderLayout.EAST);
					
					panelCanciones.add(fila);
					panelCanciones.add(Box.createVerticalStrut(2));
				}
			}
		}
		JScrollPane scrollPane = new JScrollPane(panelCanciones);
		scrollPane.setBorder(new LineBorder(new Color(0, 100, 0)));
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPane.getVerticalScrollBar().setUnitIncrement(16);
		panelCentro.add(scrollPane, BorderLayout.CENTER);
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
	 * Devuelve la playlist asociada a esta ventana.
	 *
	 * @return playlist seleccionada
	 */
	public Playlist getPlaylist() {
		Playlist playlistActual = this.playlist;
		
		return playlistActual;
	}

	/**
	 * Establece la playlist asociada a esta ventana.
	 *
	 * @param playlist playlist a asignar
	 */
	public void setPlaylist(Playlist playlist) {
		this.playlist = playlist;
	}

	/**
	 * Devuelve la lista de canciones de la playlist.
	 *
	 * @return lista de canciones
	 */
	public ArrayList<Cancion> getLstCanciones() {
		ArrayList<Cancion> canciones = this.lstCanciones;
		
		return canciones;
	}

	/**
	 * Establece la lista de canciones de la playlist.
	 *
	 * @param lstCanciones lista de canciones a asignar
	 */
	public void setLstCanciones(ArrayList<Cancion> lstCanciones) {
		this.lstCanciones = lstCanciones;
	}

	/**
	 * Devuelve la lista de podcasts de la playlist.
	 *
	 * @return lista de podcasts
	 */
	public ArrayList<Podcast> getLstPodcasts() {
		ArrayList<Podcast> podcasts = this.lstPodcasts;
		
	return podcasts;
	}

	/**
	 * Establece la lista de podcasts de la playlist.
	 *
	 * @param lstPodcasts lista de podcasts a asignar
	 */
	public void setLstPodcasts(ArrayList<Podcast> lstPodcasts) {
		this.lstPodcasts = lstPodcasts;
	}
	/**
	 * Muestra el perfil del Usuario activo.
	 */
	private void mostrarPerfil() {
		String mensaje;
		String titulo;
		int tipo;
		Cliente cliente = controlador.getClienteActivo();
		if (cliente == null) {
			mensaje = "Perfil de Administrador\nUsuario: " + controlador.getUsuarioActivo().getUsername();
			titulo = "Perfil";
			tipo = JOptionPane.INFORMATION_MESSAGE;
		} else {
			String tipoCliente = "FREE";
			if (cliente.getTipo() == TipoUsuario.PREMIUM) {
				tipoCliente = "PREMIUM";
			}
			mensaje = "Nombre: " + cliente.getNombre() + " " + cliente.getApellido() + "\n" + "Usuario: "
					+ cliente.getUsername() + "\n" + "Idioma: " + cliente.getIdioma() + "\n" + "Tipo: " + tipoCliente;
			titulo = "Perfil";
			tipo = JOptionPane.INFORMATION_MESSAGE;
		}
		JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
	}
}
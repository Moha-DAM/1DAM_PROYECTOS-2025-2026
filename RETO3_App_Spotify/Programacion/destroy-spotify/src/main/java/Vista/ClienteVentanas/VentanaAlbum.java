package Vista.ClienteVentanas;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import Controlador.Controlador;
import Modelo.POO.*;
import Modelo.POO.enums.TipoUsuario;

public class VentanaAlbum extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Controlador controlador;
	private Album albumSeleccionado;
	private ArrayList<Cancion> lstCanciones;
	private List listaCanciones;

	/**
	 * Constructor con Controlador y Album. Inicializa y construye todos los
	 * componentes visuales.
	 *
	 * @param controlador       controlador compartido
	 * @param albumSeleccionado album a mostrar
	 */
	public VentanaAlbum(Controlador controlador, Album albumSeleccionado) {
		this.controlador = controlador;
		this.albumSeleccionado = albumSeleccionado;
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Ventana Album");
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

		JLabel lblTitulo = new JLabel("INFORMACION DEL ALBUM");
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

		// Atras
		JButton btnAtras = new JButton("Atras");
		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int idArtista = albumSeleccionado.getMusico().getIdArtista();
				ArrayList<Musico> lstMusicos = controlador.getMusicos();
				Musico musicoCompleto = null;

				for (Musico musico : lstMusicos) {
					if (musico.getIdArtista() == idArtista) {
						musicoCompleto = musico;
					}
				}

				if (musicoCompleto != null) {
					VentanaMusico ventanaMusico = new VentanaMusico(controlador, musicoCompleto);
					ventanaMusico.setVisible(true);
				}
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

		// Perfil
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

// CENTRO ------------------------------------------------------------------------------------
		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(30, 40, 30, 40));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new GridLayout(0, 2, 0, 0));

		JPanel panelLeftCenter = new JPanel();
		panelLeftCenter.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelCentro.add(panelLeftCenter);
		panelLeftCenter.setLayout(new BorderLayout(0, 0));

		JPanel panelHeaderLeftCenter = new JPanel();
		panelHeaderLeftCenter.setBorder(new EmptyBorder(15, 15, 15, 15));
		panelLeftCenter.add(panelHeaderLeftCenter, BorderLayout.NORTH);
		panelHeaderLeftCenter.setLayout(new BoxLayout(panelHeaderLeftCenter, BoxLayout.X_AXIS));

		// Lista de canciones
		JLabel lblDiscografia = new JLabel("Lista de canciones:");
		lblDiscografia.setAlignmentY(Component.TOP_ALIGNMENT);
		lblDiscografia.setAlignmentX(Component.RIGHT_ALIGNMENT);
		lblDiscografia.setForeground(new Color(0, 100, 0));
		lblDiscografia.setFont(new Font("Arial", Font.BOLD, 15));
		panelHeaderLeftCenter.add(lblDiscografia);

		ScrollPane scrollPane = new ScrollPane();
		panelLeftCenter.add(scrollPane, BorderLayout.CENTER);
		cargarCanciones(scrollPane);

		JPanel panelRightCenter = new JPanel();
		panelRightCenter.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelCentro.add(panelRightCenter);
		panelRightCenter.setLayout(new BorderLayout(0, 0));

		JPanel panelHeaderRight = new JPanel();
		panelHeaderRight.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelRightCenter.add(panelHeaderRight, BorderLayout.NORTH);
		panelHeaderRight.setLayout(new BoxLayout(panelHeaderRight, BoxLayout.X_AXIS));

		JPanel panelInfoCenter = new JPanel();
		panelInfoCenter.setBorder(new EmptyBorder(20, 25, 20, 25));
		panelRightCenter.add(panelInfoCenter, BorderLayout.CENTER);
		panelInfoCenter.setLayout(null);

		JLabel lblNombre = new JLabel("Nombre :");
		lblNombre.setBounds(10, 60, 58, 14);
		lblNombre.setAlignmentY(0.0f);
		lblNombre.setForeground(new Color(0, 100, 0));
		lblNombre.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblNombre);

		JLabel lblNombreValor = new JLabel(albumSeleccionado.getTitulo());
		lblNombreValor.setBounds(133, 59, 220, 16);
		panelInfoCenter.add(lblNombreValor);

		JLabel lblGenero = new JLabel("Genero :");
		lblGenero.setBounds(10, 85, 58, 14);
		lblGenero.setAlignmentY(0.0f);
		lblGenero.setForeground(new Color(0, 100, 0));
		lblGenero.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblGenero);

		JLabel lblGeneroValor = new JLabel(albumSeleccionado.getGenero());
		lblGeneroValor.setBounds(133, 84, 220, 16);
		panelInfoCenter.add(lblGeneroValor);

		JLabel lblAnio = new JLabel("Anio Publicacion:");
		lblAnio.setBounds(10, 110, 113, 14);
		lblAnio.setAlignmentY(0.0f);
		lblAnio.setForeground(new Color(0, 100, 0));
		lblAnio.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblAnio);

		JLabel lblAnioValor = new JLabel(String.valueOf(albumSeleccionado.getAnioPublicacion()));
		lblAnioValor.setBounds(133, 109, 220, 16);
		panelInfoCenter.add(lblAnioValor);

		ArrayList<Cancion> lstCancionesAlbum = controlador.getCancionesAlbum(albumSeleccionado.getIdAlbum());
		int totalCanciones = lstCancionesAlbum.size();
		int duracionTotalSeg = 0;

		for (Cancion cancion : lstCancionesAlbum) {
			duracionTotalSeg += cancion.getDuracion();
		}

		String duracionFormateada = (duracionTotalSeg / 60) + ":" + String.format("%02d", duracionTotalSeg % 60);

		JLabel lblNumCanciones = new JLabel("Nr canciones :");
		lblNumCanciones.setBounds(10, 135, 100, 14);
		lblNumCanciones.setForeground(new Color(0, 100, 0));
		lblNumCanciones.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblNumCanciones);

		JLabel lblNumCancionesValor = new JLabel(String.valueOf(totalCanciones));
		lblNumCancionesValor.setBounds(133, 135, 220, 16);
		panelInfoCenter.add(lblNumCancionesValor);

		JLabel lblDuracion = new JLabel("Duracion Total :");
		lblDuracion.setBounds(10, 160, 100, 14);
		lblDuracion.setForeground(new Color(0, 100, 0));
		lblDuracion.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblDuracion);

		JLabel lblDuracionValor = new JLabel(duracionFormateada);
		lblDuracionValor.setBounds(133, 159, 220, 16);
		panelInfoCenter.add(lblDuracionValor);

		JLabel lblDescripcion = new JLabel("Descripcion :");
		lblDescripcion.setBounds(10, 187, 88, 14);
		lblDescripcion.setAlignmentY(0.0f);
		lblDescripcion.setForeground(new Color(0, 100, 0));
		lblDescripcion.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblDescripcion);

		String descripcionAlbum = albumSeleccionado.getDescripcion();
		if (descripcionAlbum == null) {
			descripcionAlbum = "...";
		}

		JLabel lblDescripcionValor = new JLabel("<html>" + descripcionAlbum + "</html>");
		lblDescripcionValor.setVerticalAlignment(SwingConstants.TOP);
		lblDescripcionValor.setBounds(133, 185, 220, 68);
		panelInfoCenter.add(lblDescripcionValor);

		JLabel lblInformacionArtista = new JLabel("Informacion del album");
		lblInformacionArtista.setBounds(0, 21, 220, 18);
		lblInformacionArtista.setForeground(new Color(0, 100, 0));
		lblInformacionArtista.setFont(new Font("Arial", Font.BOLD, 15));
		panelInfoCenter.add(lblInformacionArtista);

		JPanel panelFoto = new JPanel();
		panelFoto.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelFoto.setBounds(0, 270, 320, 220);
		panelInfoCenter.add(panelFoto);
		panelFoto.setLayout(new BorderLayout(0, 0));

		JPanel panelHeaderFoto = new JPanel();
		panelHeaderFoto.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelFoto.add(panelHeaderFoto, BorderLayout.NORTH);
		panelHeaderFoto.setLayout(new BoxLayout(panelHeaderFoto, BoxLayout.X_AXIS));

		JLabel lblFoto = new JLabel("Portada del album");
		lblFoto.setForeground(new Color(0, 100, 0));
		lblFoto.setFont(new Font("Arial", Font.BOLD, 15));
		panelHeaderFoto.add(lblFoto);

		JLabel lblImage = new JLabel("");
		lblImage.setHorizontalAlignment(SwingConstants.CENTER);

		String ruta = "/images/albumes/" + albumSeleccionado.getImagenPortada();
		if (VentanaAlbum.class.getResource(ruta) != null) {
			ImageIcon icon = new ImageIcon(VentanaAlbum.class.getResource(ruta));
			Image img = icon.getImage();
			Image imgEscalada = img.getScaledInstance(220, 220, Image.SCALE_SMOOTH);
			lblImage.setIcon(new ImageIcon(imgEscalada));
		} else {
			lblImage.setText("Imagen no disponible");
		}

		panelFoto.add(lblImage, BorderLayout.CENTER);
	}

	/**
	 * Carga las canciones del album seleccionado en la lista. Al hacer doble clic
	 * sobre una cancion, abre la ventana de reproduccion.
	 *
	 * @param scrollPane panel donde se anade la lista de canciones
	 */
	private void cargarCanciones(ScrollPane scrollPane) {
		lstCanciones = controlador.getCancionesAlbum(albumSeleccionado.getIdAlbum());
		listaCanciones = new List();

		// Lista de canciones
		if (lstCanciones.isEmpty()) {
			listaCanciones.add("No hay canciones");
		} else {
			for (Cancion cancion : lstCanciones) {
				int minutos = cancion.getDuracion() / 60;
				int segundos = cancion.getDuracion() % 60;
				listaCanciones.add(cancion.getTitulo() + " - " + minutos + ":" + String.format("%02d", segundos));
			}
		}

		listaCanciones.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				if (evento.getClickCount() == 2) {
					int indice = listaCanciones.getSelectedIndex();

					if (indice != -1 && !lstCanciones.isEmpty()) {
						Cancion cancionSeleccionada = lstCanciones.get(indice);
						cancionSeleccionada.setAlbum(albumSeleccionado);

						for (Cancion cancion : lstCanciones) {
							cancion.setAlbum(albumSeleccionado);
						}

						VentanaReproduccionCancion ventanaReproduccionCancion = new VentanaReproduccionCancion(
								controlador, lstCanciones, indice);
						ventanaReproduccionCancion.setVisible(true);
						dispose();
					}
				}
			}

			@Override
			public void mouseEntered(MouseEvent evento) {
			}

			@Override
			public void mouseExited(MouseEvent evento) {
			}

			@Override
			public void mousePressed(MouseEvent evento) {
			}

			@Override
			public void mouseReleased(MouseEvent evento) {
			}
		});

		scrollPane.add(listaCanciones);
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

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

public class VentanaPodcast extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JList<String > listEpisodios;
	private DefaultListModel<String> modeloEpisodios;
	private JTextArea  txtInfoPodcaster;
	private Controlador controlador;
	private Podcaster podcaster;
	private  ArrayList<Podcast > lstPodcasts;

	/**
	 * Constructor con Controlador y Podcaster. Inicializa y construye todos los componentes visuales.
	 *
	 * @param controlador controlador compartido
	 * @param podcaster podcaster a mostrar
	 */
	public VentanaPodcast(Controlador controlador, Podcaster podcaster) {
		this.controlador = controlador;
		this.podcaster = podcaster;
		this.lstPodcasts = new ArrayList<>();

		if(podcaster !=null){
			this.lstPodcasts = controlador.getPodcastsDePodcaster(podcaster.getIdArtista());
		}

		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Ventana Podcast");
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

		JLabel lblTitulo = new JLabel("EXPLORAR PODCAST");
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
			if(controlador.getUsuarioActivo() !=null){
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

		//Atras
		JButton btnAtras = new JButton("Atras");
		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VentanaPodcasters ventanaPodcasters = new VentanaPodcasters(controlador);
				ventanaPodcasters.setVisible(true);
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
		panelFooterRight.add(btnPerfil);

//CENTRO ------------------------------------------------------------------------------------
		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(20, 40, 20, 40));
		panelCentro.setBackground(new Color(240, 240, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new GridLayout(0, 2, 10, 0));

		JPanel panelIzquierda = new JPanel();
		panelIzquierda.setOpaque(false);
		panelCentro.add(panelIzquierda);
		panelIzquierda.setLayout(new BorderLayout(0, 0));

		JLabel lblEpisodios = new JLabel("Lista de episodios");
		lblEpisodios.setFont(new Font("Arial", Font.BOLD, 15));
		lblEpisodios.setForeground(new Color(0, 100, 0));
		lblEpisodios.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
		panelIzquierda.add(lblEpisodios, BorderLayout.NORTH);

		modeloEpisodios = new DefaultListModel<String>();
		cargarEpisodios();

		listEpisodios = new JList<String>(modeloEpisodios);
		listEpisodios.setFont(new Font("Arial", Font.BOLD, 14));
		listEpisodios.setForeground(new Color(46, 100, 46));
		listEpisodios.setFixedCellHeight(35);
		listEpisodios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		listEpisodios.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		listEpisodios.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				if(evento.getClickCount() == 2){
					abrirPodcastSeleccionado();
				}
			}
		});

		JScrollPane scrollEpisodios = new JScrollPane(listEpisodios);
		scrollEpisodios.setBorder(new LineBorder(new Color(0, 100, 0)));
		panelIzquierda.add(scrollEpisodios, BorderLayout.CENTER);

		JPanel panelDerecha = new JPanel();
		panelDerecha.setOpaque(false);
		panelCentro.add(panelDerecha);
		panelDerecha.setLayout(new BorderLayout(0, 0));

		JLabel lblInfo = new JLabel("Informacion del podcaster");
		lblInfo.setFont(new Font("Arial", Font.BOLD, 15));
		lblInfo.setForeground(new Color(0, 100, 0));
		lblInfo.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
		panelDerecha.add(lblInfo, BorderLayout.NORTH);

		JPanel panelInfo = new JPanel();
		panelInfo.setOpaque(false);
		panelInfo.setLayout(new BorderLayout(0, 10));
		panelDerecha.add(panelInfo, BorderLayout.CENTER);

		txtInfoPodcaster = new JTextArea();
		txtInfoPodcaster.setFont(new Font("Arial", Font.PLAIN, 13));
		txtInfoPodcaster.setEditable(false);
		txtInfoPodcaster.setLineWrap(true);
		txtInfoPodcaster.setWrapStyleWord(true);
		txtInfoPodcaster.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		cargarInformacionPodcaster();

		JScrollPane scrollInfo = new JScrollPane(txtInfoPodcaster);
		scrollInfo.setBorder(new LineBorder(new Color(0, 100, 0)));
		scrollInfo.setPreferredSize(new Dimension(250, 140));
		panelInfo.add(scrollInfo, BorderLayout.NORTH);

		JPanel panelFoto = new JPanel();
		panelFoto.setBackground(new Color(240, 240, 240));
		panelFoto.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelInfo.add(panelFoto, BorderLayout.CENTER);
		panelFoto.setLayout(new BorderLayout(0, 0));

		JLabel lblFoto = new JLabel("Foto del Podcaster");
		lblFoto.setForeground(new Color(0, 100, 0));
		lblFoto.setFont(new Font("Arial", Font.BOLD, 15));
		panelFoto.add(lblFoto, BorderLayout.NORTH);

		JLabel lblImage = new JLabel("");
		lblImage.setHorizontalAlignment(SwingConstants.CENTER);
		panelFoto.add(lblImage, BorderLayout.CENTER);
		cargarImagenPodcaster(lblImage);
	}

	/**
	 * Carga los episodios del podcaster en el modelo de la lista.
	 */
	private void cargarEpisodios() {
		if(lstPodcasts ==null || lstPodcasts.isEmpty())  {
			modeloEpisodios.addElement("No hay episodios disponibles");
		}else{
			for(Podcast podcast :  lstPodcasts){
				
				int duracion = podcast.getDuracion();
				String tiempo = (duracion / 60) + ":" + String.format("%02d", duracion % 60);
				modeloEpisodios.addElement(podcast.getTitulo() + " - " + tiempo);
			}
		}
	}

	/**
	 * Carga la informacion del podcaster en el area de texto.
	 */
	private void cargarInformacionPodcaster() {
		if(podcaster !=null){
			
			String descripcion = "-";
			if(podcaster.getDescripcion() != null)   {
				descripcion = podcaster.getDescripcion();
			}
			txtInfoPodcaster.setText("NOMBRE: " + podcaster.getNombre()+ "\nGENERO: " + podcaster.getGenero()
					                + "\nDESCRIPCION: " + descripcion);
		}else{
			txtInfoPodcaster.setText("Sin podcaster seleccionado");
		}
	}

	/**
	 * Carga la imagen del podcaster en el label indicado.
	 *
	 * @param lblImage label donde se muestra la imagen
	 */
	private void cargarImagenPodcaster(JLabel  lblImage) {
		
		if(podcaster !=null){
			String ruta = "/images/podcasters/" + podcaster.getImagen();
			
			if(VentanaPodcast.class.getResource(ruta) !=null){
				ImageIcon icon = new ImageIcon(VentanaPodcast.class.getResource(ruta));
				Image img = icon.getImage();
				Image imgEscalada = img.getScaledInstance(220, 220, Image.SCALE_SMOOTH);
				lblImage.setIcon(new ImageIcon(imgEscalada));
				lblImage.setText("");
			}else{
				lblImage.setIcon(null);
				lblImage.setText("Imagen no disponible");
			}
		}
	}

	/**
	 * Abre la ventana de reproduccion del episodio seleccionado en la lista.
	 */
	private void abrirPodcastSeleccionado() {
		int indice = listEpisodios.getSelectedIndex();

		if(indice >= 0 && indice < lstPodcasts.size()){
			ArrayList<Podcast> copiaLista = new ArrayList<>(lstPodcasts);
			VentanaReproduccionPodcast ventanaReproduccionPodcast = new VentanaReproduccionPodcast(controlador, copiaLista, indice, podcaster);
			ventanaReproduccionPodcast.setVisible(true);
			dispose();
		}
	}

	/**
	 * Muestra el perfil del Usuario activo.
	 */
	private void mostrarPerfil() {
		String mensaje;
		String titulo;
		int tipo;

		Cliente cliente = controlador.getClienteActivo();
		if(cliente == null){
			mensaje = "Perfil de Administrador\nUsuario: " + controlador.getUsuarioActivo().getUsername();
			titulo = "Perfil";
			tipo = JOptionPane.INFORMATION_MESSAGE;
		}else{
			String tipoCliente = "FREE";
			if(cliente.getTipo() == TipoUsuario.PREMIUM){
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
package Vista.ClienteVentanas;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import Controlador.Controlador;
import Modelo.POO.*;
import Modelo.POO.enums.TipoUsuario;

public class VentanaPodcasters extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Controlador controlador;
	private ArrayList< Podcaster> lstPodcasters;
	private List listaPodcasters ;

	/**
	 * Constructor con Controlador. Inicializa y construye todos los componentes visuales.
	 *
	 * @param controlador controlador compartido
	 */
	public VentanaPodcasters(Controlador controlador) {
		this.setControlador(controlador);
		this.lstPodcasters = controlador.getPodcasters();
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Ventana Podcasters");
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

		JLabel lblTitulo = new JLabel("LISTA DE PODCASTERS");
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
				VentanaMenu ventanaMenu = new VentanaMenu(controlador);
				ventanaMenu.setVisible(true);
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

		JLabel lblLista = new JLabel("Lista de podcasters");
		lblLista.setAlignmentY(Component.TOP_ALIGNMENT);
		lblLista.setAlignmentX(Component.RIGHT_ALIGNMENT);
		lblLista.setForeground(new Color(0, 100, 0));
		lblLista.setFont(new Font("Arial", Font.BOLD, 15));
		panelHeaderLeftCenter.add(lblLista);

		ScrollPane scrollPane = new ScrollPane();
		panelLeftCenter.add(scrollPane, BorderLayout.CENTER);

		listaPodcasters = new List();

		if(lstPodcasters ==null || lstPodcasters.isEmpty()){
			listaPodcasters.add("No hay podcasters");
		}else{
			for( Podcaster podcaster: lstPodcasters){
				int reproducciones = 0;
				ArrayList<Podcast> lstPodcasts = controlador.getPodcastsDePodcaster(podcaster.getIdArtista());
				for(Podcast podcast : lstPodcasts){
					reproducciones = reproducciones + controlador.getReproduccionesDe(podcast.getIdAudio());
				}
				listaPodcasters.add(podcaster.getNombre() + " (" + reproducciones + " reproducciones)");
			}
		}

		JPanel panelRightCenter = new JPanel();
		panelRightCenter.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelCentro.add(panelRightCenter);
		panelRightCenter.setLayout(new BorderLayout(0, 0));

		JPanel panelInfoCenter = new JPanel();
		panelInfoCenter.setBorder(new EmptyBorder(20, 25, 20, 25));
		panelRightCenter.add(panelInfoCenter, BorderLayout.CENTER);
		panelInfoCenter.setLayout(null);

		JLabel lblInformacion = new JLabel("Informacion del podcaster");
		lblInformacion.setBounds(0, 21, 200, 18);
		lblInformacion.setForeground(new Color(0, 100, 0));
		lblInformacion.setFont(new Font("Arial", Font.BOLD, 15));
		panelInfoCenter.add(lblInformacion);

		JLabel lblNombre = new JLabel("Nombre :");
		lblNombre.setBounds(10, 60, 80, 14);
		lblNombre.setForeground(new Color(0, 100, 0));
		lblNombre.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblNombre);

		JLabel lblNombreValor = new JLabel("");
		lblNombreValor.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNombreValor.setBounds(110, 58, 200, 16);
		panelInfoCenter.add(lblNombreValor);

		JLabel lblGenero = new JLabel("Genero :");
		lblGenero.setBounds(10, 93, 80, 14);
		lblGenero.setForeground(new Color(0, 100, 0));
		lblGenero.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblGenero);

		JLabel lblGeneroValor = new JLabel("");
		lblGeneroValor.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblGeneroValor.setBounds(110, 92, 200, 16);
		panelInfoCenter.add(lblGeneroValor);

		JLabel lblDescripcion = new JLabel("Descripcion :");
		lblDescripcion.setBounds(10, 128, 88, 14);
		lblDescripcion.setForeground(new Color(0, 100, 0));
		lblDescripcion.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblDescripcion);

		JLabel lblDescripcionValor = new JLabel("");
		lblDescripcionValor.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblDescripcionValor.setBounds(110, 119, 200, 35);
		panelInfoCenter.add(lblDescripcionValor);

		JPanel panelFoto = new JPanel();
		panelFoto.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelFoto.setBounds(0, 215, 300, 239);
		panelFoto.setLayout(new BorderLayout(0, 0));
		panelInfoCenter.add(panelFoto);

		JPanel panelHeaderFoto = new JPanel();
		panelHeaderFoto.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelFoto.add(panelHeaderFoto, BorderLayout.NORTH);
		panelHeaderFoto.setLayout(new BoxLayout(panelHeaderFoto, BoxLayout.X_AXIS));

		JLabel lblFoto = new JLabel("Foto del Podcaster");
		lblFoto.setForeground(new Color(0, 100, 0));
		lblFoto.setFont(new Font("Arial", Font.BOLD, 15));
		panelHeaderFoto.add(lblFoto);

		JLabel lblImage = new JLabel("");
		lblImage.setHorizontalAlignment(SwingConstants.CENTER);
		panelFoto.add(lblImage, BorderLayout.CENTER);

		listaPodcasters.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				if(evento.getClickCount() == 2){
					int indice = listaPodcasters.getSelectedIndex();

					if(indice != -1 && lstPodcasters !=null && !lstPodcasters.isEmpty()){
						Podcaster podcasterSeleccionado = lstPodcasters.get(indice);
						VentanaPodcast ventanaPodcast = new VentanaPodcast(controlador, podcasterSeleccionado);
						ventanaPodcast.setVisible(true);
						dispose();
					}
				}
			}
		});

		listaPodcasters.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				int indice = listaPodcasters.getSelectedIndex();

				if(indice != -1 && lstPodcasters !=null && !lstPodcasters.isEmpty()){
					Podcaster podcaster = lstPodcasters.get(indice);
					lblNombreValor.setText(podcaster.getNombre());
					lblGeneroValor.setText(podcaster.getGenero());

					String descripcion = "";
					if(podcaster.getDescripcion() !=null){
						descripcion = podcaster.getDescripcion();
					}
					lblDescripcionValor.setText("<html>" + descripcion + "</html>");

					String ruta = "/images/podcasters/" + podcaster.getImagen();
					if(VentanaPodcasters.class.getResource(ruta) != null){
						ImageIcon icon = new ImageIcon(VentanaPodcasters.class.getResource(ruta));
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
		});

		scrollPane.add(listaPodcasters);

		if(lstPodcasters !=null && !lstPodcasters.isEmpty()){
			Podcaster podcaster = lstPodcasters.get(0);
			lblNombreValor.setText(podcaster.getNombre());
			lblGeneroValor.setText(podcaster.getGenero());

			String descripcion = "";
			if(podcaster.getDescripcion() !=null){
				descripcion = podcaster.getDescripcion();
			}
			lblDescripcionValor.setText("<html>" + descripcion + "</html>");

			String ruta = "/images/podcasters/" + podcaster.getImagen();
			if(VentanaPodcasters.class.getResource(ruta) != null){
				ImageIcon icon = new ImageIcon(VentanaPodcasters.class.getResource(ruta));
				Image img = icon.getImage();
				Image imgEscalada = img.getScaledInstance(220, 220, Image.SCALE_SMOOTH);
				lblImage.setIcon(new ImageIcon(imgEscalada));
			}else{
				lblImage.setText("Imagen no disponible");
			}
		}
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
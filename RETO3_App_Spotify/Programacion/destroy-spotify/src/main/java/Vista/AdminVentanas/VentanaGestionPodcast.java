package Vista.AdminVentanas;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import Controlador.Controlador;
import Modelo.POO.*;
import Vista.ClienteVentanas.VentanaMenu;

public class VentanaGestionPodcast extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Controlador controlador;

	/**
	 * Constructor con Controlador para compartirlo con los CRUD hijos.
	 *
	 * @param controlador controlador compartido
	 */
	public VentanaGestionPodcast(Controlador controlador) {
		this();
		this.controlador = controlador;
	}

	/**
	 * Constructor por defecto. Inicializa y construye todos los componentes visuales.
	 */
	public VentanaGestionPodcast() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaGestionPodcast.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Gestion de Podcast");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 850, 750);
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

		JLabel lblTitulo = new JLabel("GESTION DE PODCAST");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo);

		JLabel lblIconMusic = new JLabel("");
		lblIconMusic.setIcon(new ImageIcon(
				VentanaGestionPodcast.class.getResource("/images/icones/music.png")));
		lblIconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		JLabel lblIconUser = new JLabel("Admin");
		lblIconUser.setIcon(new ImageIcon(
				VentanaGestionPodcast.class.getResource("/images/icones/profil.png")));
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

		//Atras
		JPanel panelLeft = new JPanel();
		panelLeft.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelLeft.setOpaque(false);
		panelLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
		panelFooter.add(panelLeft, BorderLayout.WEST);

		JButton btnAtras = new JButton("Atras");
		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VentanaMenuAdmin ventanaMenuAdmin = new VentanaMenuAdmin(controlador);
				ventanaMenuAdmin.setVisible(true);
				dispose();
			}
		});
		btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
		btnAtras.setForeground(new Color(51, 153, 0));
		btnAtras.setIcon(new ImageIcon(
				VentanaGestionPodcast.class.getResource("/images/icones/iconAtras (1).png")));
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelLeft.add(btnAtras);

		//Perfil
		JPanel panelFooterRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
		panelFooterRight.setOpaque(false);
		panelFooter.add(panelFooterRight, BorderLayout.EAST);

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
		panelCentro.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

		JPanel panelCards = new JPanel();
		panelCards.setBackground(new Color(240, 240, 240));
		panelCentro.add(panelCards, BorderLayout.CENTER);
		panelCards.setLayout(new GridLayout(2, 1, 20, 20));
		panelCards.setBorder(BorderFactory.createEmptyBorder(60, 120, 60, 120));

		//CRUD Podcaster
		JPanel panelPodcasters = new JPanel();
		panelPodcasters.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				VentanaCRUDPodcaster ventanaCRUDPodcaster = new VentanaCRUDPodcaster(controlador);
				ventanaCRUDPodcaster.setVisible(true);
				dispose();
			}
			@Override
			public void mouseEntered(MouseEvent evento) {
				panelPodcasters.setBackground(new Color(220, 245, 220));
			}
			@Override
			public void mouseExited(MouseEvent evento) {
				panelPodcasters.setBackground(new Color(245, 255, 250));
			}
		});
		panelPodcasters.setBackground(new Color(245, 255, 250));
		panelCards.add(panelPodcasters);
		panelPodcasters.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelPodcasters.setLayout(new BorderLayout(0, 0));

		JLabel lblIconPodcasters = new JLabel("");
		lblIconPodcasters.setIcon(new ImageIcon(
				VentanaGestionPodcast.class.getResource("/images/icones/iconoPodcast.png")));
		panelPodcasters.add(lblIconPodcasters, BorderLayout.WEST);

		JLabel lblTextPodcasters = new JLabel("Gestionar podcasters");
		lblTextPodcasters.setBackground(new Color(240, 255, 240));
		lblTextPodcasters.setForeground(new Color(51, 153, 102));
		lblTextPodcasters.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextPodcasters.setHorizontalAlignment(SwingConstants.CENTER);
		panelPodcasters.add(lblTextPodcasters, BorderLayout.CENTER);

		JLabel lblArrow1 = new JLabel(">");
		lblArrow1.setForeground(new Color(51, 153, 51));
		lblArrow1.setFont(new Font("Arial", Font.BOLD, 18));
		panelPodcasters.add(lblArrow1, BorderLayout.EAST);

		//CRUD Podcast
		JPanel panelPodcasts = new JPanel();
		panelPodcasts.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				VentanaCRUDPodcast ventanaCRUDPodcast = new VentanaCRUDPodcast(controlador);
				ventanaCRUDPodcast.setVisible(true);
				dispose();
			}
			@Override
			public void mouseEntered(MouseEvent evento) {
				panelPodcasts.setBackground(new Color(220, 245, 220));
			}
			@Override
			public void mouseExited(MouseEvent evento) {
				panelPodcasts.setBackground(new Color(245, 255, 250));
			}
		});
		panelPodcasts.setBackground(new Color(245, 255, 250));
		panelPodcasts.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelCards.add(panelPodcasts);
		panelPodcasts.setLayout(new BorderLayout(0, 0));

		JLabel lblIconPodcasts = new JLabel("");
		lblIconPodcasts.setIcon(new ImageIcon(
				VentanaGestionPodcast.class.getResource("/images/icones/music.png")));
		panelPodcasts.add(lblIconPodcasts, BorderLayout.WEST);

		JLabel lblTextPodcasts = new JLabel("Gestionar podcasts");
		lblTextPodcasts.setForeground(new Color(51, 153, 102));
		lblTextPodcasts.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextPodcasts.setHorizontalAlignment(SwingConstants.CENTER);
		panelPodcasts.add(lblTextPodcasts, BorderLayout.CENTER);

		JLabel lblArrow2 = new JLabel(">");
		lblArrow2.setForeground(new Color(51, 153, 51));
		lblArrow2.setFont(new Font("Arial", Font.BOLD, 18));
		panelPodcasts.add(lblArrow2, BorderLayout.EAST);

	}

	/**
	 * Muestra el perfil del administrador activo.
	 */
	private void mostrarPerfil() {
		String mensaje;
		String titulo;
		int tipo;

		if(controlador ==null || controlador.getUsuarioActivo()== null){
			mensaje = "No hay sesion activa";
			titulo = "Error";
			tipo = JOptionPane.ERROR_MESSAGE;
		}else{
			Usuario admin = controlador.getUsuarioActivo();
			mensaje = "Usuario: " + admin.getUsername() + "\nNombre: " + admin.getNombre() + " " + admin.getApellido()
					+ "\nIdioma: " + admin.getIdioma() + "\nTipo: ADMINISTRADOR";
			titulo = "Perfil de Administrador";
			tipo = JOptionPane.INFORMATION_MESSAGE;
		}
	JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
	}
}
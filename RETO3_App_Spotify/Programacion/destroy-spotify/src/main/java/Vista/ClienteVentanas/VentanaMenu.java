package Vista.ClienteVentanas;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import Controlador.Controlador;
import Vista.VentanaLogin;

public class VentanaMenu extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Controlador controlador;

	/**
	 * Constructor con Controlador. Inicializa y construye todos los componentes visuales.
	 *
	 * @param controlador controlador compartido
	 */
	public VentanaMenu(Controlador controlador) {
		this.setControlador(controlador);
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Menu Principal");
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

		JLabel lblTitulo = new JLabel("MENU PRINCIPAL");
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
			if(controlador.getUsuarioActivo() != null){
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
				controlador.cerrarSesion();
				VentanaLogin ventanaLogin = new VentanaLogin(controlador);
				ventanaLogin.setVisible(true);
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
				VentanaPerfil ventanaPerfil = new VentanaPerfil(controlador);
				ventanaPerfil.setVisible(true);
				dispose();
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
		panelCards.setLayout(new GridLayout(3, 1, 20, 20));
		panelCards.setBorder(BorderFactory.createEmptyBorder(40, 120, 40, 120));

		// Musica
		JPanel panelMusica = new JPanel();
		panelMusica.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				VentanaMusicos ventanaMusicos = new VentanaMusicos(controlador);
				ventanaMusicos.setVisible(true);
				dispose();
			}
		});
		panelMusica.setCursor(new Cursor(Cursor.HAND_CURSOR));
		panelMusica.setBackground(new Color(245, 255, 250));
		panelCards.add(panelMusica);
		panelMusica.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelMusica.setLayout(new BorderLayout(0, 0));

		JLabel lblIconMusica = new JLabel("");
		lblIconMusica.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		panelMusica.add(lblIconMusica, BorderLayout.WEST);

		JLabel lblTextMusica = new JLabel("Descubrir musica");
		lblTextMusica.setBackground(new Color(240, 255, 240));
		lblTextMusica.setForeground(new Color(51, 153, 102));
		lblTextMusica.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextMusica.setHorizontalAlignment(SwingConstants.CENTER);
		panelMusica.add(lblTextMusica, BorderLayout.CENTER);

		JLabel lblArrow1 = new JLabel(">");
		lblArrow1.setForeground(new Color(51, 153, 51));
		lblArrow1.setFont(new Font("Arial", Font.BOLD, 18));
		panelMusica.add(lblArrow1, BorderLayout.EAST);

		// Podcast
		JPanel panelPodcast = new JPanel();
		panelPodcast.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				VentanaPodcasters ventanaPodcasters = new VentanaPodcasters(controlador);
				ventanaPodcasters.setVisible(true);
				dispose();
			}
		});
		panelPodcast.setCursor(new Cursor(Cursor.HAND_CURSOR));
		panelPodcast.setBackground(new Color(245, 255, 250));
		panelPodcast.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelCards.add(panelPodcast);
		panelPodcast.setLayout(new BorderLayout(0, 0));

		JLabel lblIconPodcast = new JLabel("");
		lblIconPodcast.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/iconoPodcast.png")));
		panelPodcast.add(lblIconPodcast, BorderLayout.WEST);

		JLabel lblTextPodcast = new JLabel("Descubrir podcast");
		lblTextPodcast.setForeground(new Color(51, 153, 102));
		lblTextPodcast.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextPodcast.setHorizontalAlignment(SwingConstants.CENTER);
		panelPodcast.add(lblTextPodcast, BorderLayout.CENTER);

		JLabel lblArrow2 = new JLabel(">");
		lblArrow2.setForeground(new Color(51, 153, 51));
		lblArrow2.setFont(new Font("Arial", Font.BOLD, 18));
		panelPodcast.add(lblArrow2, BorderLayout.EAST);

		// Playlist
		JPanel panelPlaylist = new JPanel();
		panelPlaylist.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				VentanaGestionPlaylist ventanaGestionPlaylist = new VentanaGestionPlaylist(controlador);
				ventanaGestionPlaylist.setVisible(true);
				dispose();
			}
		});
		panelPlaylist.setCursor(new Cursor(Cursor.HAND_CURSOR));
		panelPlaylist.setBackground(new Color(245, 255, 250));
		panelPlaylist.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelCards.add(panelPlaylist);
		panelPlaylist.setLayout(new BorderLayout(0, 0));

		JLabel lblIconPlaylist = new JLabel();
		lblIconPlaylist.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/iconoPlaylist.png")));
		panelPlaylist.add(lblIconPlaylist, BorderLayout.WEST);

		JLabel lblTextPlaylist = new JLabel("Mis Playlist");
		lblTextPlaylist.setForeground(new Color(51, 153, 102));
		lblTextPlaylist.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextPlaylist.setHorizontalAlignment(SwingConstants.CENTER);
		panelPlaylist.add(lblTextPlaylist, BorderLayout.CENTER);

		JLabel lblArrow3 = new JLabel(">");
		lblArrow3.setForeground(new Color(51, 153, 51));
		lblArrow3.setFont(new Font("Arial", Font.BOLD, 18));
		panelPlaylist.add(lblArrow3, BorderLayout.EAST);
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
}

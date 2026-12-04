package Vista.AdminVentanas;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import Controlador.Controlador;
import Modelo.POO.*;
import Vista.VentanaLogin;
import Vista.ClienteVentanas.VentanaMenu;

public class VentanaMenuAdmin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Controlador controlador;

	/**
	 * Constructor con Controlador. Inicializa y construye todos los componentes visuales.
	 *
	 * @param controlador controlador compartido
	 */
	public VentanaMenuAdmin(Controlador controlador) {
		this.controlador = controlador;
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaMenuAdmin.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Menu Administrador");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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

		JLabel lblTitulo = new JLabel("MENU ADMINISTRADOR");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo);

		JLabel lblIconMusic = new JLabel("");
		lblIconMusic.setIcon(new ImageIcon(VentanaMenuAdmin.class.getResource("/images/icones/music.png")));
		lblIconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		String nombreAdmin = "Admin";
		if(controlador.getUsuarioActivo() != null){
			nombreAdmin = controlador.getUsuarioActivo().getNombre();
		}

		JLabel lblIconUser = new JLabel(nombreAdmin);
		lblIconUser.setIcon(new ImageIcon(VentanaMenuAdmin.class.getResource("/images/icones/profil.png")));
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
				controlador.cerrarSesion();
				VentanaLogin ventanaLogin = new VentanaLogin(controlador);
				ventanaLogin.setVisible(true);
				dispose();
			}
		});
		btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
		btnAtras.setForeground(new Color(51, 153, 0));
		btnAtras.setIcon(new ImageIcon(VentanaMenuAdmin.class.getResource("/images/icones/iconAtras (1).png")));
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
		panelCards.setLayout(new GridLayout(3, 1, 20, 20));
		panelCards.setBorder(BorderFactory.createEmptyBorder(40, 120, 40, 120));

		//Musica
		JPanel panelMusica = new JPanel();
		panelMusica.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				VentanaGestionMusica ventanaGestionMusica = new VentanaGestionMusica(controlador);
				ventanaGestionMusica.setVisible(true);
				dispose();
			}
			@Override
			public void mouseEntered(MouseEvent evento) {
				panelMusica.setBackground(new Color(220, 245, 220));
			}
			@Override
			public void mouseExited(MouseEvent evento) {
				panelMusica.setBackground(new Color(245, 255, 250));
			}
		});
		panelMusica.setBackground(new Color(245, 255, 250));
		panelCards.add(panelMusica);
		panelMusica.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelMusica.setLayout(new BorderLayout(0, 0));

		JLabel lblIconMusica = new JLabel("");
		lblIconMusica.setIcon(new ImageIcon(VentanaMenuAdmin.class.getResource("/images/icones/iconoMusic.png")));
		panelMusica.add(lblIconMusica, BorderLayout.WEST);

		JLabel lblTextMusica = new JLabel("Gestionar musica");
		lblTextMusica.setBackground(new Color(240, 255, 240));
		lblTextMusica.setForeground(new Color(51, 153, 102));
		lblTextMusica.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextMusica.setHorizontalAlignment(SwingConstants.CENTER);
		panelMusica.add(lblTextMusica, BorderLayout.CENTER);

		JLabel lblArrow1 = new JLabel(">");
		lblArrow1.setForeground(new Color(51, 153, 51));
		lblArrow1.setFont(new Font("Arial", Font.BOLD, 18));
		panelMusica.add(lblArrow1, BorderLayout.EAST);

		//Podcast
		JPanel panelPodcast = new JPanel();
		panelPodcast.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				VentanaGestionPodcast ventanaGestionPodcast = new VentanaGestionPodcast(controlador);
				ventanaGestionPodcast.setVisible(true);
				dispose();
			}
			@Override
			public void mouseEntered(MouseEvent evento) {
				panelPodcast.setBackground(new Color(220, 245, 220));
			}
			@Override
			public void mouseExited(MouseEvent evento) {
				panelPodcast.setBackground(new Color(245, 255, 250));
			}
		});
		panelPodcast.setBackground(new Color(245, 255, 250));
		panelPodcast.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelCards.add(panelPodcast);
		panelPodcast.setLayout(new BorderLayout(0, 0));

		JLabel lblIconPodcast = new JLabel("");
		lblIconPodcast.setIcon(new ImageIcon(VentanaMenuAdmin.class.getResource("/images/icones/iconoPodcast.png")));
		panelPodcast.add(lblIconPodcast, BorderLayout.WEST);

		JLabel lblTextPodcast = new JLabel("Gestionar podcast");
		lblTextPodcast.setForeground(new Color(51, 153, 102));
		lblTextPodcast.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextPodcast.setHorizontalAlignment(SwingConstants.CENTER);
		panelPodcast.add(lblTextPodcast, BorderLayout.CENTER);

		JLabel lblArrow2 = new JLabel(">");
		lblArrow2.setForeground(new Color(51, 153, 51));
		lblArrow2.setFont(new Font("Arial", Font.BOLD, 18));
		panelPodcast.add(lblArrow2, BorderLayout.EAST);

		//Estadisticas
		JPanel panelEstadisticas = new JPanel();
		panelEstadisticas.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				VentanaMenuEstadisticas ventanaMenuEstadisticas = new VentanaMenuEstadisticas(controlador);
				ventanaMenuEstadisticas.setVisible(true);
				dispose();
			}
			@Override
			public void mouseEntered(MouseEvent evento) {
				panelEstadisticas.setBackground(new Color(220, 245, 220));
			}
			@Override
			public void mouseExited(MouseEvent evento) {
				panelEstadisticas.setBackground(new Color(245, 255, 250));
			}
		});
		panelEstadisticas.setBackground(new Color(245, 255, 250));
		panelEstadisticas.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelCards.add(panelEstadisticas);
		panelEstadisticas.setLayout(new BorderLayout(0, 0));

		JLabel lblIconEstadisticas = new JLabel("");
		lblIconEstadisticas.setIcon(new ImageIcon(VentanaMenuAdmin.class.getResource("/images/icones/iconoPlaylist.png")));
		panelEstadisticas.add(lblIconEstadisticas, BorderLayout.WEST);

		JLabel lblTextEstadisticas = new JLabel("Estadisticas");
		lblTextEstadisticas.setForeground(new Color(51, 153, 102));
		lblTextEstadisticas.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextEstadisticas.setHorizontalAlignment(SwingConstants.CENTER);
		panelEstadisticas.add(lblTextEstadisticas, BorderLayout.CENTER);

		JLabel lblArrow3 = new JLabel(">");
		lblArrow3.setForeground(new Color(51, 153, 51));
		lblArrow3.setFont(new Font("Arial", Font.BOLD, 18));
		panelEstadisticas.add(lblArrow3, BorderLayout.EAST);
	}

	/**
	 * Muestra el perfil del administrador activo.
	 */
	private void mostrarPerfil() {
		String mensaje;
		String titulo;
		int tipo ;

		if(controlador ==null || controlador.getUsuarioActivo()== null){
			mensaje = "No hay sesion activa";
			titulo = "Error";
			tipo = JOptionPane.ERROR_MESSAGE;
		}else{
			Usuario admin = controlador.getUsuarioActivo();
			mensaje = "Usuario: " + admin.getUsername() + "\nNombre: " + admin.getNombre() + " " + admin.getApellido()
					+ "\nIdioma: " +admin.getIdioma() + "\nTipo: ADMINISTRADOR";
			titulo = "Perfil de Administrador";
			tipo = JOptionPane.INFORMATION_MESSAGE;
		}
		JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
	}
}
package Vista.AdminVentanas;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import Controlador.Controlador;
import Modelo.POO.*;
import Vista.ClienteVentanas.VentanaMenu;

public class VentanaMenuEstadisticas extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Controlador controlador;
	private JLabel lblUsuarioHeader;

	/**
	 * Constructor con Controlador. Lo usa VentanaMenuAdmin para mantener la
	 * sesion al pulsar Estadisticas.
	 *
	 * @param controlador controlador compartido
	 */
	public VentanaMenuEstadisticas(Controlador controlador) {
		this();
		this.controlador = controlador;

		if(controlador != null && controlador.getUsuarioActivo() != null){
			lblUsuarioHeader.setText(controlador.getUsuarioActivo().getNombre());
		}
	}

	/**
	 * Constructor por defecto. Inicializa y construye todos los componentes visuales.
	 */
	public VentanaMenuEstadisticas() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaMenuEstadisticas.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Menu Estadisticas");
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

		JLabel lblTitulo = new JLabel("MENU ESTADISTICAS");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo);

		JLabel lblIconMusic = new JLabel("");
		lblIconMusic.setIcon(new ImageIcon(VentanaMenuEstadisticas.class.getResource("/images/icones/music.png")));
		lblIconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		lblUsuarioHeader = new JLabel("Admin");
		lblUsuarioHeader.setIcon(new ImageIcon(VentanaMenuEstadisticas.class.getResource("/images/icones/profil.png")));
		lblUsuarioHeader.setHorizontalAlignment(SwingConstants.CENTER);
		lblUsuarioHeader.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblUsuarioHeader, BorderLayout.EAST);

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
		btnAtras.setIcon(new ImageIcon(VentanaMenuEstadisticas.class.getResource("/images/icones/iconAtras (1).png")));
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
		panelCards.setLayout(new GridLayout(4, 1, 20, 20));
		panelCards.setBorder(BorderFactory.createEmptyBorder(40, 120, 40, 120));

		//Top Musicos
		JPanel panelMusicos = new JPanel();
		panelMusicos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				VentanaEstadísticas ventana = new VentanaEstadísticas("Top Musicos Escuchados");
				ventana.setControlador(controlador);
				ventana.setVisible(true);
				dispose();
			}
			@Override
			public void mouseEntered(MouseEvent evento) {
				panelMusicos.setBackground(new Color(220, 245, 220));
			}
			@Override
			public void mouseExited(MouseEvent evento) {
				panelMusicos.setBackground(new Color(245, 255, 250));
			}
		});
		panelMusicos.setBackground(new Color(245, 255, 250));
		panelCards.add(panelMusicos);
		panelMusicos.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelMusicos.setLayout(new BorderLayout(0, 0));

		JLabel lblIconMusicos = new JLabel("");
		lblIconMusicos.setIcon(new ImageIcon(VentanaMenuEstadisticas.class.getResource("/images/icones/iconoMusic.png")));
		panelMusicos.add(lblIconMusicos, BorderLayout.WEST);

		JLabel lblTextMusicos = new JLabel("Top Musicos Escuchados");
		lblTextMusicos.setBackground(new Color(240, 255, 240));
		lblTextMusicos.setForeground(new Color(51, 153, 102));
		lblTextMusicos.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextMusicos.setHorizontalAlignment(SwingConstants.CENTER);
		panelMusicos.add(lblTextMusicos, BorderLayout.CENTER);

		JLabel lblArrow1 = new JLabel(">");
		lblArrow1.setForeground(new Color(51, 153, 51));
		lblArrow1.setFont(new Font("Arial", Font.BOLD, 18));
		panelMusicos.add(lblArrow1, BorderLayout.EAST);

		//Top Podcast
		JPanel panelPodcast = new JPanel();
		panelPodcast.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				VentanaEstadísticas ventana = new VentanaEstadísticas("Top Podcasts Escuchados");
				ventana.setControlador(controlador);
				ventana.setVisible(true);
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
		lblIconPodcast.setIcon(new ImageIcon(VentanaMenuEstadisticas.class.getResource("/images/icones/iconoPodcast.png")));
		panelPodcast.add(lblIconPodcast, BorderLayout.WEST);

		JLabel lblTextPodcast = new JLabel("Top Podcasts Escuchados");
		lblTextPodcast.setForeground(new Color(51, 153, 102));
		lblTextPodcast.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextPodcast.setHorizontalAlignment(SwingConstants.CENTER);
		panelPodcast.add(lblTextPodcast, BorderLayout.CENTER);

		JLabel lblArrow2 = new JLabel(">");
		lblArrow2.setForeground(new Color(51, 153, 51));
		lblArrow2.setFont(new Font("Arial", Font.BOLD, 18));
		panelPodcast.add(lblArrow2, BorderLayout.EAST);

		//Top Escuchados
		JPanel panelEscuchado = new JPanel();
		panelEscuchado.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				VentanaEstadísticas ventana = new VentanaEstadísticas("Top Canciones escuchadas");
				ventana.setControlador(controlador);
				ventana.setVisible(true);
				dispose();
			}
			@Override
			public void mouseEntered(MouseEvent evento) {
				panelEscuchado.setBackground(new Color(220, 245, 220));
			}
			@Override
			public void mouseExited(MouseEvent evento) {
				panelEscuchado.setBackground(new Color(245, 255, 250));
			}
		});
		panelEscuchado.setBackground(new Color(245, 255, 250));
		panelEscuchado.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelCards.add(panelEscuchado);
		panelEscuchado.setLayout(new BorderLayout(0, 0));

		JLabel lblIconEscuchado = new JLabel("");
		lblIconEscuchado.setIcon(new ImageIcon(VentanaMenuEstadisticas.class.getResource("/images/icones/TopPodcast.png")));
		panelEscuchado.add(lblIconEscuchado, BorderLayout.WEST);

		JLabel lblTextEscuchados = new JLabel("Top Canciones escuchadas");
		lblTextEscuchados.setForeground(new Color(51, 153, 102));
		lblTextEscuchados.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextEscuchados.setHorizontalAlignment(SwingConstants.CENTER);
		panelEscuchado.add(lblTextEscuchados, BorderLayout.CENTER);

		JLabel lblArrow3 = new JLabel(">");
		lblArrow3.setForeground(new Color(51, 153, 51));
		lblArrow3.setFont(new Font("Arial", Font.BOLD, 18));
		panelEscuchado.add(lblArrow3, BorderLayout.EAST);

		//Top Playlist
		JPanel panelPlaylist = new JPanel();
		panelPlaylist.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				VentanaEstadísticas ventana = new VentanaEstadísticas("Top Playlist");
				ventana.setControlador(controlador);
				ventana.setVisible(true);
				dispose();
			}
			@Override
			public void mouseEntered(MouseEvent evento) {
				panelPlaylist.setBackground(new Color(220, 245, 220));
			}
			@Override
			public void mouseExited(MouseEvent evento) {
				panelPlaylist.setBackground(new Color(245, 255, 250));
			}
		});
		panelPlaylist.setBackground(new Color(245, 255, 250));
		panelPlaylist.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelCards.add(panelPlaylist);
		panelPlaylist.setLayout(new BorderLayout(0, 0));

		JLabel lblIconPlaylist = new JLabel("");
		lblIconPlaylist.setIcon(new ImageIcon(VentanaMenuEstadisticas.class.getResource("/images/icones/iconoPlaylist.png")));
		panelPlaylist.add(lblIconPlaylist, BorderLayout.WEST);

		JLabel lblTextPlaylist = new JLabel("Top Playlist");
		lblTextPlaylist.setForeground(new Color(51, 153, 102));
		lblTextPlaylist.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextPlaylist.setHorizontalAlignment(SwingConstants.CENTER);
		panelPlaylist.add(lblTextPlaylist, BorderLayout.CENTER);

		JLabel lblArrow4 = new JLabel(">");
		lblArrow4.setForeground(new Color(51, 153, 51));
		lblArrow4.setFont(new Font("Arial", Font.BOLD, 18));
		panelPlaylist.add(lblArrow4, BorderLayout.EAST);
		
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
					+ "\nIdioma: "  + admin.getIdioma() + "\nTipo: ADMINISTRADOR";
			titulo = "Perfil de Administrador";
			tipo =JOptionPane.INFORMATION_MESSAGE;
		}
		JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
	}
}
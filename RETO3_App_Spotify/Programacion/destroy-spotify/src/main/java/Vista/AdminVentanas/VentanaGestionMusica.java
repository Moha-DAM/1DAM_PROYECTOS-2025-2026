package Vista.AdminVentanas;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import Controlador.Controlador;
import Modelo.POO.*;
import Vista.ClienteVentanas.VentanaMenu;

public class VentanaGestionMusica extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Controlador controlador;

	/**
	 * Constructor con Controlador. Se usa desde VentanaMenuAdmin para que las
	 * ventanas de CRUD compartan el mismo controlador.
	 *
	 * @param controlador controlador compartido
	 */
	public VentanaGestionMusica(Controlador controlador) {
		this();
		this.controlador = controlador;
	}

	/**
	 * Constructor por defecto. Inicializa y construye todos los componentes visuales.
	 */
	public VentanaGestionMusica() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaGestionMusica.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Gestion de Musica");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 850, 750);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

//CABECERA --------------------------------------------------------
		JPanel panelHeader = new JPanel();
		panelHeader.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel lblTitulo = new JLabel("GESTION DE MUSICA");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo);

		JLabel lblIconMusic = new JLabel("");
		lblIconMusic.setIcon(new ImageIcon(VentanaGestionMusica.class.getResource("/images/icones/music.png")));
		lblIconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		JLabel lblIconUser = new JLabel("Admin");
		lblIconUser.setIcon(new ImageIcon(VentanaGestionMusica.class.getResource("/images/icones/profil.png")));
		lblIconUser.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconUser, BorderLayout.EAST);

//FOOTER ------------------------------------------------------------------------------------------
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
		btnAtras.setIcon(new ImageIcon(VentanaGestionMusica.class.getResource("/images/icones/iconAtras (1).png")));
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

//CENTRO -----------------------------------------------------------------------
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

		//CRUD Musico
		JPanel panelMusico = new JPanel();
		panelMusico.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				VentanaCRUDMusico ventanaCRUDMusico = new VentanaCRUDMusico(controlador);
				ventanaCRUDMusico.setVisible(true);
				dispose();
			}
			@Override
			public void mouseEntered(MouseEvent evento) {
				panelMusico.setBackground(new Color(220, 245, 220));
			}
			@Override
			public void mouseExited(MouseEvent evento) {
				panelMusico.setBackground(new Color(245, 255, 250));
			}
		});
		panelMusico.setBackground(new Color(245, 255, 250));
		panelCards.add(panelMusico);
		panelMusico.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelMusico.setLayout(new BorderLayout(0, 0));

		JLabel lblIconMusico = new JLabel("");
		lblIconMusico.setIcon(new ImageIcon(VentanaGestionMusica.class.getResource("/images/icones/iconoMusic.png")));
		panelMusico.add(lblIconMusico, BorderLayout.WEST);

		JLabel lblTextMusico = new JLabel("Gestionar musicos");
		lblTextMusico.setBackground(new Color(240, 255, 240));
		lblTextMusico.setForeground(new Color(51, 153, 102));
		lblTextMusico.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextMusico.setHorizontalAlignment(SwingConstants.CENTER);
		panelMusico.add(lblTextMusico, BorderLayout.CENTER);

		JLabel lblArrow1 = new JLabel(">");
		lblArrow1.setForeground(new Color(51, 153, 51));
		lblArrow1.setFont(new Font("Arial", Font.BOLD, 18));
		panelMusico.add(lblArrow1, BorderLayout.EAST);

		//CRUD Album
		JPanel panelAlbum = new JPanel();
		panelAlbum.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				VentanaCRUDAlbum ventanaCRUDAlbum = new VentanaCRUDAlbum(controlador);
				ventanaCRUDAlbum.setVisible(true);
				dispose();
			}
			@Override
			public void mouseEntered(MouseEvent evento) {
				panelAlbum.setBackground(new Color(220, 245, 220));
			}
			@Override
			public void mouseExited(MouseEvent evento) {
				panelAlbum.setBackground(new Color(245, 255, 250));
			}
		});
		panelAlbum.setBackground(new Color(245, 255, 250));
		panelAlbum.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelCards.add(panelAlbum);
		panelAlbum.setLayout(new BorderLayout(0, 0));

		JLabel lblIconAlbum = new JLabel("");
		lblIconAlbum.setIcon(new ImageIcon(VentanaGestionMusica.class.getResource("/images/icones/iconoPlaylist.png")));
		panelAlbum.add(lblIconAlbum, BorderLayout.WEST);

		JLabel lblTextAlbum = new JLabel("Gestionar albumes");
		lblTextAlbum.setForeground(new Color(51, 153, 102));
		lblTextAlbum.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextAlbum.setHorizontalAlignment(SwingConstants.CENTER);
		panelAlbum.add(lblTextAlbum, BorderLayout.CENTER);

		JLabel lblArrow2 = new JLabel(">");
		lblArrow2.setForeground(new Color(51, 153, 51));
		lblArrow2.setFont(new Font("Arial", Font.BOLD, 18));
		panelAlbum.add(lblArrow2, BorderLayout.EAST);

		//CRUD Cancion
		JPanel panelCancion = new JPanel();
		panelCancion.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evento) {
				VentanaCRUDCancion ventanaCRUDCancion = new VentanaCRUDCancion(controlador);
				ventanaCRUDCancion.setVisible(true);
				dispose();
			}
			@Override
			public void mouseEntered(MouseEvent evento) {
				panelCancion.setBackground(new Color(220, 245, 220));
			}
			@Override
			public void mouseExited(MouseEvent evento) {
				panelCancion.setBackground(new Color(245, 255, 250));
			}
		});
		panelCancion.setBackground(new Color(245, 255, 250));
		panelCancion.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelCards.add(panelCancion);
		panelCancion.setLayout(new BorderLayout(0, 0));

		JLabel lblIconCancion = new JLabel();
		lblIconCancion.setIcon(new ImageIcon(VentanaGestionMusica.class.getResource("/images/icones/music.png")));
		panelCancion.add(lblIconCancion, BorderLayout.WEST);

		JLabel lblTextCancion = new JLabel("Gestionar canciones");
		lblTextCancion.setForeground(new Color(51, 153, 102));
		lblTextCancion.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextCancion.setHorizontalAlignment(SwingConstants.CENTER);
		panelCancion.add(lblTextCancion, BorderLayout.CENTER);

		JLabel lblArrow3 = new JLabel(">");
		lblArrow3.setForeground(new Color(51, 153, 51));
		lblArrow3.setFont(new Font("Arial", Font.BOLD, 18));
		panelCancion.add(lblArrow3, BorderLayout.EAST);	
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
package Vista.ClienteVentanas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import Controlador.Controlador;
import Modelo.POO.Usuario;

import java.awt.*;
import java.time.LocalDate;
import java.time.Period;

public class VentanaPerfil extends JFrame {

	private static final long serialVersionUID = 1L;

	private JPanel contentPane;
	private Controlador controlador;

	private JTextField txtNombre;
	private JTextField txtApellido;
	private JComboBox<String> comboIdioma;
	private JTextField txtUsername;
	private JPasswordField txtPassword;
	private JTextField txtFechaNacimiento;
	private JTextField txtEdad;
	private JTextField txtFechaRegistro;
	private JTextField txtTipo;

	private Usuario usuario;

	/**
	 * Constructor con Controlador. Inicializa y construye todos los componentes visuales del perfil.
	 *
	 * @param controlador controlador compartido
	 */
	public VentanaPerfil(Controlador controlador) {
		this.setControlador(controlador);
		this.usuario = controlador.getUsuarioActivo();

		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(
				VentanaMenu.class.getResource("/images/icones/profil.png")));
		setTitle("Perfil");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 800, 750);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

//CABECERA ---------------------------------------------------------------------
		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel lblIcon = new JLabel("");
		lblIcon.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		lblIcon.setHorizontalAlignment(SwingConstants.CENTER);
		lblIcon.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIcon, BorderLayout.WEST);

		JLabel lblTitulo = new JLabel("PERFIL DEL USUARIO");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblTitulo, BorderLayout.CENTER);

		String nombreUsuario = "Usuario";

		if (usuario != null) {
			nombreUsuario = usuario.getNombre();
		}

		JLabel lblUser = new JLabel(nombreUsuario);
		lblUser.setForeground(Color.WHITE);
		lblUser.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		lblUser.setHorizontalAlignment(SwingConstants.CENTER);
		lblUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblUser, BorderLayout.EAST);

//CENTRO ------------------------------------------------------------------------------------
		JPanel panelCentro = new JPanel();
		panelCentro.setBackground(new Color(240, 240, 240));
		panelCentro.setBorder(BorderFactory.createEmptyBorder(20, 80, 20, 80));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new GridLayout(9, 2, 10, 10));

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setFont(new Font("Arial", Font.BOLD, 13));
		lblNombre.setForeground(new Color(51, 153, 102));
		panelCentro.add(lblNombre);

		txtNombre = new JTextField();
		panelCentro.add(txtNombre);

		JLabel lblApellido = new JLabel("Apellido:");
		lblApellido.setFont(new Font("Arial", Font.BOLD, 13));
		lblApellido.setForeground(new Color(51, 153, 102));
		panelCentro.add(lblApellido);

		txtApellido = new JTextField();
		panelCentro.add(txtApellido);

		JLabel lblIdioma = new JLabel("Idioma:");
		lblIdioma.setFont(new Font("Arial", Font.BOLD, 13));
		lblIdioma.setForeground(new Color(51, 153, 102));
		panelCentro.add(lblIdioma);

		comboIdioma = new JComboBox<>(new String[]{"Español", "English", "Euskara"});
		panelCentro.add(comboIdioma);

		JLabel lblUsername = new JLabel("Username:");
		lblUsername.setFont(new Font("Arial", Font.BOLD, 13));
		lblUsername.setForeground(new Color(51, 153, 102));
		panelCentro.add(lblUsername);

		txtUsername = new JTextField();
		txtUsername.setEditable(false);
		panelCentro.add(txtUsername);

		JLabel lblPassword = new JLabel("Password:");
		lblPassword.setFont(new Font("Arial", Font.BOLD, 13));
		lblPassword.setForeground(new Color(51, 153, 102));
		panelCentro.add(lblPassword);

		txtPassword = new JPasswordField();
		panelCentro.add(txtPassword);

		JLabel lblFechaNacimiento = new JLabel("Fecha nacimiento:");
		lblFechaNacimiento.setFont(new Font("Arial", Font.BOLD, 13));
		lblFechaNacimiento.setForeground(new Color(51, 153, 102));
		panelCentro.add(lblFechaNacimiento);

		txtFechaNacimiento = new JTextField();
		txtFechaNacimiento.setEditable(false);
		panelCentro.add(txtFechaNacimiento);

		JLabel lblEdad = new JLabel("Edad:");
		lblEdad.setFont(new Font("Arial", Font.BOLD, 13));
		lblEdad.setForeground(new Color(51, 153, 102));
		panelCentro.add(lblEdad);

		txtEdad = new JTextField();
		txtEdad.setEditable(false);
		panelCentro.add(txtEdad);

		JLabel lblFechaRegistro = new JLabel("Fecha registro:");
		lblFechaRegistro.setFont(new Font("Arial", Font.BOLD, 13));
		lblFechaRegistro.setForeground(new Color(51, 153, 102));
		panelCentro.add(lblFechaRegistro);

		txtFechaRegistro = new JTextField();
		txtFechaRegistro.setEditable(false);
		panelCentro.add(txtFechaRegistro);

		JLabel lblTipo = new JLabel("Tipo:");
		lblTipo.setFont(new Font("Arial", Font.BOLD, 13));
		lblTipo.setForeground(new Color(51, 153, 102));
		panelCentro.add(lblTipo);

		txtTipo = new JTextField();
		txtTipo.setEditable(false);
		panelCentro.add(txtTipo);

//FOOTER --------------------------------------------------------------------------
		JPanel panelFooter = new JPanel();
		panelFooter.setBackground(new Color(153, 204, 153));
		panelFooter.setPreferredSize(new Dimension(0, 70));
		panelFooter.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
		panelFooter.setLayout(new BorderLayout(0, 0));
		contentPane.add(panelFooter, BorderLayout.SOUTH);

		JPanel panelLeft = new JPanel();
		panelLeft.setOpaque(false);
		panelLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
		panelFooter.add(panelLeft, BorderLayout.WEST);

		JButton btnAtras = new JButton("Atras");
		btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
		btnAtras.setForeground(new Color(51, 153, 0));
		btnAtras.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/iconAtras (1).png")));
		btnAtras.setPreferredSize(new Dimension(135, 35));
		panelLeft.add(btnAtras);

		JPanel panelRight = new JPanel();
		panelRight.setOpaque(false);
		panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));
		panelFooter.add(panelRight, BorderLayout.EAST);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setFont(new Font("Arial", Font.BOLD, 11));
		btnGuardar.setForeground(new Color(51, 153, 0));
		btnGuardar.setPreferredSize(new Dimension(135, 35));
		panelRight.add(btnGuardar);

		JButton btnPremium = new JButton("Comprar Premium");
		btnPremium.setFont(new Font("Arial", Font.BOLD, 11));
		btnPremium.setForeground(new Color(51, 153, 0));
		btnPremium.setPreferredSize(new Dimension(160, 35));
		panelRight.add(btnPremium);

//CARGAR DATOS
		if (usuario == null) {
			JOptionPane.showMessageDialog(this, "No hay usuario activo");
		} else {
			txtNombre.setText(usuario.getNombre());
			txtApellido.setText(usuario.getApellido());
			comboIdioma.setSelectedItem(usuario.getIdioma());
			txtUsername.setText(usuario.getUsername());
			txtPassword.setText(usuario.getPassword());
			txtFechaNacimiento.setText(String.valueOf(usuario.getFechaNacimiento()));
			int edad;
			if(usuario.getFechaNacimiento() != null) {
				edad = Period.between(usuario.getFechaNacimiento(), LocalDate.now()).getYears();
			} else {
				edad = 0;
			}
			txtEdad.setText(String.valueOf(edad));
			txtFechaRegistro.setText(String.valueOf(usuario.getFechaRegistro()));
			txtTipo.setText(String.valueOf(usuario.getTipo()));
		}

//Atras
		btnAtras.addActionListener(e -> {
			VentanaMenu ventanaMenu = new VentanaMenu(controlador);
			ventanaMenu.setVisible(true);
			dispose();
		});

		btnGuardar.addActionListener(e -> {
			if (usuario == null) {
				JOptionPane.showMessageDialog(this, "No hay usuario activo");
			} else {
				String nombre = txtNombre.getText().trim();
				String apellido = txtApellido.getText().trim();
				String idioma = (String) comboIdioma.getSelectedItem();
				String password = new String(txtPassword.getPassword()).trim();

				if(nombre.isEmpty() || apellido.isEmpty() || password.isEmpty()) {
					JOptionPane.showMessageDialog(this, "Rellena todos los campos editables");
				} else {
					usuario.setNombre(nombre);
					usuario.setApellido(apellido);
					usuario.setIdioma(idioma);
					usuario.setPassword(password);

					boolean ok = controlador.modificarUsuario(usuario);

					if (ok) {
						JOptionPane.showMessageDialog(this, "Perfil actualizado correctamente");
					} else {
						JOptionPane.showMessageDialog(this, "No se pudo actualizar el perfil");
					}
				}
			}
		});

		btnPremium.addActionListener(e -> {
			if (usuario == null) {
				JOptionPane.showMessageDialog(this, "No hay usuario activo");
			} else {
				int opcion = JOptionPane.showConfirmDialog(
						this,
						"¿Quieres activar Premium durante 1 año?",
						"Comprar Premium",
						JOptionPane.YES_NO_OPTION
				);

				if (opcion == JOptionPane.YES_OPTION) {
					LocalDate fechaRenovacion = LocalDate.now().plusYears(1);

					boolean ok = controlador.activarPremium(usuario.getIdUsuario(), fechaRenovacion);

					if (ok) {
						JOptionPane.showMessageDialog(this, "Premium activado hasta: " + fechaRenovacion);
						VentanaPerfil ventanaPerfil = new VentanaPerfil(controlador);
						ventanaPerfil.setVisible(true);
						dispose();
					} else {
						JOptionPane.showMessageDialog(this, "No se pudo activar Premium");
					}
				}
			}
		});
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
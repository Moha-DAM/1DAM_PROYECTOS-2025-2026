package Vista.ClienteVentanas;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import Controlador.Controlador;
import Modelo.POO.excepciones.RegistroInvalidoException;
import Modelo.UTILS.IdiomaManager;
import Vista.VentanaLogin;

public class VentanaRegistro extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Controlador controlador;

	private JTextField txtNombre;
	private JTextField txtApellido;
	private JTextField txtUsuario;
	private JPasswordField txtPassword;
	private JPasswordField txtConfirmar;
	private JTextField txtFechaNacimiento;
	private JTextField txtFechaRegistro;
	private JTextField txtFechaPremium;
	private JTextField txtTipoCuenta;
	private JComboBox<String> cmbIdioma;

	private JButton btnAtras;
	private JButton btnGuardar;
	private JButton btnComprarPremium;

	private JLabel lblTitulo;
	private JLabel lblNombre;
	private JLabel lblApellido;
	private JLabel lblUsuario;
	private JLabel lblPassword;
	private JLabel lblConfirmar;
	private JLabel lblFechaNacimiento;
	private JLabel lblFechaRegistro;
	private JLabel lblPremium;
	private JLabel lblIdioma;
	private JLabel lblTipo;

	private boolean premiumComprado = false;

	/**
	 * Constructor con Controlador. Inicializa y construye todos los componentes visuales del formulario de registro.
	 *
	 * @param controlador controlador compartido
	 */
	public VentanaRegistro(Controlador controlador) {
		this.controlador = controlador;

		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaRegistro.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Registro de Usuario");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 800, 720);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		// CABECERA ---------------------------------------------------------------------
		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		panelHeader.setLayout(new BorderLayout(0, 0));
		contentPane.add(panelHeader, BorderLayout.NORTH);

		lblTitulo = new JLabel("REGISTRO DE USUARIO");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo, BorderLayout.CENTER);

		JLabel lblIconMusic = new JLabel("");
		lblIconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		try{
			lblIconMusic.setIcon(new ImageIcon(VentanaRegistro.class.getResource("/images/icones/music.png")));
		}catch(Exception e){
			lblIconMusic.setText("");
		}
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		JLabel lblIconUser = new JLabel("");
		lblIconUser.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		try{
			lblIconUser.setIcon(new ImageIcon(VentanaRegistro.class.getResource("/images/icones/profil.png")));
		}catch(Exception e){
			lblIconUser.setText("");
		}
		panelHeader.add(lblIconUser, BorderLayout.EAST);

		// FOOTER --------------------------------------------------------------------------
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

		//Atras
		btnAtras = new JButton("Atras");
		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				volverLogin();
			}
		});
		btnAtras.setFont(new Font("Arial", Font.BOLD, 12));
		btnAtras.setForeground(new Color(51, 153, 0));
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		try{
			btnAtras.setIcon(new ImageIcon(VentanaRegistro.class.getResource("/images/icones/iconAtras (1).png")));
		}catch(Exception e){

		}
		panelLeft.add(btnAtras);

		JPanel panelRight = new JPanel();
		panelRight.setOpaque(false);
		panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));
		panelFooter.add(panelRight, BorderLayout.EAST);

		//Botones
		btnComprarPremium = new JButton("Comprar Premium");
		btnComprarPremium.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				premiumComprado = true;
				txtTipoCuenta.setText("PREMIUM");
				txtFechaPremium.setText(LocalDate.now().plusYears(1).toString());
			}
		});
		btnComprarPremium.setFont(new Font("Arial", Font.BOLD, 12));
		btnComprarPremium.setForeground(new Color(51, 153, 0));
		btnComprarPremium.setPreferredSize(new Dimension(165, 35));
		panelRight.add(btnComprarPremium);

		btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				doGuardar();
			}
		});
		btnGuardar.setFont(new Font("Arial", Font.BOLD, 12));
		btnGuardar.setForeground(new Color(51, 153, 0));
		btnGuardar.setPreferredSize(new Dimension(135, 35));
		panelRight.add(btnGuardar);

		// CENTRO ------------------------------------------------------------------------------------
		JPanel panelCentro = new JPanel();
		panelCentro.setBackground(new Color(240, 255, 240));
		panelCentro.setBorder(new EmptyBorder(25, 80, 25, 80));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

		JPanel panelFormulario = new JPanel();
		panelFormulario.setBackground(new Color(240, 240, 240));
		panelFormulario.setBorder(BorderFactory.createEmptyBorder(25, 70, 25, 70));
		panelFormulario.setLayout(new GridLayout(10, 1, 8, 8));
		panelCentro.add(panelFormulario, BorderLayout.CENTER);

		Dimension labelDimension = new Dimension(190, 0);
		Dimension campoDimension = new Dimension(250, 35);

		// Nombre
		JPanel panelNombre = new JPanel();
		panelNombre.setOpaque(false);
		panelNombre.setLayout(new BorderLayout(0, 0));
		panelFormulario.add(panelNombre);

		lblNombre = new JLabel("Nombre:");
		lblNombre.setForeground(new Color(51, 153, 102));
		lblNombre.setFont(new Font("Arial", Font.BOLD, 14));
		lblNombre.setPreferredSize(labelDimension);
		panelNombre.add(lblNombre, BorderLayout.WEST);

		txtNombre = new JTextField();
		txtNombre.setPreferredSize(campoDimension);
		txtNombre.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelNombre.add(txtNombre, BorderLayout.CENTER);

		// Apellido
		JPanel panelApellido = new JPanel();
		panelApellido.setOpaque(false);
		panelApellido.setLayout(new BorderLayout(0, 0));
		panelFormulario.add(panelApellido);

		lblApellido = new JLabel("Apellido:");
		lblApellido.setForeground(new Color(51, 153, 102));
		lblApellido.setFont(new Font("Arial", Font.BOLD, 14));
		lblApellido.setPreferredSize(labelDimension);
		panelApellido.add(lblApellido, BorderLayout.WEST);

		txtApellido = new JTextField();
		txtApellido.setPreferredSize(campoDimension);
		txtApellido.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelApellido.add(txtApellido, BorderLayout.CENTER);

		// Usuario
		JPanel panelUsuario = new JPanel();
		panelUsuario.setOpaque(false);
		panelUsuario.setLayout(new BorderLayout(0, 0));
		panelFormulario.add(panelUsuario);

		lblUsuario = new JLabel("Usuario:");
		lblUsuario.setForeground(new Color(51, 153, 102));
		lblUsuario.setFont(new Font("Arial", Font.BOLD, 14));
		lblUsuario.setPreferredSize(labelDimension);
		panelUsuario.add(lblUsuario, BorderLayout.WEST);

		txtUsuario = new JTextField();
		txtUsuario.setPreferredSize(campoDimension);
		txtUsuario.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelUsuario.add(txtUsuario, BorderLayout.CENTER);

		// Password
		JPanel panelPassword = new JPanel();
		panelPassword.setOpaque(false);
		panelPassword.setLayout(new BorderLayout(0, 0));
		panelFormulario.add(panelPassword);

		lblPassword = new JLabel("Contrasena:");
		lblPassword.setForeground(new Color(51, 153, 102));
		lblPassword.setFont(new Font("Arial", Font.BOLD, 14));
		lblPassword.setPreferredSize(labelDimension);
		panelPassword.add(lblPassword, BorderLayout.WEST);

		txtPassword = new JPasswordField();
		txtPassword.setPreferredSize(campoDimension);
		txtPassword.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelPassword.add(txtPassword, BorderLayout.CENTER);

		// Confirmar
		JPanel panelConfirmar = new JPanel();
		panelConfirmar.setOpaque(false);
		panelConfirmar.setLayout(new BorderLayout(0, 0));
		panelFormulario.add(panelConfirmar);

		lblConfirmar = new JLabel("Confirmar:");
		lblConfirmar.setForeground(new Color(51, 153, 102));
		lblConfirmar.setFont(new Font("Arial", Font.BOLD, 14));
		lblConfirmar.setPreferredSize(labelDimension);
		panelConfirmar.add(lblConfirmar, BorderLayout.WEST);

		txtConfirmar = new JPasswordField();
		txtConfirmar.setPreferredSize(campoDimension);
		txtConfirmar.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelConfirmar.add(txtConfirmar, BorderLayout.CENTER);

		// Fecha nacimiento
		JPanel panelFechaNacimiento = new JPanel();
		panelFechaNacimiento.setOpaque(false);
		panelFechaNacimiento.setLayout(new BorderLayout(0, 0));
		panelFormulario.add(panelFechaNacimiento);

		lblFechaNacimiento = new JLabel("Fecha nacimiento:");
		lblFechaNacimiento.setForeground(new Color(51, 153, 102));
		lblFechaNacimiento.setFont(new Font("Arial", Font.BOLD, 14));
		lblFechaNacimiento.setPreferredSize(labelDimension);
		panelFechaNacimiento.add(lblFechaNacimiento, BorderLayout.WEST);

		txtFechaNacimiento = new JTextField();
		txtFechaNacimiento.setToolTipText("yyyy-mm-dd");
		txtFechaNacimiento.setPreferredSize(campoDimension);
		txtFechaNacimiento.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelFechaNacimiento.add(txtFechaNacimiento, BorderLayout.CENTER);

		// Fecha registro
		JPanel panelFechaRegistro = new JPanel();
		panelFechaRegistro.setOpaque(false);
		panelFechaRegistro.setLayout(new BorderLayout(0, 0));
		panelFormulario.add(panelFechaRegistro);

		lblFechaRegistro = new JLabel("Fecha registro:");
		lblFechaRegistro.setForeground(new Color(51, 153, 102));
		lblFechaRegistro.setFont(new Font("Arial", Font.BOLD, 14));
		lblFechaRegistro.setPreferredSize(labelDimension);
		panelFechaRegistro.add(lblFechaRegistro, BorderLayout.WEST);

		txtFechaRegistro = new JTextField();
		txtFechaRegistro.setText(LocalDate.now().toString());
		txtFechaRegistro.setEditable(false);
		txtFechaRegistro.setBackground(new Color(220, 220, 220));
		txtFechaRegistro.setForeground(Color.GRAY);
		txtFechaRegistro.setPreferredSize(campoDimension);
		txtFechaRegistro.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelFechaRegistro.add(txtFechaRegistro, BorderLayout.CENTER);

		// Premium hasta
		JPanel panelPremium = new JPanel();
		panelPremium.setOpaque(false);
		panelPremium.setLayout(new BorderLayout(0, 0));
		panelFormulario.add(panelPremium);

		lblPremium = new JLabel("Premium hasta:");
		lblPremium.setForeground(new Color(51, 153, 102));
		lblPremium.setFont(new Font("Arial", Font.BOLD, 14));
		lblPremium.setPreferredSize(labelDimension);
		panelPremium.add(lblPremium, BorderLayout.WEST);

		txtFechaPremium = new JTextField();
		txtFechaPremium.setEditable(false);
		txtFechaPremium.setBackground(new Color(220, 220, 220));
		txtFechaPremium.setForeground(Color.GRAY);
		txtFechaPremium.setPreferredSize(campoDimension);
		txtFechaPremium.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelPremium.add(txtFechaPremium, BorderLayout.CENTER);

		// Idioma
		JPanel panelIdioma = new JPanel();
		panelIdioma.setOpaque(false);
		panelIdioma.setLayout(new BorderLayout(0, 0));
		panelFormulario.add(panelIdioma);

		lblIdioma = new JLabel("Idioma:");
		lblIdioma.setForeground(new Color(51, 153, 102));
		lblIdioma.setFont(new Font("Arial", Font.BOLD, 14));
		lblIdioma.setPreferredSize(labelDimension);
		panelIdioma.add(lblIdioma, BorderLayout.WEST);

		cmbIdioma = new JComboBox<String>(new String[] {"Euskara", "Español", "English"});
		cmbIdioma.setPreferredSize(campoDimension);
		cmbIdioma.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelIdioma.add(cmbIdioma, BorderLayout.CENTER);

		cmbIdioma.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String idioma = (String)cmbIdioma.getSelectedItem();
				IdiomaManager.cambiarIdioma(idioma);
				aplicarIdioma();
			}
		});

		// Tipo cuenta
		JPanel panelTipo = new JPanel();
		panelTipo.setOpaque(false);
		panelTipo.setLayout(new BorderLayout(0, 0));
		panelFormulario.add(panelTipo);

		lblTipo = new JLabel("Tipo cuenta:");
		lblTipo.setForeground(new Color(51, 153, 102));
		lblTipo.setFont(new Font("Arial", Font.BOLD, 14));
		lblTipo.setPreferredSize(labelDimension);
		panelTipo.add(lblTipo, BorderLayout.WEST);

		txtTipoCuenta = new JTextField();
		txtTipoCuenta.setText("FREE");
		txtTipoCuenta.setEditable(false);
		txtTipoCuenta.setBackground(new Color(220, 220, 220));
		txtTipoCuenta.setForeground(Color.GRAY);
		txtTipoCuenta.setPreferredSize(campoDimension);
		txtTipoCuenta.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelTipo.add(txtTipoCuenta, BorderLayout.CENTER);

		aplicarIdioma();
	}

	/**
	 * Recoge los datos del formulario, los valida y registra al usuario en el sistema.
	 * Muestra mensajes de error si algun campo es invalido o las contrasenas no coinciden.
	 */
	private void doGuardar() {
		String nombre = txtNombre.getText().trim();
		String apellido = txtApellido.getText().trim();
		String usuario = txtUsuario.getText().trim();
		String password = new String(txtPassword.getPassword());
		String confirmar = new String(txtConfirmar.getPassword());
		String fechaNacimientoTexto = txtFechaNacimiento.getText().trim();
		String idioma = (String)cmbIdioma.getSelectedItem();

		boolean correcto = true;
		LocalDate fechaNacimiento = null;
		LocalDate fechaPremium = null;

		if(nombre.isEmpty() || apellido.isEmpty() || usuario.isEmpty() || password.isEmpty()|| confirmar.isEmpty() || fechaNacimientoTexto.isEmpty()){
			JOptionPane.showMessageDialog(this, IdiomaManager.getTexto("mensaje.campos"),IdiomaManager.getTexto("mensaje.error"), JOptionPane.ERROR_MESSAGE);
			correcto = false;
		}

		if(correcto && !password.equals(confirmar)){
			JOptionPane.showMessageDialog(this, IdiomaManager.getTexto("mensaje.password"),IdiomaManager.getTexto("mensaje.error"), JOptionPane.ERROR_MESSAGE);
			correcto = false;
		}

		if(correcto){
			try{
				fechaNacimiento = LocalDate.parse(fechaNacimientoTexto);
			}catch(Exception e){
				JOptionPane.showMessageDialog(this, IdiomaManager.getTexto("mensaje.fechaNacimiento"),IdiomaManager.getTexto("mensaje.error"), JOptionPane.ERROR_MESSAGE);
				correcto = false;
			}
		}

		if(correcto && premiumComprado){
			try{
				fechaPremium = LocalDate.parse(txtFechaPremium.getText().trim());
			}catch(Exception e){
				JOptionPane.showMessageDialog(this, IdiomaManager.getTexto("mensaje.fechaPremium"),IdiomaManager.getTexto("mensaje.error"), JOptionPane.ERROR_MESSAGE);
				correcto = false;
			}
		}

		if(correcto){
			try{
				if(premiumComprado){
					controlador.registrarPremium(nombre, apellido, idioma, usuario, password, fechaNacimiento, fechaPremium);
				}else{
					controlador.registrarFree(nombre, apellido, idioma, usuario, password, fechaNacimiento);
				}

				JOptionPane.showMessageDialog(this, IdiomaManager.getTexto("mensaje.registroOk"),IdiomaManager.getTexto("mensaje.registro"), JOptionPane.INFORMATION_MESSAGE);
				volverLogin();

			}catch(RegistroInvalidoException ex){
				JOptionPane.showMessageDialog(this, ex.getMessage(),IdiomaManager.getTexto("mensaje.errorRegistro"), JOptionPane.ERROR_MESSAGE);
			}catch(Exception ex){
				JOptionPane.showMessageDialog(this, "Error inesperado: " + ex.getMessage(),IdiomaManager.getTexto("mensaje.error"), JOptionPane.ERROR_MESSAGE);
			}
		}
	}

	/**
	 * Aplica los textos del idioma seleccionado a todos los componentes de la ventana.
	 */
	private void aplicarIdioma() {
		lblTitulo.setText(IdiomaManager.getTexto("registro.titulo"));
		lblNombre.setText(IdiomaManager.getTexto("registro.nombre"));
		lblApellido.setText(IdiomaManager.getTexto("registro.apellido"));
		lblUsuario.setText(IdiomaManager.getTexto("registro.usuario"));
		lblPassword.setText(IdiomaManager.getTexto("registro.password"));
		lblConfirmar.setText(IdiomaManager.getTexto("registro.confirmar"));
		lblFechaNacimiento.setText(IdiomaManager.getTexto("registro.fechaNacimiento"));
		lblFechaRegistro.setText(IdiomaManager.getTexto("registro.fechaRegistro"));
		lblPremium.setText(IdiomaManager.getTexto("registro.premium"));
		lblIdioma.setText(IdiomaManager.getTexto("registro.idioma"));
		lblTipo.setText(IdiomaManager.getTexto("registro.tipo"));

		btnAtras.setText(IdiomaManager.getTexto("boton.atras"));
		btnGuardar.setText(IdiomaManager.getTexto("boton.guardar"));
		btnComprarPremium.setText(IdiomaManager.getTexto("boton.comprarPremium"));

		setTitle(IdiomaManager.getTexto("registro.titulo"));
	}

	/**
	 * Cierra la ventana actual y vuelve a la pantalla de login.
	 */
	private void volverLogin() {
		VentanaLogin ventanaLogin = new VentanaLogin(controlador);
		ventanaLogin.setVisible(true);
		dispose();
	}

	/**
	 * Devuelve el controlador asociado a esta ventana.
	 *
	 * @return controlador compartido
	 */
	public Controlador getControlador() {
		return controlador;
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

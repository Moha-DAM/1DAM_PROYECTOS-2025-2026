package Vista.AdminVentanas;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.util.ArrayList;
import Controlador.Controlador;
import Modelo.POO.*;
import Vista.ClienteVentanas.VentanaMenu;

public class VentanaCRUDPodcaster extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtId;
	private JTextField txtNombre ;
	private JTextField txtGenero;
	private JTextField txtImagen;
	private JTextArea  txtDescripcion;
	private JTextField txtAnioInicio;
	private JList<String > listaPodcasters ;
	private DefaultListModel< String> modeloLista;
	private JButton btnNuevo;
	private JButton btnModificar;
	private JButton btnEliminar;
	private JButton btnLimpiar ;
	private JButton btnAtras ;
	private Controlador controlador ;
	private ArrayList<Podcaster > podcastersCargados = new ArrayList<>();

	
	/**
	 * Constructor con Controlador. Carga podcasters al abrir.
	 *
	 * @param controlador controlador compartido
	 */
	public VentanaCRUDPodcaster(Controlador controlador) {
		this();
		this.controlador = controlador;
		cargarPodcasters();
		configurarEventosCRUD();
	}

	/**
	 * Constructor por defecto. Inicializa y construye todos los componentes visuales.
	 */
	public VentanaCRUDPodcaster() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		
			try{
				setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaCRUDPodcaster.class.getResource("/images/icones/iconoMusic.png")));
			}catch(Exception e) {
			}
		
		setTitle("CRUD Podcasters");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 850, 750);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

//CABECERA ----------------------------------------------------------------------
		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel lblTitulo = new JLabel("GESTION DE PODCASTERS");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo, BorderLayout.CENTER);

		JLabel lblIconMusic = new JLabel("");
			try{
				lblIconMusic.setIcon(new ImageIcon(
						VentanaCRUDPodcaster.class.getResource("/images/icones/music.png")));
			} catch (Exception e) {
			}
			lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
			panelHeader.add(lblIconMusic, BorderLayout.WEST);
	
			JLabel lblIconUser = new JLabel("Admin");
			try {
				lblIconUser.setIcon(new ImageIcon(
						VentanaCRUDPodcaster.class.getResource("/images/icones/profil.png")));
			}catch(Exception e) {
			}
		lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconUser, BorderLayout.EAST);

		JPanel panelSur = new JPanel(new BorderLayout(0, 0));

		//BOTONES
		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
		panelBotones.setBackground(new Color(204, 229, 204));
		panelBotones.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(51, 153, 102)));
		panelBotones.setPreferredSize(new Dimension(0, 55));

		btnNuevo = new JButton("Nuevo");
		btnNuevo.setPreferredSize(new Dimension(105, 35));
		btnNuevo.setFont(new Font("Arial", Font.BOLD, 12));
		btnNuevo.setForeground(new Color(51, 153, 0));
		panelBotones.add(btnNuevo);

		btnModificar = new JButton("Modificar");
		btnModificar.setPreferredSize(new Dimension(105, 35));
		btnModificar.setFont(new Font("Arial", Font.BOLD, 12));
		btnModificar.setForeground(new Color(51, 153, 0));
		panelBotones.add(btnModificar);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.setForeground(new Color(51, 153, 0));
		btnEliminar.setFont(new Font("Arial", Font.BOLD, 12));
		btnEliminar.setPreferredSize(new Dimension(105, 35));
		panelBotones.add(btnEliminar);

		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setPreferredSize(new Dimension(105, 35));
		btnLimpiar.setFont(new Font("Arial", Font.BOLD, 12));
		btnLimpiar.setForeground(new Color(51, 153, 0));
		panelBotones.add(btnLimpiar);

//FOOTER --------------------------------------------------------------------------------------------------
		JPanel panelFooter = new JPanel();
		panelFooter.setBackground(new Color(153, 204, 153));
		panelFooter.setPreferredSize(new Dimension(0, 70));
		panelFooter.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
		panelFooter.setLayout(new BorderLayout(0, 0));

		//Atras
		JPanel panelFooterLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
		panelFooterLeft.setOpaque(false);
		panelFooter.add(panelFooterLeft, BorderLayout.WEST);

		btnAtras = new JButton("Atras");
		btnAtras.setFont(new Font("Arial", Font.BOLD, 12));
		btnAtras.setForeground(new Color(51, 153, 0));
			try{
				btnAtras.setIcon(new ImageIcon(
						VentanaCRUDPodcaster.class.getResource("/images/icones/iconAtras (1).png")));
			}catch (Exception e) {
			}
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelFooterLeft.add(btnAtras);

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

		panelSur.add(panelBotones, BorderLayout.NORTH);
		panelSur.add(panelFooter, BorderLayout.SOUTH);
		contentPane.add(panelSur, BorderLayout.SOUTH);

//CENTRO -------------------------------------------------------------------------------
		JPanel panelCentro = new JPanel(new BorderLayout(0, 0));
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);

		//Formulario
		JPanel panelFormulario = new JPanel();
		panelFormulario.setBackground(new Color(240, 240, 240));
		panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
		panelFormulario.setPreferredSize(new Dimension(500, 0));
		panelFormulario.setLayout(new GridLayout(6, 1, 8, 8));
		panelCentro.add(panelFormulario, BorderLayout.CENTER);

		//ID
		JPanel panelID = new JPanel(new BorderLayout(0, 0));
		panelID.setOpaque(false);
		panelFormulario.add(panelID);

		JLabel lblID = new JLabel("ID:");
		lblID.setPreferredSize(new Dimension(150, 0));
		lblID.setForeground(new Color(51, 153, 102));
		lblID.setFont(new Font("Arial", Font.BOLD, 14));
		panelID.add(lblID, BorderLayout.WEST);

		txtId = new JTextField();
		txtId.setFont(new Font("Arial", Font.PLAIN, 13));
		txtId.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		txtId.setEditable(false);
		txtId.setBackground(new Color(220, 220, 220));
		txtId.setForeground(Color.GRAY);
		txtId.setPreferredSize(new Dimension(220, 30));
		panelID.add(txtId, BorderLayout.CENTER);

		//Nombre
		JPanel panelNombre = new JPanel(new BorderLayout(0, 0));
		panelNombre.setOpaque(false);
		panelFormulario.add(panelNombre);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setPreferredSize(new Dimension(150, 0));
		lblNombre.setForeground(new Color(51, 153, 102));
		lblNombre.setFont(new Font("Arial", Font.BOLD, 14));
		panelNombre.add(lblNombre, BorderLayout.WEST);

		txtNombre = new JTextField();
		txtNombre.setFont(new Font("Arial", Font.PLAIN, 13));
		txtNombre.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		txtNombre.setPreferredSize(new Dimension(220, 30));
		panelNombre.add(txtNombre, BorderLayout.CENTER);

		//Genero
		JPanel panelGenero = new JPanel(new BorderLayout(0, 0));
		panelGenero.setOpaque(false);
		panelFormulario.add(panelGenero);

		JLabel lblGenero = new JLabel("Genero:");
		lblGenero.setPreferredSize(new Dimension(150, 0));
		lblGenero.setForeground(new Color(51, 153, 102));
		lblGenero.setFont(new Font("Arial", Font.BOLD, 14));
		panelGenero.add(lblGenero, BorderLayout.WEST);

		txtGenero = new JTextField();
		txtGenero.setFont(new Font("Arial", Font.PLAIN, 13));
		txtGenero.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		txtGenero.setPreferredSize(new Dimension(220, 30));
		panelGenero.add(txtGenero, BorderLayout.CENTER);

		//Imagen
		JPanel panelImg = new JPanel(new BorderLayout(0, 0));
		panelImg.setOpaque(false);
		panelFormulario.add(panelImg);

		JLabel lblImagen = new JLabel("Imagen:");
		lblImagen.setPreferredSize(new Dimension(150, 0));
		lblImagen.setForeground(new Color(51, 153, 102));
		lblImagen.setFont(new Font("Arial", Font.BOLD, 14));
		panelImg.add(lblImagen, BorderLayout.WEST);

		txtImagen = new JTextField();
		txtImagen.setFont(new Font("Arial", Font.PLAIN, 13));
		txtImagen.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		txtImagen.setPreferredSize(new Dimension(220, 30));
		panelImg.add(txtImagen, BorderLayout.CENTER);

		//Año inicio
		JPanel panelAnio = new JPanel(new BorderLayout(0, 0));
		panelAnio.setOpaque(false);
		panelFormulario.add(panelAnio);

		JLabel lblAnio = new JLabel("Año inicio:");
		lblAnio.setPreferredSize(new Dimension(150, 0));
		lblAnio.setForeground(new Color(51, 153, 102));
		lblAnio.setFont(new Font("Arial", Font.BOLD, 14));
		panelAnio.add(lblAnio, BorderLayout.WEST);

		txtAnioInicio = new JTextField();
		txtAnioInicio.setFont(new Font("Arial", Font.PLAIN, 13));
		txtAnioInicio.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		txtAnioInicio.setPreferredSize(new Dimension(220, 30));
		panelAnio.add(txtAnioInicio, BorderLayout.CENTER);

		//Descripcion
		JPanel panelDesc = new JPanel(new BorderLayout(0, 0));
		panelDesc.setOpaque(false);

		JLabel lblDesc = new JLabel("Descripcion:");
		lblDesc.setPreferredSize(new Dimension(150, 0));
		lblDesc.setForeground(new Color(51, 153, 102));
		lblDesc.setFont(new Font("Arial", Font.BOLD, 14));
		panelDesc.add(lblDesc, BorderLayout.WEST);

		txtDescripcion = new JTextArea(3, 20);
		txtDescripcion.setFont(new Font("Arial", Font.PLAIN, 13));
		txtDescripcion.setLineWrap(true);
		txtDescripcion.setWrapStyleWord(true);
		txtDescripcion.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelDesc.add(new JScrollPane(txtDescripcion), BorderLayout.CENTER);
		panelFormulario.add(panelDesc);

		//Lista de podcasters
		JPanel panelListaWrap = new JPanel(new BorderLayout(0, 0));
		panelListaWrap.setBackground(new Color(245, 255, 250));
		panelListaWrap.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 25));
		panelListaWrap.setPreferredSize(new Dimension(280, 0));
		panelCentro.add(panelListaWrap, BorderLayout.EAST);

		JLabel lblListaTitulo = new JLabel("Podcasters");
		lblListaTitulo.setForeground(new Color(51, 153, 102));
		lblListaTitulo.setFont(new Font("Arial", Font.BOLD, 15));
		lblListaTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblListaTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
		panelListaWrap.add(lblListaTitulo, BorderLayout.NORTH);

		modeloLista = new DefaultListModel<>();
		listaPodcasters = new JList<>(modeloLista);
		listaPodcasters.setFont(new Font("Arial", Font.PLAIN, 13));
		listaPodcasters.setBackground(new Color(240, 255, 240));
		listaPodcasters.setForeground(new Color(0, 102, 0));
		listaPodcasters.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		panelListaWrap.add(new JScrollPane(listaPodcasters), BorderLayout.CENTER);

		configurarEventos();
	}

	/**
	 * Configura los eventos basicos de la ventana (btnAtras y btnLimpiar).
	 */
	private void configurarEventos() {
		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VentanaGestionPodcast ventanaGestionPodcast = new VentanaGestionPodcast(controlador);
				ventanaGestionPodcast.setVisible(true);
				dispose();
			}
		});
		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limpiarFormulario();
			}
		});
	}

	/**
	 * Vacia el formulario y deselecciona la lista.
	 */
	private void limpiarFormulario() {
		txtId.setText("");
		txtNombre.setText("");
		txtGenero.setText("");
		txtImagen.setText("");
		txtAnioInicio.setText("");
		txtDescripcion.setText("");
		listaPodcasters.clearSelection();
	}

	/**
	 * Carga la lista de podcasters desde la base de datos y la muestra en la JList.
	 */
	private void cargarPodcasters() {
		
		if(controlador != null){
			modeloLista.clear();
			podcastersCargados.clear();

			ArrayList<Podcaster> lstPodcasters = controlador.getPodcasters();

			if(lstPodcasters != null){
				for(Podcaster podcaster : lstPodcasters){
					podcastersCargados.add(podcaster);
					modeloLista.addElement(podcaster.getIdArtista() + " - " + podcaster.getNombre());
				}
			}
		}
	}

	/**
	 * Conecta los listeners del CRUD (lista, nuevo, modificar, eliminar).
	 */
	private void configurarEventosCRUD() {
		listaPodcasters.addListSelectionListener(new ListSelectionListener() {
			@Override
			public void valueChanged(ListSelectionEvent e) {
				
				if(!e.getValueIsAdjusting()){
					int indice = listaPodcasters.getSelectedIndex();

					if(indice >= 0 && indice < podcastersCargados.size()){
						Podcaster podcaster = podcastersCargados.get(indice);
						txtId.setText(String.valueOf(podcaster.getIdArtista()));
						txtNombre.setText(safe(podcaster.getNombre()));
						txtGenero.setText(safe(podcaster.getGenero())) ;
						txtImagen.setText(safe(podcaster.getImagen()));
						if(podcaster.getAnioInicio() > 0){
							txtAnioInicio.setText(String.valueOf(podcaster.getAnioInicio()));
						}else{
							txtAnioInicio.setText("");
						}
						txtDescripcion.setText(safe(podcaster.getDescripcion())) ;
					}
				}
			}
		});

		//Boton Nuevo
		btnNuevo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(validarFormulario()){
					Podcaster podcaster = new Podcaster();
					rellenarPodcaster(podcaster);
					boolean podcasterCreado = controlador.crearPodcaster(podcaster);

					if(podcasterCreado){
						JOptionPane.showMessageDialog(null, "Podcaster creado correctamente") ;
						cargarPodcasters();
						limpiarFormulario();
					}else{
						JOptionPane.showMessageDialog(null, "Error al crear el podcaster", "Error",
								JOptionPane.ERROR_MESSAGE);
					}
				}
			}
		});

		//Boton Modificar
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(txtId.getText().trim().isEmpty()){
					JOptionPane.showMessageDialog(null, "Selecciona un podcaster", "Aviso",
							JOptionPane.WARNING_MESSAGE);
				}else{
					if(validarFormulario()){
						try {
							Podcaster podcaster = new Podcaster();
							podcaster.setIdArtista(Integer.parseInt(txtId.getText().trim()));
							rellenarPodcaster(podcaster);
							boolean podcasterModificado = controlador.modificarPodcaster(podcaster);

							if(podcasterModificado){
								JOptionPane.showMessageDialog(null, "Podcaster modificado correctamente");
								cargarPodcasters();
								limpiarFormulario();
							}else{
								JOptionPane.showMessageDialog(null, "Error al modificar el podcaster", "Error",
										JOptionPane.ERROR_MESSAGE);
							}
						} catch(NumberFormatException ex){
							JOptionPane.showMessageDialog(null, "ID invalido", "Error", JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			}
		});

		//Boton Eliminar
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(txtId.getText().trim().isEmpty()){
					JOptionPane.showMessageDialog(null, "Selecciona un podcaster", "Aviso",JOptionPane.WARNING_MESSAGE);
				}else{
					int opcion = JOptionPane.showConfirmDialog(null,"¿Borrar este podcaster? Tambien se borraran sus podcasts", "Confirmar",
							JOptionPane.YES_NO_OPTION);

					if(opcion == JOptionPane.YES_OPTION){
						try {
							int id = Integer.parseInt(txtId.getText().trim());
							boolean podcasterBorrado = controlador.borrarPodcaster(id);

							if(podcasterBorrado){
								JOptionPane.showMessageDialog(null, "Podcaster borrado correctamente");
								cargarPodcasters();
								limpiarFormulario();
							}else{
								JOptionPane.showMessageDialog(null, "Error al borrar el podcaster", "Error",JOptionPane.ERROR_MESSAGE);
							}
						}catch(NumberFormatException ex){
							JOptionPane.showMessageDialog(null, "ID invalido", "Error", JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			}
		});
	}

	/**
	 * Pasa los datos del formulario al objeto Podcaster.
	 *
	 * @param podcaster podcaster a rellenar
	 */
	private void  rellenarPodcaster(Podcaster podcaster ) {
		
		podcaster.setNombre(txtNombre.getText().trim());
		podcaster.setGenero(txtGenero.getText().trim());
		podcaster.setImagen(txtImagen.getText().trim());
		String strAnio = txtAnioInicio.getText().trim();
		
		if(!strAnio.isEmpty()){
			try{
				podcaster.setAnioInicio(Integer.parseInt(strAnio));
			}catch(NumberFormatException ex){
				JOptionPane.showMessageDialog(this, "El año de inicio debe ser un numero entero", "Validacion",JOptionPane.WARNING_MESSAGE);
			}
		}
		podcaster.setDescripcion(txtDescripcion.getText().trim());
	}

	/**
	 * Valida los campos obligatorios del formulario.
	 *
	 * @return true si el formulario es valido, false en caso contrario
	 */
	private boolean validarFormulario() {
		boolean resultado =true;

		if(txtNombre.getText().trim().isEmpty()){
			JOptionPane.showMessageDialog(this, "El nombre es obligatorio", "Validacion",JOptionPane.WARNING_MESSAGE);
			resultado =false;
		}
		return resultado;
	}

	/**
	 * Devuelve cadena vacia si el texto es null.
	 *
	 * @param texto cadena a comprobar
	 * @return texto original o cadena vacia si era null
	 */
	private String safe(String texto) {
		String resultado;

		if(texto == null){
			resultado = "";
		}else{
			resultado = texto;
		}
	return resultado;
	}

	/**
	 * Muestra el perfil del administrador activo.
	 */
	private void mostrarPerfil(){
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
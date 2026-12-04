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

public class VentanaCRUDCancion extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField  txtId ;
	private JTextField txtTitulo ;
	private JTextField txtDuracion;
	private JTextField txtImagen;
	private JTextField txtArchivoAudio;
	private JComboBox<String> cmbAlbum;
	private JList< String> listaArtistasInvitados;
	private DefaultListModel<String> modeloArtistasInvitados;
	private JList<String> listaCanciones;
	private DefaultListModel<String > modeloCanciones;
	private JButton btnNuevo;
	private JButton btnModificar;
	private JButton btnEliminar ;
	private JButton btnLimpiar;
	private JButton  btnAtras ;
	private Controlador controlador;
	private ArrayList< Cancion> cancionesCargadas = new ArrayList<>();
	private ArrayList<Album> albumesCombo = new ArrayList<>() ;
	private ArrayList<Musico > invitadosDisponibles = new ArrayList<>() ;

	
	/**
	 * Constructor con Controlador. Carga canciones, albumes y musicos al abrir.
	 *
	 * @param controlador controlador compartido
	 */
	public VentanaCRUDCancion(Controlador controlador) {
		this();
		this.controlador = controlador;
		cargarAlbumesCombo();
		cargarInvitadosDisponibles();
		cargarCanciones();
		configurarEventosCRUD();
	}

	/**
	 * Constructor por defecto. Inicializa y construye todos los componentes visuales.
	 */
	public VentanaCRUDCancion() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		try{
			setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaCRUDCancion.class.getResource("/images/icones/iconoMusic.png")));
		}catch(Exception e) {
			System.out.println("Icono no encontrado");
		}
		setTitle("CRUD Canciones");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 850, 750);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

//CABECERA --------------------------------------------------------
		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel lblTitulo = new JLabel("GESTION DE CANCIONES");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblTitulo, BorderLayout.CENTER);

		JLabel lblIconMusic = new JLabel("");
			try {
				lblIconMusic.setIcon(new ImageIcon(
						VentanaCRUDCancion.class.getResource("/images/icones/music.png")));
			}catch(Exception e){
			}
			lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
			panelHeader.add(lblIconMusic, BorderLayout.WEST);
	
			JLabel lblIconUser = new JLabel("Admin");
			try{
				lblIconUser.setIcon(new ImageIcon(
						VentanaCRUDCancion.class.getResource("/images/icones/profil.png")));
			}catch(Exception e){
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

//FOOTER -----------------------------------------------------------------------------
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
						VentanaCRUDCancion.class.getResource("/images/icones/iconAtras (1).png")));
			}catch(Exception e) {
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

//CENTRO -----------------------------------------------------------------
		JPanel panelCentro = new JPanel(new BorderLayout(0, 0));
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);

		//Formulario
		JPanel panelForm = new JPanel();
		panelForm.setBackground(new Color(240, 240, 240));
		panelForm.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
		panelForm.setLayout(new BoxLayout(panelForm, BoxLayout.Y_AXIS));
		panelCentro.add(panelForm, BorderLayout.CENTER);

		//ID
		JPanel panelID = new JPanel(new BorderLayout(0, 0));
		panelID.setOpaque(false);
		panelID.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
		panelID.setPreferredSize(new Dimension(0, 40));
		panelForm.add(panelID);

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

		panelForm.add(Box.createRigidArea(new Dimension(0, 5)));  

		//Titulo
		JPanel panelTitulo = new JPanel(new BorderLayout(0, 0));
		panelTitulo.setOpaque(false);
		panelTitulo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
		panelTitulo.setPreferredSize(new Dimension(0, 40));
		panelForm.add(panelTitulo);

		JLabel lblTit = new JLabel("Titulo:");
		lblTit.setPreferredSize(new Dimension(150, 0));
		lblTit.setForeground(new Color(51, 153, 102));
		lblTit.setFont(new Font("Arial", Font.BOLD, 14));
		panelTitulo.add(lblTit, BorderLayout.WEST);

		txtTitulo = new JTextField();
		txtTitulo.setFont(new Font("Arial", Font.PLAIN, 13));
		txtTitulo.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		txtTitulo.setPreferredSize(new Dimension(220, 30));
		panelTitulo.add(txtTitulo, BorderLayout.CENTER);

		panelForm.add(Box.createRigidArea(new Dimension(0, 5)));

		//Duracion
		JPanel panelDuracion = new JPanel(new BorderLayout(0, 0));
		panelDuracion.setOpaque(false);
		panelDuracion.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
		panelDuracion.setPreferredSize(new Dimension(0, 40));
		panelForm.add(panelDuracion);

		JLabel lblDur = new JLabel("Duracion (seg):");
		lblDur.setPreferredSize(new Dimension(150, 0));
		lblDur.setForeground(new Color(51, 153, 102));
		lblDur.setFont(new Font("Arial", Font.BOLD, 14));
		panelDuracion.add(lblDur, BorderLayout.WEST);

		txtDuracion = new JTextField();
		txtDuracion.setFont(new Font("Arial", Font.PLAIN, 13));
		txtDuracion.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		txtDuracion.setPreferredSize(new Dimension(220, 30));
		panelDuracion.add(txtDuracion, BorderLayout.CENTER);

		panelForm.add(Box.createRigidArea(new Dimension(0, 5)));

		//Imagen
		JPanel panelImg = new JPanel(new BorderLayout(0, 0));
		panelImg.setOpaque(false);
		panelImg.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
		panelImg.setPreferredSize(new Dimension(0, 40));
		panelForm.add(panelImg);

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

		panelForm.add(Box.createRigidArea(new Dimension(0, 5)));

		//Archivo Audio
		JPanel panelArchivo = new JPanel(new BorderLayout(0, 0));
		panelArchivo.setOpaque(false);
		panelArchivo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
		panelArchivo.setPreferredSize(new Dimension(0, 40));
		panelForm.add(panelArchivo);

		JLabel lblArchivo = new JLabel("Archivo audio:");
		lblArchivo.setPreferredSize(new Dimension(150, 0));
		lblArchivo.setForeground(new Color(51, 153, 102));
		lblArchivo.setFont(new Font("Arial", Font.BOLD, 14));
		panelArchivo.add(lblArchivo, BorderLayout.WEST);

		txtArchivoAudio = new JTextField();
		txtArchivoAudio.setFont(new Font("Arial", Font.PLAIN, 13));
		txtArchivoAudio.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		txtArchivoAudio.setPreferredSize(new Dimension(220, 30));
		panelArchivo.add(txtArchivoAudio, BorderLayout.CENTER);

		panelForm.add(Box.createRigidArea(new Dimension(0, 5)));

		//Album
		JPanel panelAlbum = new JPanel(new BorderLayout(0, 0));
		panelAlbum.setOpaque(false);
		panelAlbum.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
		panelAlbum.setPreferredSize(new Dimension(0, 40));
		panelForm.add(panelAlbum);

		JLabel lblAlb = new JLabel("Album:");
		lblAlb.setForeground(new Color(51, 153, 102));
		lblAlb.setFont(new Font("Arial", Font.BOLD, 14));
		lblAlb.setPreferredSize(new Dimension(150, 0));
		panelAlbum.add(lblAlb, BorderLayout.WEST);

		cmbAlbum = new JComboBox<>(new String[] { "-- Seleccionar album --" });
		cmbAlbum.setFont(new Font("Arial", Font.BOLD, 13));
		cmbAlbum.setForeground(new Color(51, 153, 102));
		cmbAlbum.setPreferredSize(new Dimension(220, 30));
		cmbAlbum.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelAlbum.add(cmbAlbum, BorderLayout.CENTER);

		panelForm.add(Box.createRigidArea(new Dimension(0, 5)));

		//Artistas invitados
		JPanel panelInv = new JPanel(new BorderLayout(0, 0));
		panelInv.setOpaque(false);
		panelInv.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));  
		panelInv.setPreferredSize(new Dimension(0, 120));
		panelForm.add(panelInv);

		JLabel lblInv = new JLabel("Artistas invitados:");
		lblInv.setForeground(new Color(51, 153, 102));
		lblInv.setFont(new Font("Arial", Font.BOLD, 14));
		lblInv.setPreferredSize(new Dimension(150, 0));
		panelInv.add(lblInv, BorderLayout.WEST);

		modeloArtistasInvitados = new DefaultListModel<>();
		listaArtistasInvitados = new JList<>(modeloArtistasInvitados);
		listaArtistasInvitados.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		listaArtistasInvitados.setFont(new Font("Arial", Font.PLAIN, 13));
		listaArtistasInvitados.setBackground(Color.WHITE);
		listaArtistasInvitados.setForeground(new Color(51, 153, 102));
		listaArtistasInvitados.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 4, 2, 4)));
		JScrollPane scrollInv = new JScrollPane(listaArtistasInvitados);
		scrollInv.setPreferredSize(new Dimension(220, 200));  
		panelInv.add(scrollInv, BorderLayout.CENTER);
		panelForm.add(panelInv);

		//Lista canciones
		JPanel panelListaWrap = new JPanel(new BorderLayout(0, 0));
		panelListaWrap.setBackground(new Color(245, 255, 250));
		panelListaWrap.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 25));
		panelListaWrap.setPreferredSize(new Dimension(280, 0));
		panelCentro.add(panelListaWrap, BorderLayout.EAST);

		JLabel lblListaTitulo = new JLabel("Canciones");
		lblListaTitulo.setForeground(new Color(51, 153, 102));
		lblListaTitulo.setFont(new Font("Arial", Font.BOLD, 15));
		lblListaTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblListaTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
		panelListaWrap.add(lblListaTitulo, BorderLayout.NORTH);

		modeloCanciones = new DefaultListModel<>();
		listaCanciones = new JList<>(modeloCanciones);
		listaCanciones.setFont(new Font("Arial", Font.PLAIN, 13));
		listaCanciones.setBackground(new Color(240, 255, 240));
		listaCanciones.setForeground(new Color(0, 102, 0));
		listaCanciones.setBorder(BorderFactory.createLineBorder(new Color(51, 3, 102)));
		panelListaWrap.add(new JScrollPane(listaCanciones), BorderLayout.CENTER);

		configurarEventos();
	}

	/**
	 * Configura los eventos basicos de la ventana (btnAtras y btnLimpiar).
	 */
	private void configurarEventos() {
		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VentanaGestionMusica ventanaGestionMusica = new VentanaGestionMusica(controlador);
				ventanaGestionMusica.setVisible(true);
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
	 * Vacia el formulario y deselecciona las listas.
	 */
	private void limpiarFormulario(){
		txtId.setText("");
		txtTitulo.setText("");
		txtDuracion.setText("");
		txtImagen.setText("");
		txtArchivoAudio.setText("");
		cmbAlbum.setSelectedIndex(0);
		listaArtistasInvitados.clearSelection();
		listaCanciones.clearSelection();
	}

	/**
	 * Carga los musicos disponibles como artistas invitados en la JList.
	 */
	private void cargarInvitadosDisponibles() {
		
		if(controlador !=null){
			modeloArtistasInvitados.clear();
			invitadosDisponibles.clear();
			ArrayList<Musico> lstMusicos = controlador.getMusicos();
			
			if (lstMusicos !=null) {
				
				for(Musico musico : lstMusicos){
					invitadosDisponibles.add(musico);
					modeloArtistasInvitados.addElement(musico.getIdArtista() + " - " + musico.getNombre());
				}
			}
		}
	}

	/**
	 * Carga los albumes en el JComboBox de seleccion de album.
	 */
	private void cargarAlbumesCombo(){
		
		if(controlador != null){
			cmbAlbum.removeAllItems();
			cmbAlbum.addItem("-- Seleccionar album --");
			albumesCombo.clear();
			ArrayList<Album> lstAlbumes = controlador.getTodosAlbumes();
			
			if (lstAlbumes !=null) {
				for (Album album : lstAlbumes) {
					albumesCombo.add(album);
					cmbAlbum.addItem(album.getIdAlbum() + " - " + album.getTitulo());
				}
			}
		}
	}

	/**
	 * Carga la lista de canciones desde la base de datos y la muestra en la JList.
	 */
	private void cargarCanciones(){
		
		if (controlador !=null) {
			modeloCanciones.clear();
			cancionesCargadas.clear();
			ArrayList<Cancion> lstCanciones = controlador.getTodasCanciones();
			
			if(lstCanciones != null){
				for(Cancion cancion : lstCanciones ) {
					cancionesCargadas.add(cancion);
					modeloCanciones.addElement(cancion.getIdAudio() + " - " + cancion.getTitulo());
				}
			}
		}
	}

	/**
	 * Conecta los listeners del CRUD (lista, nuevo, modificar, eliminar).
	 */
	private void configurarEventosCRUD() {
		listaCanciones.addListSelectionListener(new ListSelectionListener() {
			@Override
			public void valueChanged(ListSelectionEvent e) {
				
				if(!e.getValueIsAdjusting()) {
					int indice = listaCanciones.getSelectedIndex();
					if(indice >= 0 && indice < cancionesCargadas.size()) {
						Cancion cancion = cancionesCargadas.get(indice);
						txtId.setText(String.valueOf(cancion.getIdAudio()));
						txtTitulo.setText(safe(cancion.getTitulo()));
						txtDuracion.setText(String.valueOf(cancion.getDuracion()));
						txtImagen.setText(safe(cancion.getImagen()));
						txtArchivoAudio.setText(safe(cancion.getArchivoAudio()));
						seleccionarAlbumEnCombo(cancion.getAlbum());
						ArrayList<Artista> invitados = controlador.getArtistasInvitadosCancion(cancion.getIdAudio());
						seleccionarInvitadosEnLista(invitados);
					}
				}
			}
		});

		//Boton Nuevo
		btnNuevo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(validarFormulario()){
					Cancion cancion = new Cancion();
					boolean cancionRellenada = rellenarCancion(cancion);
					
					if(cancionRellenada){
						boolean cancionCreada = controlador.crearCancion(cancion);
						
						if(cancionCreada){
							JOptionPane.showMessageDialog(null, "Cancion creada correctamente");
							cargarCanciones();
							limpiarFormulario();
						}else{
							JOptionPane.showMessageDialog(null, "Error al crear la cancion", "Error",JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			}
		});

		//Boton Modificar
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(txtId.getText().trim().isEmpty()){
					JOptionPane.showMessageDialog(null, "Selecciona una cancion para modificar", "Aviso",JOptionPane.WARNING_MESSAGE);
				}else{
					if (validarFormulario() ) {
						
						try{
							Cancion cancion = new Cancion();
							cancion.setIdAudio(Integer.parseInt(txtId.getText().trim()));
							boolean cancionRellenada = rellenarCancion(cancion);
							
							if( cancionRellenada) {
								boolean cancionModificada = controlador.modificarCancion(cancion) ;
								
								if(cancionModificada) {
									JOptionPane.showMessageDialog(null, "Cancion modificada correctamente");
									cargarCanciones();
									limpiarFormulario();
								}else{
									JOptionPane.showMessageDialog(null, "Error al modificar la cancion", "Error",JOptionPane.ERROR_MESSAGE);
								}
							}
						}catch(NumberFormatException ex) {
							JOptionPane.showMessageDialog(null, "ID invalido", "Error", JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			}
		});

		//Boton Eliminar
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(txtId.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Selecciona una cancion", "Aviso",JOptionPane.WARNING_MESSAGE);
				}else{
					int opcion = JOptionPane.showConfirmDialog(null, "¿Borrar esta cancion?", "Confirmar",JOptionPane.YES_NO_OPTION);
					
					if (opcion == JOptionPane.YES_OPTION) {
						
						try {
							int id = Integer.parseInt(txtId.getText().trim());
							boolean cancionBorrada = controlador.borrarCancion(id);
							
							if(cancionBorrada) {
								JOptionPane.showMessageDialog(null, "Cancion borrada correctamente");
								cargarCanciones();
								limpiarFormulario();
							}else{
								JOptionPane.showMessageDialog(null, "Error al borrar la cancion", "Error",JOptionPane.ERROR_MESSAGE);
							}
						}catch(NumberFormatException ex) {
							JOptionPane.showMessageDialog(null, "ID invalido", "Error", JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			}
		});
	}

	/**
	 * Pasa los datos del formulario al objeto Cancion.
	 *
	 * @param cancion cancion a rellenar
	 * @return true si los datos son validos, false en caso contrario
	 */
	private boolean rellenarCancion(Cancion cancion ){
		
		cancion.setTitulo(txtTitulo.getText().trim());
		cancion.setImagen(txtImagen.getText().trim());
		cancion.setArchivoAudio(txtArchivoAudio.getText().trim());

		boolean duracionValida = true;
		
		try{
			cancion.setDuracion(Integer.parseInt(txtDuracion.getText().trim()));
		}catch(NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "La duracion debe ser un numero entero (segundos)", "Validacion",JOptionPane.WARNING_MESSAGE);
		duracionValida = false;
		}

		boolean resultado = false;
		if(duracionValida){
			int indiceCombo = cmbAlbum.getSelectedIndex();
			boolean albumSeleccionado = (indiceCombo> 0);
			
			if (albumSeleccionado){
				Album album = albumesCombo.get(indiceCombo - 1);
				cancion.setAlbum(album);
				ArrayList<Artista> lstInvitados = new ArrayList<>();
				int[] indicesSeleccionados = listaArtistasInvitados.getSelectedIndices();
				
				for(int i : indicesSeleccionados){
					if (i >= 0 && i< invitadosDisponibles.size()) {
						lstInvitados.add(invitadosDisponibles.get(i));
					}
				}
				cancion.setArtistasInvitados(lstInvitados);
				resultado = true;
			}else {
				JOptionPane.showMessageDialog(this, "Selecciona un album", "Validacion", JOptionPane.WARNING_MESSAGE);
				resultado =false;
			}
		}else {
			resultado= false;
		}
		
		return resultado;
	}

	/**
	 * Valida los campos obligatorios del formulario.
	 *
	 * @return true si el formulario es valido, false en caso contrario
	 */
	private boolean validarFormulario() {
		
		boolean resultado = true;
		
		if (txtTitulo.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "El titulo es obligatorio", "Validacion", JOptionPane.WARNING_MESSAGE);
			resultado =false;
		}
		return resultado;
	}

	/**
	 * Selecciona el album correspondiente en el JComboBox.
	 *
	 * @param album album a seleccionar
	 */
	private void seleccionarAlbumEnCombo(Album album) {
		
		if(album ==null){
			cmbAlbum.setSelectedIndex(0);
		}else{
			int indiceSeleccionado = 0;
			
			for(int i = 0; i <albumesCombo.size(); i++) {
				if (albumesCombo.get(i).getIdAlbum() == album.getIdAlbum()){
					indiceSeleccionado = i + 1;
					break;
				}
			}
		cmbAlbum.setSelectedIndex(indiceSeleccionado);
		}
	}

	/**
	 * Selecciona en la JList los artistas invitados que tiene la cancion.
	 *
	 * @param invitados lista de artistas invitados de la cancion
	 */
	private void seleccionarInvitadosEnLista(ArrayList<Artista> invitados) {
		
		listaArtistasInvitados.clearSelection();
		if(invitados == null || invitados.isEmpty()) {
			return;
		}
		ArrayList<Integer> indices = new ArrayList<>();
		for(Artista invitado : invitados) {
			
			for(int i = 0; i < invitadosDisponibles.size(); i++) {
				if(invitadosDisponibles.get(i).getIdArtista() == invitado.getIdArtista()) {
					indices.add(i);
				}
			}
		}
		if(!indices.isEmpty()) {
			
			int[] arr = new int[indices.size()];
			for(int i = 0; i < indices.size(); i++) {
				arr[i] = indices.get(i);
			}
			listaArtistasInvitados.setSelectedIndices(arr);
		}
	}

	/**
	 * Devuelve cadena vacia si el texto es null.
	 *
	 * @param texto cadena a comprobar
	 * @return texto original o cadena vacia si era null
	 */
	private String safe(String texto) {
		String resultado;
		if(texto == null) {
		    resultado = "";
		}else{
		    resultado = texto;
		}
		return resultado;
	}

	/**
	 * Muestra el perfil del administrador activo.
	 */
	private void mostrarPerfil() {
		String mensaje;
		String titulo;
		int tipo;
		
		if(controlador ==null || controlador.getUsuarioActivo() ==null) {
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
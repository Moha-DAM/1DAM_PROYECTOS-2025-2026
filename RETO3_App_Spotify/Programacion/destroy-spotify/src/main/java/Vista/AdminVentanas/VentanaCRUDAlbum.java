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

public class VentanaCRUDAlbum extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane ;
	private JTextField txtId;
	private JTextField txtGenero ;
	private JTextField txtImagenPortada;
	private JTextField txtTitulo;
	private JTextField txtAnio ;
	private JTextArea  txtDescripcion;
	private JComboBox<String> cmbArtista;
	private JList< String> listaAlbumes;
	private DefaultListModel<String> modeloAlbumes;
	private JList<String> listaCanciones;
	private DefaultListModel<String> modeloCanciones;
	private JLabel lblPortada ;
	private JButton btnAtras ;
	private JButton btnNuevo;
	private JButton btnModificar;
	private JButton btnEliminar ;
	private JButton btnLimpiar;
	private Controlador controlador;
	private ArrayList<Album> albumesCargados = new ArrayList<>();
	private ArrayList< Musico> musicosCombo =new ArrayList<>();

	/**
	 * Constructor con Controlador. Carga albumes y musicos al abrir.
	 *
	 * @param controlador controlador compartido
	 */
	public VentanaCRUDAlbum(Controlador controlador) {
		this();
		this.controlador = controlador;
		cargarMusicosCombo();
		cargarAlbumes();
		configurarEventosCRUD();
	}

	/**
	 * Constructor por defecto. Inicializa y construye todos los componentes visuales.
	 */
	public VentanaCRUDAlbum() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		try{
			setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaCRUDAlbum.class.getResource("/images/icones/iconoMusic.png")));
		}catch(Exception e) {
			System.out.println("Icono no encontrado");
		}
		setTitle("CRUD Albumes");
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

		JLabel lblTitulo = new JLabel("GESTION DE ALBUMES");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblTitulo, BorderLayout.CENTER);

		JLabel lblIconMusic = new JLabel("");
		try{
			lblIconMusic.setIcon(new ImageIcon(VentanaCRUDAlbum.class.getResource("/images/icones/music.png")));
		}catch(Exception e) {
		}
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		JLabel lblIconUser = new JLabel("Admin");
		try{
			lblIconUser.setIcon(new ImageIcon(VentanaCRUDAlbum.class.getResource("/images/icones/profil.png")));
		}catch (Exception e){
		}
		lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconUser, BorderLayout.EAST);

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
		btnAtras.setIcon(new ImageIcon(VentanaCRUDMusico.class.getResource("/images/icones/iconAtras (1).png")));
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

//CENTRO -----------------------------------------------------------------------------
		JPanel panelCentro = new JPanel(new BorderLayout(0, 0));
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);

		//Lista de Albumes
		JPanel panelListaAlbums = new JPanel(new BorderLayout(0, 0));
		panelListaAlbums.setBackground(new Color(245, 255, 250));
		panelListaAlbums.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 10));
		panelListaAlbums.setPreferredSize(new Dimension(220, 0));
		panelCentro.add(panelListaAlbums, BorderLayout.WEST);

		JLabel lblTituloLista = new JLabel("Albumes");
		lblTituloLista.setForeground(new Color(51, 153, 102));
		lblTituloLista.setFont(new Font("Arial", Font.BOLD, 15));
		lblTituloLista.setHorizontalAlignment(SwingConstants.CENTER);
		lblTituloLista.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
		panelListaAlbums.add(lblTituloLista, BorderLayout.NORTH);

		modeloAlbumes = new DefaultListModel<>();
		listaAlbumes = new JList<>(modeloAlbumes);
		listaAlbumes.setFont(new Font("Arial", Font.PLAIN, 13));
		listaAlbumes.setBackground(new Color(240, 255, 240));
		listaAlbumes.setForeground(new Color(0, 102, 0));
		listaAlbumes.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		panelListaAlbums.add(new JScrollPane(listaAlbumes), BorderLayout.CENTER);

		//Formulario
		JPanel panelForm = new JPanel();
		panelForm.setBackground(new Color(240, 240, 240));
		panelForm.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));
		panelForm.setLayout(new GridLayout(7, 1, 8, 8));
		panelCentro.add(panelForm, BorderLayout.CENTER);

		//ID
		JPanel panelID = new JPanel((LayoutManager) null);
		panelID.setOpaque(false);
		panelForm.add(panelID);
		panelID.setLayout(new BorderLayout(0, 0));

		JLabel lblID = new JLabel("ID:");
		lblID.setPreferredSize(new Dimension(110, 0));
		lblID.setForeground(new Color(51, 153, 102));
		lblID.setFont(new Font("Arial", Font.BOLD, 14));
		panelID.add(lblID, BorderLayout.WEST);

		txtId = new JTextField();
		txtId.setForeground(Color.GRAY);
		txtId.setFont(new Font("Arial", Font.PLAIN, 13));
		txtId.setEditable(false);
		txtId.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		txtId.setBackground(new Color(220, 220, 220));
		panelID.add(txtId, BorderLayout.CENTER);

		//Titulo
		JPanel panelTitulo = new JPanel((LayoutManager) null);
		panelTitulo.setOpaque(false);
		panelForm.add(panelTitulo);
		panelTitulo.setLayout(new BorderLayout(0, 0));

		JLabel lblTitulo_1 = new JLabel("Titulo");
		lblTitulo_1.setPreferredSize(new Dimension(110, 0));
		lblTitulo_1.setForeground(new Color(51, 153, 102));
		lblTitulo_1.setFont(new Font("Arial", Font.BOLD, 14));
		panelTitulo.add(lblTitulo_1, BorderLayout.WEST);

		txtTitulo = new JTextField();
		txtTitulo.setFont(new Font("Arial", Font.PLAIN, 13));
		txtTitulo.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelTitulo.add(txtTitulo, BorderLayout.CENTER);

		//Genero
		JPanel panelGenero = new JPanel((LayoutManager) null);
		panelGenero.setOpaque(false);
		panelForm.add(panelGenero);
		panelGenero.setLayout(new BorderLayout(0, 0));

		JLabel lblGenero = new JLabel("Genero:");
		lblGenero.setPreferredSize(new Dimension(110, 0));
		lblGenero.setForeground(new Color(51, 153, 102));
		lblGenero.setFont(new Font("Arial", Font.BOLD, 14));
		panelGenero.add(lblGenero, BorderLayout.WEST);

		txtGenero = new JTextField();
		txtGenero.setFont(new Font("Arial", Font.PLAIN, 13));
		txtGenero.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelGenero.add(txtGenero, BorderLayout.CENTER);

		//Anio
		JPanel panelAnio = new JPanel((LayoutManager) null);
		panelAnio.setOpaque(false);
		panelForm.add(panelAnio);
		panelAnio.setLayout(new BorderLayout(0, 0));

		JLabel lblAnio = new JLabel("Anio:");
		lblAnio.setPreferredSize(new Dimension(110, 0));
		lblAnio.setForeground(new Color(51, 153, 102));
		lblAnio.setFont(new Font("Arial", Font.BOLD, 14));
		panelAnio.add(lblAnio, BorderLayout.WEST);

		txtAnio = new JTextField();
		txtAnio.setFont(new Font("Arial", Font.PLAIN, 13));
		txtAnio.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelAnio.add(txtAnio, BorderLayout.CENTER);

		//Combo Artista
		JPanel panelArtista = new JPanel(new BorderLayout(0, 0));
		panelArtista.setOpaque(false);

		JLabel lblArt = new JLabel("Musico:");
		lblArt.setForeground(new Color(51, 153, 102));
		lblArt.setFont(new Font("Arial", Font.BOLD, 14));
		lblArt.setPreferredSize(new Dimension(110, 0));
		panelArtista.add(lblArt, BorderLayout.WEST);

		cmbArtista = new JComboBox<>(new String[] { "-- Seleccionar musico --" });
		cmbArtista.setFont(new Font("Arial", Font.BOLD, 13));
		cmbArtista.setForeground(new Color(51, 153, 102));
		cmbArtista.setPreferredSize(new Dimension(220, 30));
		cmbArtista.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelArtista.add(cmbArtista, BorderLayout.CENTER);
		panelForm.add(panelArtista);

		//Imagen
		JPanel panelImg = new JPanel((LayoutManager) null);
		panelImg.setOpaque(false);
		panelForm.add(panelImg);
		panelImg.setLayout(new BorderLayout(0, 0));

		JLabel lblImg = new JLabel("Imagen:");
		lblImg.setPreferredSize(new Dimension(110, 0));
		lblImg.setForeground(new Color(51, 153, 102));
		lblImg.setFont(new Font("Arial", Font.BOLD, 14));
		panelImg.add(lblImg, BorderLayout.WEST);

		txtImagenPortada = new JTextField();
		txtImagenPortada.setFont(new Font("Arial", Font.PLAIN, 13));
		txtImagenPortada.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelImg.add(txtImagenPortada, BorderLayout.CENTER);

		//Descripcion
		JPanel panelDesc = new JPanel(new BorderLayout(0, 0));
		panelDesc.setOpaque(false);

		JLabel lblDesc = new JLabel("Descripcion:");
		lblDesc.setForeground(new Color(51, 153, 102));
		lblDesc.setFont(new Font("Arial", Font.BOLD, 14));
		lblDesc.setPreferredSize(new Dimension(110, 0));
		panelDesc.add(lblDesc, BorderLayout.WEST);

		txtDescripcion = new JTextArea(3, 20);
		txtDescripcion.setFont(new Font("Arial", Font.PLAIN, 13));
		txtDescripcion.setLineWrap(true);
		txtDescripcion.setWrapStyleWord(true);
		txtDescripcion.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelDesc.add(new JScrollPane(txtDescripcion), BorderLayout.CENTER);
		panelForm.add(panelDesc);

		//Portada + canciones
		JPanel panelDerecha = new JPanel(new BorderLayout(0, 10));
		panelDerecha.setBackground(new Color(245, 255, 250));
		panelDerecha.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 25));
		panelDerecha.setPreferredSize(new Dimension(240, 0));
		panelCentro.add(panelDerecha, BorderLayout.EAST);

		JPanel panelPortada = new JPanel(new BorderLayout(0, 5));
		panelPortada.setOpaque(false);

		JLabel lblPortadaTitle = new JLabel("Portada");
		lblPortadaTitle.setForeground(new Color(51, 153, 102));
		lblPortadaTitle.setFont(new Font("Arial", Font.BOLD, 15));
		lblPortadaTitle.setHorizontalAlignment(SwingConstants.CENTER);
		panelPortada.add(lblPortadaTitle, BorderLayout.NORTH);

		lblPortada = new JLabel();
		lblPortada.setHorizontalAlignment(SwingConstants.CENTER);
		lblPortada.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		lblPortada.setPreferredSize(new Dimension(180, 180));
		panelPortada.add(lblPortada, BorderLayout.CENTER);
		panelDerecha.add(panelPortada, BorderLayout.NORTH);

		JPanel panelCanciones = new JPanel(new BorderLayout(0, 5));
		panelCanciones.setOpaque(false);

		JLabel lblCancTit = new JLabel("Canciones");
		lblCancTit.setForeground(new Color(51, 153, 102));
		lblCancTit.setFont(new Font("Arial", Font.BOLD, 15));
		lblCancTit.setHorizontalAlignment(SwingConstants.CENTER);
		panelCanciones.add(lblCancTit, BorderLayout.NORTH);

		modeloCanciones = new DefaultListModel<>();
		listaCanciones = new JList<>(modeloCanciones);
		listaCanciones.setFont(new Font("Arial", Font.PLAIN, 13));
		listaCanciones.setBackground(new Color(240, 255, 240));
		listaCanciones.setForeground(new Color(0, 102, 0));
		listaCanciones.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		panelCanciones.add(new JScrollPane(listaCanciones), BorderLayout.CENTER);
		panelDerecha.add(panelCanciones, BorderLayout.CENTER);

		//BOTONES
		JPanel panelSur = new JPanel(new BorderLayout(0, 0));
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

		panelSur.add(panelBotones, BorderLayout.NORTH);
		panelSur.add(panelFooter, BorderLayout.SOUTH);
		contentPane.add(panelSur, BorderLayout.SOUTH);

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
	 * Vacia el formulario y deselecciona la lista.
	 */
	private void limpiarFormulario() {
		txtId.setText("");
		txtTitulo.setText("");
		txtGenero.setText("");
		txtAnio.setText("");
		txtImagenPortada.setText("");
		txtDescripcion.setText("");
		cmbArtista.setSelectedIndex(0);
		lblPortada.setIcon(null);
		listaAlbumes.clearSelection();
	}

	/**
	 * Rellena el JComboBox cmbArtista con los musicos de la base de datos.
	 */
	private void cargarMusicosCombo() {
		
		if (controlador !=null){
			
			cmbArtista.removeAllItems();
			cmbArtista.addItem("-- Seleccionar musico --");
			musicosCombo.clear();
			ArrayList< Musico> lstMusicos = controlador.getMusicos();
			
			if(lstMusicos !=null){
				
				for (Musico musico : lstMusicos) {
					musicosCombo.add(musico);
					cmbArtista.addItem(musico.getIdArtista() + " - " + musico.getNombre());
				}
			}
		}
	}

	/**
	 * Carga la lista de albumes desde la base de datos y la muestra en la JList.
	 */
	private void cargarAlbumes() {
		
		if(controlador != null){
			
			modeloAlbumes.clear();
			albumesCargados.clear();			
			ArrayList<Album> lstAlbumes = controlador.getTodosAlbumes();
			
			if(lstAlbumes !=null){
				for (Album album : lstAlbumes){
					albumesCargados.add(album);
					modeloAlbumes.addElement(album.getIdAlbum() + " - " + album.getTitulo());
				}
			}
		}
	}

	/**
	 * Carga las canciones del album seleccionado.
	 *
	 * @param idAlbum identificador del album
	 */
	private void cargarCancionesDeAlbum(int idAlbum) {
		modeloCanciones.clear();
		
		if(controlador !=null){
			ArrayList<Cancion > lstCanciones = controlador.getCancionesAlbum(idAlbum);
			
			if(lstCanciones != null){
				for (Cancion cancion : lstCanciones) {
					modeloCanciones.addElement(cancion.getTitulo());
				}
			}
		}
	}

	/**
	 * Conecta los listeners del CRUD (lista, nuevo, modificar, eliminar).
	 */
	private void configurarEventosCRUD() {
		
		listaAlbumes.addListSelectionListener(new ListSelectionListener() {
			@Override
			public void valueChanged(ListSelectionEvent e) {
				
				if(!e.getValueIsAdjusting()){
					int indice = listaAlbumes.getSelectedIndex();
					
					if(indice >=0 && indice< albumesCargados.size()){
						Album album = albumesCargados.get(indice);
						txtId.setText(String.valueOf(album.getIdAlbum())) ;
						
						if(album.getTitulo() != null){
							txtTitulo.setText(album.getTitulo());
						} else {
							txtTitulo.setText("");
						}
						if (album.getGenero() != null){
							txtGenero.setText(album.getGenero()) ;
						} else{
							txtGenero.setText("");
						}
						txtAnio.setText(String.valueOf(album.getAnioPublicacion())) ;
						if (album.getImagenPortada() != null) {
							txtImagenPortada.setText(album.getImagenPortada());
						}else{
							txtImagenPortada.setText("");
						}
						if(album.getDescripcion() !=null) {
							txtDescripcion.setText(album.getDescripcion());
						}else {
							txtDescripcion.setText("");
						}
						
						seleccionarMusicoEnCombo(album.getMusico());
						cargarCancionesDeAlbum(album.getIdAlbum());
						cargarPortada(album.getImagenPortada());
					}
				}
			}
		});

		//Boton Nuevo
		btnNuevo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(validarFormulario()) {
					
					Album album = new Album() ;
					boolean albumRellenado = rellenarAlbum(album);
					
					if(albumRellenado) {
						boolean albumCreado = controlador.crearAlbum(album);
						
						if(albumCreado){
							
							JOptionPane.showMessageDialog(null, "Album creado correctamente") ;
							cargarAlbumes();
							limpiarFormulario() ;
						} else{
							JOptionPane.showMessageDialog(null, "Error al crear el album", "Error",JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			}
		});

		//Boton Modificar
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(txtId.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Selecciona un album", "Aviso", JOptionPane.WARNING_MESSAGE);
				}else{
					
					if (validarFormulario()){
						try {
							Album album = new Album();
							album.setIdAlbum(Integer.parseInt(txtId.getText().trim())) ;
							boolean albumRellenado = rellenarAlbum(album);
							
							if(albumRellenado){
								boolean albumModificado = controlador.modificarAlbum(album);
								
								if(albumModificado){
									JOptionPane.showMessageDialog(null, "Album modificado correctamente") ;
									cargarAlbumes();
									limpiarFormulario();
									
								}else{
									JOptionPane.showMessageDialog(null, "Error al modificar el album", "Error",JOptionPane.ERROR_MESSAGE) ;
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

				if(txtId.getText().trim().isEmpty()){
					JOptionPane.showMessageDialog(null, "Selecciona un album", "Aviso", JOptionPane.WARNING_MESSAGE);
				}else{
					int opcion = JOptionPane.showConfirmDialog(null,	"¿Borrar este album? Tambien se borraran sus canciones", "Confirmar",JOptionPane.YES_NO_OPTION) ;
					
					if(opcion == JOptionPane.YES_OPTION) {
						try {
							int id = Integer.parseInt(txtId.getText().trim()) ;
							boolean albumBorrado = controlador.borrarAlbum(id);
							
							if (albumBorrado){
								JOptionPane.showMessageDialog(null, "Album borrado correctamente");
								cargarAlbumes();
								limpiarFormulario();
							}else {
								JOptionPane.showMessageDialog(null, "Error al borrar el album", "Error",
										JOptionPane.ERROR_MESSAGE) ;
							}
						}catch(NumberFormatException ex){
							JOptionPane.showMessageDialog(null, "ID invalido", "Error", JOptionPane.ERROR_MESSAGE) ;
						}
					}
				}
			}
		});

		//Campo Imagen (pulsar Enter para cargar portada)
		txtImagenPortada.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				cargarPortada(txtImagenPortada.getText());
			}
		});
	}

	/**
	 * Pasa los datos del formulario al objeto Album.
	 *
	 * @param album album a rellenar
	 * @return true si los datos son validos, false en caso contrario
	 */
	private boolean rellenarAlbum( Album album) {
		album.setTitulo(txtTitulo.getText().trim());
		album.setGenero(txtGenero.getText().trim()) ;
		album.setDescripcion(txtDescripcion.getText().trim());
		album.setImagenPortada(txtImagenPortada.getText().trim()) ;

		boolean anioValido = true;
		try {
			String anioTexto = txtAnio.getText().trim();
			int anio = 0;
			
			if(!anioTexto.isEmpty()){
				anio = Integer.parseInt(anioTexto);
			}
			album.setAnioPublicacion(anio);
			
		}catch(NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "El anio debe ser un numero entero", "Validacion",
					JOptionPane.WARNING_MESSAGE);
			anioValido =false;
		}

		boolean resultado = false;
		
		if (anioValido){
			int indiceCombo = cmbArtista.getSelectedIndex();
			boolean musicoSeleccionado =(indiceCombo > 0);
			
			if (musicoSeleccionado) {
				Musico musico =musicosCombo.get(indiceCombo - 1);
				album.setMusico(musico);
				resultado = true;
				
			}else {
				JOptionPane.showMessageDialog(this, "Selecciona un musico", "Validacion", JOptionPane.WARNING_MESSAGE);
				resultado = false;
			}
		}else{
			resultado = false;
		}
		
		return resultado;
	}

	/**
	 * Valida los campos obligatorios del formulario.
	 *
	 * @return true si el formulario es valido, false en caso contrario
	 */
	private boolean validarFormulario(){
		boolean resultado = true;
		
		if(txtTitulo.getText().trim().isEmpty()){
			JOptionPane.showMessageDialog( this, "El titulo es obligatorio", "Validacion", JOptionPane.WARNING_MESSAGE);
			resultado = false ;
		}
		
		return resultado;
	}

	/**
	 * Selecciona el musico correspondiente en el combo.
	 *
	 * @param musico musico a seleccionar
	 */
	private void seleccionarMusicoEnCombo( Musico musico){
		
		if (musico ==null) {
			cmbArtista.setSelectedIndex(0);
		}else{
			int indiceSeleccionado = 0;
			
			for (int i = 0; i< musicosCombo.size(); i++){
				
				if(musicosCombo.get(i).getIdArtista() == musico.getIdArtista()){
					indiceSeleccionado = i + 1;
					break;
				}
			}
			cmbArtista.setSelectedIndex(indiceSeleccionado);
		}
	}

	/**
	 * Carga la portada en lblPortada a partir del nombre de la imagen.
	 *
	 * @param nombreImagen nombre del fichero o ruta del recurso
	 */
	private void cargarPortada(String nombreImagen){
		
		boolean imagenVacia = (nombreImagen == null || nombreImagen.trim().isEmpty());
		
		if(imagenVacia){
			lblPortada.setIcon(null );
			lblPortada.setText("Sin imagen") ;
			
		}else {
			String soloNombre = nombreImagen.trim();
			int barra = Math.max(soloNombre.lastIndexOf('/'), soloNombre.lastIndexOf('\\'));
			
			if (barra >= 0) {
				soloNombre = soloNombre.substring(barra + 1);
			}
			String ruta = "/images/albumes/" + soloNombre ;
			java.net.URL url = VentanaCRUDAlbum.class.getResource(ruta);
			
			if(url == null){
				ruta = "/images/albumes/" + nombreImagen;
				url = VentanaCRUDAlbum.class.getResource(ruta) ;
			}
			
			if(url !=null) {
				try {
					ImageIcon icono = new ImageIcon(url);
					Image imagenEscalada = icono.getImage().getScaledInstance(160, 160, Image.SCALE_SMOOTH);
					lblPortada.setIcon(new ImageIcon(imagenEscalada));
					lblPortada.setText("");
				}catch(Exception ex) {
					lblPortada.setIcon(null);
					lblPortada.setText("Error");
				}
			} else{
				lblPortada.setIcon(null );
				lblPortada.setText("Sin imagen");
			}
		}
	}

	/**
	 * Muestra el perfil del administrador activo.
	 */
	private void  mostrarPerfil(){
		String mensaje;
		String titulo;
		int tipo ;
		
		if(controlador == null || controlador.getUsuarioActivo()== null){
			mensaje = "No hay sesion activa";
			titulo = "Error";
			tipo = JOptionPane.ERROR_MESSAGE;
			
		} else{
			Usuario admin = controlador.getUsuarioActivo();
			mensaje = "Usuario: " + admin.getUsername() + "\nNombre: " + admin.getNombre() + " " + admin.getApellido()
					+ "\nIdioma: " + admin.getIdioma() + "\nTipo: ADMINISTRADOR";
			titulo = "Perfil de Administrador";
			tipo = JOptionPane.INFORMATION_MESSAGE;
		}
		JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
	}
}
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

public class VentanaCRUDPodcast extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtId;
	private JTextField txtTitulo;
	private JTextField txtDuracion ;
	private JTextField  txtImagen;
	private JTextField txtArchivoAudio;
	private JComboBox< String> cmbPodcaster;
	private JTextArea txtColaboradores;
	private JList<String> listaPodcasts;
	private DefaultListModel<String> modeloPodcasts ;
	private JButton btnNuevo;
	private JButton btnModificar;
	private JButton btnEliminar;
	private JButton btnLimpiar;
	private JButton  btnAtras;
	private Controlador controlador;
	private ArrayList<Podcast > podcastsCargados = new ArrayList<>();
	private ArrayList< Podcaster> podcastersCombo = new ArrayList<>() ;

	
	/**
	 * Constructor con Controlador. Carga podcasts y podcasters al abrir.
	 *
	 * @param controlador controlador compartido
	 */
	public VentanaCRUDPodcast(Controlador controlador) {
		this();
		this.controlador = controlador;
		cargarPodcastersCombo();
		cargarPodcasts();
		configurarEventosCRUD();
	}

	/**
	 * Constructor por defecto. Inicializa y construye todos los componentes visuales.
	 */
	public VentanaCRUDPodcast() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
			try{
				setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaCRUDPodcast.class.getResource("/images/icones/iconoMusic.png")));
			}catch(Exception e){
			}
		setTitle("CRUD Podcasts");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 850, 750);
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

		JLabel lblTitulo = new JLabel("GESTION DE PODCASTS");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo, BorderLayout.CENTER);

		JLabel lblIconMusic = new JLabel("");
			try{
				lblIconMusic.setIcon(new ImageIcon(
						VentanaCRUDPodcast.class.getResource("/images/icones/music.png")));
			}catch(Exception e) {
			}
			lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
			panelHeader.add(lblIconMusic, BorderLayout.WEST);
	
			JLabel lblIconUser = new JLabel("Admin");
			try{
				lblIconUser.setIcon(new ImageIcon(
						VentanaCRUDPodcast.class.getResource("/images/icones/profil.png")));
			}catch (Exception e) {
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
						VentanaCRUDPodcast.class.getResource("/images/icones/iconAtras (1).png")));
			}catch(Exception e){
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

//CENTRO --------------------------------------------------------------------------------------
		JPanel panelCentro = new JPanel(new BorderLayout(0, 0));
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);

		//Formulario
		JPanel panelForm = new JPanel();
		panelForm.setBackground(new Color(240, 240, 240));
		panelForm.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
		panelForm.setLayout(new GridLayout(7, 1, 8, 8));
		panelCentro.add(panelForm, BorderLayout.CENTER);

		//ID
		JPanel panelID = new JPanel(new BorderLayout(0, 0));
		panelID.setOpaque(false);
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

		//Titulo
		JPanel panelTitulo = new JPanel(new BorderLayout(0, 0));
		panelTitulo.setOpaque(false);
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

		//Duracion
		JPanel panelDuracion = new JPanel(new BorderLayout(0, 0));
		panelDuracion.setOpaque(false);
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

		//Imagen
		JPanel panelImg = new JPanel(new BorderLayout(0, 0));
		panelImg.setOpaque(false);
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

		//Archivo Audio
		JPanel panelArchivo = new JPanel(new BorderLayout(0, 0));
		panelArchivo.setOpaque(false);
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

		//Podcaster
		JPanel panelPodcaster = new JPanel(new BorderLayout(0, 0));
		panelPodcaster.setOpaque(false);

		JLabel lblPod = new JLabel("Podcaster:");
		lblPod.setPreferredSize(new Dimension(150, 0));
		lblPod.setForeground(new Color(51, 153, 102));
		lblPod.setFont(new Font("Arial", Font.BOLD, 14));
		panelPodcaster.add(lblPod, BorderLayout.WEST);

		cmbPodcaster = new JComboBox<>(new String[] { "-- Seleccionar podcaster --" });
		cmbPodcaster.setFont(new Font("Arial", Font.BOLD, 13));
		cmbPodcaster.setForeground(new Color(51, 153, 102));
		cmbPodcaster.setPreferredSize(new Dimension(220, 30));
		cmbPodcaster.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelPodcaster.add(cmbPodcaster, BorderLayout.CENTER);
		panelForm.add(panelPodcaster);

		//Colaboradores
		JPanel panelColab = new JPanel(new BorderLayout(0, 0));
		panelColab.setOpaque(false);

		JLabel lblColab = new JLabel("Colaboradores:");
		lblColab.setPreferredSize(new Dimension(150, 0));
		lblColab.setForeground(new Color(51, 153, 102));
		lblColab.setFont(new Font("Arial", Font.BOLD, 14));
		panelColab.add(lblColab, BorderLayout.WEST);

		txtColaboradores = new JTextArea(3, 20);
		txtColaboradores.setFont(new Font("Arial", Font.PLAIN, 13));
		txtColaboradores.setLineWrap(true);
		txtColaboradores.setWrapStyleWord(true);
		txtColaboradores.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelColab.add(new JScrollPane(txtColaboradores), BorderLayout.CENTER);
		panelForm.add(panelColab);

		//Lista de podcasts
		JPanel panelListaWrap = new JPanel(new BorderLayout(0, 0));
		panelListaWrap.setBackground(new Color(245, 255, 250));
		panelListaWrap.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 25));
		panelListaWrap.setPreferredSize(new Dimension(280, 0));
		panelCentro.add(panelListaWrap, BorderLayout.EAST);

		JLabel lblListaTitulo = new JLabel("Podcasts");
		lblListaTitulo.setForeground(new Color(51, 153, 102));
		lblListaTitulo.setFont(new Font("Arial", Font.BOLD, 15));
		lblListaTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblListaTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
		panelListaWrap.add(lblListaTitulo, BorderLayout.NORTH);

		modeloPodcasts = new DefaultListModel<>();
		listaPodcasts = new JList<>(modeloPodcasts);
		listaPodcasts.setFont(new Font("Arial", Font.PLAIN, 13));
		listaPodcasts.setBackground(new Color(240, 255, 240));
		listaPodcasts.setForeground(new Color(0, 102, 0));
		listaPodcasts.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		panelListaWrap.add(new JScrollPane(listaPodcasts), BorderLayout.CENTER);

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
		txtTitulo.setText("");
		txtDuracion.setText("");
		txtImagen.setText("");
		txtArchivoAudio.setText("");
		cmbPodcaster.setSelectedIndex(0);
		txtColaboradores.setText("");
		listaPodcasts.clearSelection();
	}

	/**
	 * Carga los podcasters en el JComboBox de seleccion.
	 */
	private void cargarPodcastersCombo() {
		
		if(controlador != null){
			cmbPodcaster.removeAllItems();
			cmbPodcaster.addItem("-- Seleccionar podcaster --");
			podcastersCombo.clear();

			ArrayList<Podcaster> lstPodcasters = controlador.getPodcasters() ;

			if(lstPodcasters != null){
				
				for(Podcaster podcaster : lstPodcasters){
					podcastersCombo.add(podcaster);
					cmbPodcaster.addItem(podcaster.getIdArtista() + " - " + podcaster.getNombre());
				}
			}
		}
	}

	/**
	 * Carga la lista de podcasts desde la base de datos y la muestra en la JList.
	 */
	private void cargarPodcasts() {
		
		if(controlador != null){
			modeloPodcasts.clear();
			podcastsCargados.clear();

			ArrayList<Podcast> lstPodcasts = controlador.getTodosPodcasts();

			if(lstPodcasts !=null){
				for(Podcast podcast : lstPodcasts){
					podcastsCargados.add(podcast) ;
					modeloPodcasts.addElement(podcast.getIdAudio() + " - " + podcast.getTitulo());
				}
			}
		}
	}

	/**
	 * Conecta los listeners del CRUD (lista, nuevo, modificar, eliminar).
	 */
	private void configurarEventosCRUD() {
		listaPodcasts.addListSelectionListener(new ListSelectionListener() {
			@Override
			public void valueChanged(ListSelectionEvent e) {
				
				if(!e.getValueIsAdjusting()){
					int indice = listaPodcasts.getSelectedIndex();

					if(indice >= 0 && indice< podcastsCargados.size()){
						Podcast podcast = podcastsCargados.get(indice);
						txtId.setText(String.valueOf(podcast.getIdAudio()));
						txtTitulo.setText(safe(podcast.getTitulo()));
						txtDuracion.setText(String.valueOf(podcast.getDuracion()));
						txtImagen.setText(safe(podcast.getImagen()));
						txtArchivoAudio.setText(safe(podcast.getArchivoAudio()));
						txtColaboradores.setText(safe(podcast.getColaboradores()));
						seleccionarPodcasterEnCombo(podcast.getPodcaster());
					}
				}
			}
		});

		//Boton Nuevo
		btnNuevo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(validarFormulario()){
					Podcast podcast = new Podcast();
					boolean podcastRellenado = rellenarPodcast(podcast);

					if(podcastRellenado){
						boolean podcastCreado = controlador.crearPodcast(podcast);

						if(podcastCreado){
							JOptionPane.showMessageDialog(null, "Podcast creado correctamente");
							cargarPodcasts();
							limpiarFormulario();
						}else{
							JOptionPane.showMessageDialog(null, "Error al crear el podcast", "Error",
									JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			}
		});

		//Boton Modificar
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(txtId.getText().trim().isEmpty()){
					JOptionPane.showMessageDialog(null, "Selecciona un podcast para modificar", "Aviso",JOptionPane.WARNING_MESSAGE);
				}else{
					if(validarFormulario()){
						try {
							Podcast podcast = new Podcast();
							podcast.setIdAudio(Integer.parseInt(txtId.getText().trim()));
							boolean podcastRellenado = rellenarPodcast(podcast);

							if(podcastRellenado){
								boolean podcastModificado = controlador.modificarPodcast(podcast);

								if(podcastModificado){
									JOptionPane.showMessageDialog(null, "Podcast modificado correctamente");
									cargarPodcasts();
									limpiarFormulario();
								}else{
									JOptionPane.showMessageDialog(null, "Error al modificar el podcast", "Error",JOptionPane.ERROR_MESSAGE);
								}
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
					JOptionPane.showMessageDialog(null, "Selecciona un podcast", "Aviso",JOptionPane.WARNING_MESSAGE);
				}else{
					int opcion = JOptionPane.showConfirmDialog(null, "¿Borrar este podcast?", "Confirmar",JOptionPane.YES_NO_OPTION);

					if(opcion == JOptionPane.YES_OPTION){
						try {
							int id = Integer.parseInt(txtId.getText().trim());
							boolean podcastBorrado = controlador.borrarPodcast(id);

							if(podcastBorrado){
								JOptionPane.showMessageDialog(null, "Podcast borrado correctamente");
								cargarPodcasts();
								limpiarFormulario();
							}else{
								JOptionPane.showMessageDialog(null, "Error al borrar el podcast", "Error",JOptionPane.ERROR_MESSAGE);
							}
						} catch(NumberFormatException ex){
							JOptionPane.showMessageDialog(null, "ID invalido", "Error", JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			}
		});
	}

	/**
	 * Pasa los datos del formulario al objeto Podcast.
	 *
	 * @param podcast podcast a rellenar
	 * @return true si los datos son validos, false en caso contrario
	 */
	private boolean rellenarPodcast(Podcast podcast){
		podcast.setTitulo(txtTitulo.getText().trim());
		podcast.setImagen(txtImagen.getText().trim());
		podcast.setArchivoAudio(txtArchivoAudio.getText().trim());
		podcast.setColaboradores(txtColaboradores.getText().trim());

		boolean duracionValida = true;
		try{
			podcast.setDuracion(Integer.parseInt(txtDuracion.getText().trim()));
		} catch(NumberFormatException ex){
			JOptionPane.showMessageDialog(this, "La duracion debe ser un numero entero", "Validacion",JOptionPane.WARNING_MESSAGE);
			duracionValida = false;
		}

		boolean resultado = false;
		if(duracionValida){
			int indiceCombo = cmbPodcaster.getSelectedIndex();
			boolean podcasterSeleccionado = (indiceCombo > 0);

			if(podcasterSeleccionado){
				Podcaster podcaster = podcastersCombo.get(indiceCombo - 1);
				podcast.setPodcaster(podcaster);
				resultado = true;
			}else{
				JOptionPane.showMessageDialog(this, "Selecciona un podcaster", "Validacion",JOptionPane.WARNING_MESSAGE);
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
	private boolean validarFormulario() {
		boolean resultado = true;

		if(txtTitulo.getText().trim().isEmpty()){
			JOptionPane.showMessageDialog(this, "El titulo es obligatorio", "Validacion",JOptionPane.WARNING_MESSAGE);
			resultado = false;
		}
		
		return resultado;
	}

	/**
	 * Selecciona el podcaster correspondiente en el JComboBox.
	 *
	 * @param podcaster podcaster a seleccionar
	 */
	private void seleccionarPodcasterEnCombo(Podcaster podcaster) {
		
		if(podcaster == null){
			cmbPodcaster.setSelectedIndex(0);
		}else{
			int indiceSeleccionado = 0;

			for(int i = 0; i< podcastersCombo.size(); i++){
				if(podcastersCombo.get(i).getIdArtista() == podcaster.getIdArtista()){
					indiceSeleccionado = i + 1;
					break;
				}
			}
			cmbPodcaster.setSelectedIndex(indiceSeleccionado);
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
	private void mostrarPerfil() {
		String mensaje;
		String titulo;
		int tipo ;

		if(controlador == null || controlador.getUsuarioActivo() == null){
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
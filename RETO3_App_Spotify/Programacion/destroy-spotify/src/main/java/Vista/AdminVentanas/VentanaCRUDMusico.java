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
import Modelo.POO.enums.TipoMusico;

public class VentanaCRUDMusico extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNombre;
	private JComboBox<String> cmbTipoMusico;
	private JList<String> listaMusicos;
	private DefaultListModel<String > modeloLista;
	private JButton btnNuevo;
	private JButton btnModificar;
	private JButton btnEliminar;
	private JButton btnLimpiar;
	private JButton  btnAtras;
	private Controlador controlador;
	private ArrayList< Musico> musicosCargados = new ArrayList<>() ;
	private JLabel lblImagenArtista;
	private JTextField txtId ;
	private JTextField txtGenero;
	private JTextField txtImagen;
	private JTextField  txtDescripcion;
	private JTextField txtAnioInicio;


	/**
	 * Constructor con Controlador. Carga los musicos al abrir la ventana
	 *
	 * @param controlador compartido
	 */
	public VentanaCRUDMusico(Controlador controlador) {
		this();
		this.controlador = controlador;
	     cargarMusicos();
	}

	/**
	 * Constructor por defecto. Inicializa y construye todos los componentes visuales.
	 */
	public VentanaCRUDMusico() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaCRUDMusico.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("CRUD Musicos");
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

		JLabel lblTitulo = new JLabel("GESTION DE MUSICOS");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo, BorderLayout.CENTER);

		JLabel lblIconMusic = new JLabel("");
		lblIconMusic.setIcon(new ImageIcon(VentanaCRUDMusico.class.getResource("/images/icones/music.png")));
		lblIconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		JLabel lblIconUser = new JLabel("Admin");
		lblIconUser.setIcon(new ImageIcon(VentanaCRUDMusico.class.getResource("/images/icones/profil.png")));
		lblIconUser.setHorizontalAlignment(SwingConstants.CENTER);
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
		
		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VentanaGestionMusica ventanaGestionMusica = new VentanaGestionMusica(controlador);
				ventanaGestionMusica.setVisible(true);
				dispose();
			}
		});
		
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
		btnPerfil.setIcon(new ImageIcon(VentanaCRUDMusico.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelFooterRight.add(btnPerfil);

//CENTRO -------------------------------------------------------
		JPanel panelCentro = new JPanel(new BorderLayout(0, 0));
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);

		//Formulario
		JPanel panelFormulario = new JPanel(new BorderLayout(0, 10));
		panelFormulario.setBackground(new Color(240, 240, 240));
		panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
		panelFormulario.setPreferredSize(new Dimension(500, 0));
		panelCentro.add(panelFormulario, BorderLayout.CENTER);

		JPanel panelCampos = new JPanel();
		panelCampos.setOpaque(false);
		panelFormulario.add(panelCampos, BorderLayout.NORTH);
		panelCampos.setLayout(new GridLayout(0, 1, 0, 0));

		//ID
		JPanel panelID = new JPanel(new BorderLayout(0, 0));
		panelID.setOpaque(false);
		panelCampos.add(panelID);

		txtId = new JTextField();
		txtId.setFont(new Font("Arial", Font.PLAIN, 13));
		txtId.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		txtId.setEditable(false);
		txtId.setBackground(new Color(220, 220, 220));
		txtId.setForeground(Color.GRAY);
		panelID.add(txtId, BorderLayout.CENTER);

		JLabel lblID = new JLabel("ID:");
		lblID.setPreferredSize(new Dimension(110, 0));
		lblID.setForeground(new Color(51, 153, 102));
		lblID.setFont(new Font("Arial", Font.BOLD, 14));
		panelID.add(lblID, BorderLayout.WEST);

		//NOMBRE
		JPanel panelNombre = new JPanel(new BorderLayout(0, 0));
		panelNombre.setOpaque(false);
		panelCampos.add(panelNombre);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setPreferredSize(new Dimension(110, 0));
		lblNombre.setForeground(new Color(51, 153, 102));
		lblNombre.setFont(new Font("Arial", Font.BOLD, 14));
		panelNombre.add(lblNombre, BorderLayout.WEST);

		txtNombre = new JTextField();
		txtNombre.setFont(new Font("Arial", Font.PLAIN, 13));
		txtNombre.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelNombre.add(txtNombre, BorderLayout.CENTER);

		//GENERO
		JPanel panelGenero = new JPanel(new BorderLayout(0, 0));
		panelGenero.setOpaque(false);
		panelCampos.add(panelGenero);

		JLabel lblGenero = new JLabel("Genero:");
		lblGenero.setPreferredSize(new Dimension(110, 0));
		lblGenero.setForeground(new Color(51, 153, 102));
		lblGenero.setFont(new Font("Arial", Font.BOLD, 14));
		panelGenero.add(lblGenero, BorderLayout.WEST);

		txtGenero = new JTextField();
		txtGenero.setFont(new Font("Arial", Font.PLAIN, 13));
		txtGenero.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelGenero.add(txtGenero, BorderLayout.CENTER);

		//Tipo Musico
		JPanel panelTipo = new JPanel(new BorderLayout(0, 0));
		panelTipo.setOpaque(false);
		JLabel lblTipo = new JLabel("Tipo:");
		lblTipo.setForeground(new Color(51, 153, 102));
		lblTipo.setFont(new Font("Arial", Font.BOLD, 14));
		lblTipo.setPreferredSize(new Dimension(110, 0));
		panelTipo.add(lblTipo, BorderLayout.WEST);

		cmbTipoMusico = new JComboBox<>(new String[]{"SOLISTA", "GRUPO"});
		cmbTipoMusico.setFont(new Font("Arial", Font.BOLD, 13));
		cmbTipoMusico.setForeground(new Color(51, 153, 102));
		cmbTipoMusico.setPreferredSize(new Dimension(220, 30));
		cmbTipoMusico.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelTipo.add(cmbTipoMusico, BorderLayout.CENTER);
		panelCampos.add(panelTipo);

		//IMAGEN
		JPanel panelImg = new JPanel(new BorderLayout(0, 0));
		panelImg.setOpaque(false);
		panelCampos.add(panelImg);

		JLabel lblImagen = new JLabel("Imagen:");
		lblImagen.setPreferredSize(new Dimension(110, 0));
		lblImagen.setForeground(new Color(51, 153, 102));
		lblImagen.setFont(new Font("Arial", Font.BOLD, 14));
		panelImg.add(lblImagen, BorderLayout.WEST);

		txtImagen = new JTextField();
		txtImagen.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargarImagenMusico(txtImagen.getText());
			}
		});
		txtImagen.setFont(new Font("Arial", Font.PLAIN, 13));
		txtImagen.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelImg.add(txtImagen, BorderLayout.CENTER);

		//DESCRIPCION
		JPanel panelDesc = new JPanel(new BorderLayout(0, 0));
		panelDesc.setOpaque(false);
		panelCampos.add(panelDesc);

		JLabel lblDes = new JLabel("Descripcion:");
		lblDes.setPreferredSize(new Dimension(110, 0));
		lblDes.setForeground(new Color(51, 153, 102));
		lblDes.setFont(new Font("Arial", Font.BOLD, 14));
		panelDesc.add(lblDes, BorderLayout.WEST);

		txtDescripcion = new JTextField();
		txtDescripcion.setFont(new Font("Arial", Font.PLAIN, 13));
		txtDescripcion.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelDesc.add(txtDescripcion, BorderLayout.CENTER);

		//ANIO INICIO
		JPanel panelAnio = new JPanel(new BorderLayout(0, 0));
		panelAnio.setOpaque(false);
		panelCampos.add(panelAnio);

		JLabel lblAnio = new JLabel("Año inicio:");
		lblAnio.setPreferredSize(new Dimension(110, 0));
		lblAnio.setForeground(new Color(51, 153, 102));
		lblAnio.setFont(new Font("Arial", Font.BOLD, 14));
		panelAnio.add(lblAnio, BorderLayout.WEST);

		txtAnioInicio = new JTextField();
		txtAnioInicio.setFont(new Font("Arial", Font.PLAIN, 13));
		txtAnioInicio.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelAnio.add(txtAnioInicio, BorderLayout.CENTER);

		//Vista previa imagen
		JPanel panelImagenPrev = new JPanel(new BorderLayout(5, 5));
		panelImagenPrev.setOpaque(false);
		panelImagenPrev.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

		JLabel lblImg = new JLabel("Vista:");
		lblImg.setForeground(new Color(51, 153, 102));
		lblImg.setFont(new Font("Arial", Font.BOLD, 14));
		lblImg.setPreferredSize(new Dimension(110, 0));
		lblImg.setVerticalAlignment(SwingConstants.TOP);
		panelImagenPrev.add(lblImg, BorderLayout.WEST);

		lblImagenArtista = new JLabel();
		lblImagenArtista.setHorizontalAlignment(SwingConstants.CENTER);
		lblImagenArtista.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		lblImagenArtista.setPreferredSize(new Dimension(220, 220));
		lblImagenArtista.setMinimumSize(new Dimension(180, 180));
		panelImagenPrev.add(lblImagenArtista, BorderLayout.CENTER);

		panelFormulario.add(panelImagenPrev, BorderLayout.CENTER);

		//Lista de musicos
		JPanel panelListaWrap = new JPanel(new BorderLayout(0, 0));
		panelListaWrap.setBackground(new Color(245, 255, 250));
		panelListaWrap.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 25));
		panelListaWrap.setPreferredSize(new Dimension(280, 0));
		panelCentro.add(panelListaWrap, BorderLayout.EAST);

		JLabel lblListaTitulo = new JLabel("Musicos");
		lblListaTitulo.setForeground(new Color(51, 153, 102));
		lblListaTitulo.setFont(new Font("Arial", Font.BOLD, 15));
		lblListaTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblListaTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
		panelListaWrap.add(lblListaTitulo, BorderLayout.NORTH);

		modeloLista = new DefaultListModel<>();
		listaMusicos = new JList<>(modeloLista);
		listaMusicos.addListSelectionListener(new ListSelectionListener() {
			@Override
			public void valueChanged(ListSelectionEvent e) {
		        if(!e.getValueIsAdjusting() )  {
		             int idx = listaMusicos.getSelectedIndex();
		            if(idx >=0 && idx< musicosCargados.size()) {
		                Musico msc = musicosCargados.get(idx) ;

		                txtId.setText(String.valueOf(msc.getIdArtista()));

		                if(msc.getNombre() != null) {
		                    txtNombre.setText(msc.getNombre());
		                } else {
		                    txtNombre.setText("");     
		                }

		                if (msc.getGenero() !=null){
		                    txtGenero.setText(msc.getGenero());
		                }else {
		                    txtGenero.setText("");
		                }

		                if (msc.getImagen() != null){
		                    txtImagen.setText(msc.getImagen()) ;
		                } else{
		                   txtImagen.setText("");
		                }

		                if (msc.getDescripcion() !=null) {
		                    txtDescripcion.setText(msc.getDescripcion());
		                }else {
		                    txtDescripcion.setText("");
		                }

		                if(msc.getAnioInicio() > 0){
		                    txtAnioInicio.setText(String.valueOf(msc.getAnioInicio()));
		                }else {
		                    txtAnioInicio.setText("");
		                }

		                if(msc.getTipomusic() != null){
		                    cmbTipoMusico.setSelectedItem(msc.getTipomusic().name());
		                }else {
		                   cmbTipoMusico.setSelectedIndex(0);
		                }

		                cargarImagenMusico(msc.getImagen());
		            }
		        }
		    }
		});
		listaMusicos.setFont(new Font("Arial", Font.PLAIN, 13));
		listaMusicos.setBackground(new Color(240, 255, 240));
		listaMusicos.setForeground(new Color(0, 102, 0));
		listaMusicos.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		panelListaWrap.add(new JScrollPane(listaMusicos), BorderLayout.CENTER);

		//BOTONES
		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
		panelBotones.setBackground(new Color(204, 229, 204));
		panelBotones.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(51, 153, 102)));
		panelBotones.setPreferredSize(new Dimension(0, 55));

		btnNuevo = new JButton("Nuevo");
		btnNuevo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(validarFormulario()) {
			        Musico musico = new Musico();
			        boolean creado = true;
			        
			        try{
			            rellenarMusico(musico);
			        } catch(IllegalArgumentException exp) {
			            JOptionPane.showMessageDialog(null, "Tipo de musico no valido: " + exp.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			            creado = false;
			        }
			        
			        if(creado) {
			            if(controlador.crearMusico(musico)) {
			                JOptionPane.showMessageDialog(null, "Musico creado correctamente");
			                cargarMusicos();
			                limpiarFormulario();
			            } else{
			                JOptionPane.showMessageDialog(null, "No se ha podido crear el musico", "Error", JOptionPane.ERROR_MESSAGE);
			            }
			        }
			    }
			}
		});
		btnNuevo.setPreferredSize(new Dimension(105, 35));
		btnNuevo.setFont(new Font("Arial", Font.BOLD, 12));
		btnNuevo.setForeground(new Color(51, 153, 0));
		panelBotones.add(btnNuevo);

		btnModificar = new JButton("Modificar");
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(txtId.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Selecciona un musico de la lista", "Aviso", JOptionPane.WARNING_MESSAGE);
				} else{
					
					if(validarFormulario()) {
						try{
							Musico musico = new Musico();
							musico.setIdArtista(Integer.parseInt(txtId.getText().trim()));
							rellenarMusico(musico);
							
							if(controlador.modificarMusico(musico)){
								JOptionPane.showMessageDialog(null, "Musico modificado correctamente") ;
								cargarMusicos();
								limpiarFormulario();
								
							}else {
								JOptionPane.showMessageDialog(null, "No se ha podido modificar", "Error", JOptionPane.ERROR_MESSAGE);
							}
						}catch (NumberFormatException ex) {
							JOptionPane.showMessageDialog(null, "ID invalido", "Error", JOptionPane.ERROR_MESSAGE);
						} catch(IllegalArgumentException ex) {
							JOptionPane.showMessageDialog(null, "Tipo de musico no valido: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			}
		});
		btnModificar.setPreferredSize(new Dimension(105, 35));
		btnModificar.setFont(new Font("Arial", Font.BOLD, 12));
		btnModificar.setForeground(new Color(51, 153, 0));
		panelBotones.add(btnModificar);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(txtId.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Selecciona un musico de la lista", "Aviso", JOptionPane.WARNING_MESSAGE);
				}else {
					int opcion = JOptionPane.showConfirmDialog(null,"¿Seguro que quieres borrar este musico?\nTambien se borraran sus albumes y canciones",
							"Confirmar", JOptionPane.YES_NO_OPTION);
					if (opcion == JOptionPane.YES_OPTION) {
						try {
							int id = Integer.parseInt(txtId.getText().trim());
							if(controlador.borrarMusico(id)) {
								JOptionPane.showMessageDialog(null, "Musico borrado.");
								cargarMusicos();
								limpiarFormulario();
							} else{
								JOptionPane.showMessageDialog(null, "No se ha podido borrar.", "Error", JOptionPane.ERROR_MESSAGE);
							}
						}catch(NumberFormatException ex) {
							JOptionPane.showMessageDialog(null, "ID invalido.", "Error", JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			}
		});
		btnEliminar.setForeground(new Color(51, 153, 0));
		btnEliminar.setFont(new Font("Arial", Font.BOLD, 12));
		btnEliminar.setPreferredSize(new Dimension(105, 35));
		panelBotones.add(btnEliminar);

		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limpiarFormulario();
			}
		});
		btnLimpiar.setPreferredSize(new Dimension(105, 35));
		btnLimpiar.setFont(new Font("Arial", Font.BOLD, 12));
		btnLimpiar.setForeground(new Color(51, 153, 0));
		panelBotones.add(btnLimpiar);

		JPanel panelSur = new JPanel(new BorderLayout(0, 0));
		panelSur.add(panelBotones, BorderLayout.NORTH);
		panelSur.add(panelFooter, BorderLayout.SOUTH);
		contentPane.add(panelSur, BorderLayout.SOUTH);
	}

	/**
	 * Carga la lista de musicos desde la base de datos y la muestra en la JList.
	 */
	private void cargarMusicos() {
		modeloLista.clear();
		musicosCargados.clear();

		if (controlador !=null){
			ArrayList<Musico> lstMusicos = controlador.getMusicos();
			if (lstMusicos != null) {
				for(Musico musico : lstMusicos) {
					musicosCargados.add(musico);
					modeloLista.addElement(musico.getIdArtista() + " - " + musico.getNombre());
				}
			}
		}
	}

	/**
	 * Pasa los datos del formulario al objeto Musico.
	 * Lanza IllegalArgumentException si el tipo seleccionado no es un valor valido del enum.
	 *
	 * @param musico Musico a rellenar (puede ser nuevo o existente)
	 */
	private void rellenarMusico(Musico musico) {
		musico.setNombre(txtNombre.getText().trim());
		musico.setGenero(txtGenero.getText().trim());
		musico.setImagen(txtImagen.getText().trim());
		musico.setDescripcion(txtDescripcion.getText().trim());
		String strAnio = txtAnioInicio.getText().trim();
		if(!strAnio.isEmpty()){
			try{
				musico.setAnioInicio(Integer.parseInt(strAnio));
			}catch(NumberFormatException ex){
				JOptionPane.showMessageDialog(this, "El año de inicio debe ser un numero entero", "Validacion",
						JOptionPane.WARNING_MESSAGE);
			}
		}
		String tipo = (String) cmbTipoMusico.getSelectedItem();
		musico.setTipomusic(TipoMusico.valueOf(tipo));
	}

	/**
	 * Valida los campos obligatorios del formulario.
	 *
	 * @return true si el formulario es valido
	 */
	private boolean validarFormulario() {
		boolean valido = true;
		
		if (txtNombre.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "El nombre es obligatorio", "Validacion", JOptionPane.WARNING_MESSAGE);
			valido = false;
		}
		return valido;
	}

	/**
	 * Vacia el formulario y deselecciona la lista.
	 */
	private void limpiarFormulario() {
		txtId.setText("");
		txtNombre.setText("");
		txtGenero.setText("");
		txtImagen.setText("");
		txtDescripcion.setText("");
		txtAnioInicio.setText("");
		cmbTipoMusico.setSelectedIndex(0);
		listaMusicos.clearSelection();

		if (lblImagenArtista !=null) {
			lblImagenArtista.setIcon(null);
			lblImagenArtista.setText("") ;
		}
	}

	/**
	 * Carga la imagen del musico en el JLabel y la escala.
	 * Prueba varias rutas posibles para ser robusto frente a como este
	 * almacenado el nombre de imagen en la base de datos.
	 *
	 * @param nombreImagen Nombre del fichero o ruta del recurso
	 */
	private void cargarImagenMusico(String nombreImagen) {
		
		if (lblImagenArtista !=null) {
			if (nombreImagen != null && !nombreImagen.trim().isEmpty()) {

				String soloNombre = nombreImagen.trim();
				int barra = Math.max(soloNombre.lastIndexOf('/'), soloNombre.lastIndexOf('\\'));
				if(barra >= 0){
					soloNombre = soloNombre.substring(barra + 1);
				}

				String ruta1 = "/images/musicos/" + soloNombre;
				String ruta2 ="/images/musicos/" + nombreImagen;

				java.net.URL url = VentanaCRUDMusico.class.getResource(ruta1);
				if (url ==null) {
					url = VentanaCRUDMusico.class.getResource(ruta2);
				}

				if(url != null) {
					try{
						ImageIcon icon = new ImageIcon(url);
						Image scaled = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
						lblImagenArtista.setIcon(new ImageIcon(scaled));
						lblImagenArtista.setText("");
					} catch (Exception exp) {
						lblImagenArtista.setIcon(null);
						lblImagenArtista.setText("Error");
					}
				}else{
					lblImagenArtista.setIcon(null);
					lblImagenArtista.setText("Sin imagen");
				}

			} else{
				lblImagenArtista.setIcon(null);
				lblImagenArtista.setText("Sin imagen") ;
			}
		}
	}

	/**
	 * Muestra el perfil del administrador activo.
	 */
	private void mostrarPerfil(){
		String mensaje ;
		String titulo ;
		int tipo ;

		if (controlador == null || controlador.getUsuarioActivo()== null) {
			mensaje = "No hay sesion activa";
			titulo = "Error";
			tipo = JOptionPane.ERROR_MESSAGE;
		} else {
			Usuario admin = controlador.getUsuarioActivo();
			mensaje = "Usuario: " + admin.getUsername() + "\nNombre: " + admin.getNombre() + " " + admin.getApellido()
					+ "\nIdioma: " + admin.getIdioma() + "\nTipo: ADMINISTRADOR";
			titulo = "Perfil de Administrador";
			tipo = JOptionPane.INFORMATION_MESSAGE;
		}

		JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
	}
}
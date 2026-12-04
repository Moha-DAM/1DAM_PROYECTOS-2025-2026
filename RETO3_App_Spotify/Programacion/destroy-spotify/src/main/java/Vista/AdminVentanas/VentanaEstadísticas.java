package Vista.AdminVentanas;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import Controlador.Controlador;
import Modelo.POO.*;
import Vista.ClienteVentanas.VentanaMenu;
import Vista.ClienteVentanas.VentanaReproduccionCancion;

public class VentanaEstadísticas extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private DefaultTableModel modelo;
	private Controlador controlador;
	private JLabel lblUsuarioHeader;
	private String tipoActual;
	private JComboBox<String> comboSemana;
	private JComboBox<String> comboMes;
	private JComboBox<String> comboAnio;

	/**
	 * Constructor con tipo. Inicializa y construye todos los componentes visuales.
	 *
	 * @param tipo tipo de estadistica
	 */
	public VentanaEstadísticas(String tipo) {
		this.tipoActual = tipo;
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Ventana Estadísticas");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 1000, 750);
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

		JLabel lblTitulo = new JLabel(tipo.toUpperCase());
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo);

		JLabel lblIconMusic = new JLabel("");
		lblIconMusic.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/music.png")));
		lblIconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		lblUsuarioHeader = new JLabel("Admin");
		lblUsuarioHeader.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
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
				VentanaMenuEstadisticas ventanaMenuEstadisticas = new VentanaMenuEstadisticas(controlador);
				ventanaMenuEstadisticas.setVisible(true);
				dispose();
			}
		});
		btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
		btnAtras.setForeground(new Color(51, 153, 0));
		btnAtras.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/iconAtras (1).png")));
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
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

		JPanel panelFiltros = new JPanel();
		panelFiltros.setBorder(new EmptyBorder(20, 20, 10, 20));
		panelFiltros.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 5));
		panelCentro.add(panelFiltros, BorderLayout.NORTH);

		JLabel lblFiltrar = new JLabel("Filtrar por:");
		lblFiltrar.setFont(new Font("Arial", Font.BOLD, 15));
		lblFiltrar.setForeground(new Color(0, 100, 0));
		panelFiltros.add(lblFiltrar);

		JLabel lblSemana = new JLabel("Semana:");
		lblSemana.setFont(new Font("Arial", Font.BOLD, 15));
		lblSemana.setForeground(new Color(0, 100, 0));
		panelFiltros.add(lblSemana);

		String[] semanas = new String[53];
		semanas[0] = "Todas";
			for (int i = 1; i<= 52; i++) {
			semanas[i] = String.valueOf(i);
		}

		comboSemana = new JComboBox<>();
		comboSemana.setFont(new Font("Arial", Font.BOLD, 10));
		comboSemana.setForeground(new Color(0, 100, 0));
		comboSemana.setModel(new DefaultComboBoxModel<>(semanas));
		comboSemana.setPreferredSize(new Dimension(110, 30));
		panelFiltros.add(comboSemana);

		JLabel lblMes = new JLabel("Mes:");
		lblMes.setFont(new Font("Arial", Font.BOLD, 15));
		lblMes.setForeground(new Color(0, 100, 0));
		panelFiltros.add(lblMes);

		 String[] meses ={ "Todos", "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
				"Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre" };

		comboMes = new JComboBox<>();
		comboMes.setFont(new Font("Arial", Font.BOLD, 10));
		comboMes.setForeground(new Color(0, 100, 0));
		comboMes.setModel(new DefaultComboBoxModel<>(meses));
		comboMes.setPreferredSize(new Dimension(110, 30));
		panelFiltros.add(comboMes);

		JLabel lblAnio = new JLabel("Anio:");
		lblAnio.setFont(new Font("Arial", Font.BOLD, 15));
		lblAnio.setForeground(new Color(0, 100, 0));
		panelFiltros.add(lblAnio);

		int anioActual = java.time.LocalDate.now().getYear();
		int totalAnios = anioActual - 2020 + 2;
		String[] anios = new String[totalAnios];
		anios[0] = "Todos";
			for (int i = 1; i< totalAnios; i++ ) {
			anios[i] = String.valueOf(2020 + i - 1 );
		}

		comboAnio = new JComboBox<>();
		comboAnio.setFont(new Font("Arial", Font.BOLD, 10));
		comboAnio.setForeground(new Color(0, 100, 0));
		comboAnio.setModel(new DefaultComboBoxModel<>(anios));
		comboAnio.setPreferredSize(new Dimension(110, 30));
		panelFiltros.add(comboAnio);

		JLabel lblExportar = new JLabel("Exportar a Fichero");
		lblExportar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				exportarTablaAFichero();
			}
		});
		lblExportar.setIcon(new ImageIcon(VentanaReproduccionCancion.class.getResource("/images/icones/exportar.png")));
		lblExportar.setFont(new Font("Arial", Font.BOLD, 15));
		lblExportar.setForeground(new Color(0, 100, 0));
		lblExportar.setHorizontalAlignment(SwingConstants.RIGHT);
		lblExportar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		panelFiltros.add(Box.createHorizontalStrut(30));
		panelFiltros.add(lblExportar);

		JPanel panelCardsCenter = new JPanel();
		panelCardsCenter.setBorder(new EmptyBorder(20, 20, 20, 20));
		panelCentro.add(panelCardsCenter, BorderLayout.CENTER);
		panelCardsCenter.setLayout(new BoxLayout(panelCardsCenter, BoxLayout.Y_AXIS));

		JPanel panelTabla = new JPanel();
		panelTabla.setBorder(new LineBorder(new Color(0, 128, 0)));
		panelTabla.setBackground(new Color(240, 240, 240));
		panelTabla.setPreferredSize(new Dimension(750, 450));
		panelTabla.setMaximumSize(new Dimension(750, 450));
		panelTabla.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelTabla.setLayout(new BorderLayout(0, 0));
		panelCardsCenter.add(panelTabla);

		String[] columnas = { "Posicion", "Musico", "Cancion", "Reproducciones" };
		modelo = new DefaultTableModel(columnas, 0) {
			private static final long serialVersionUID = 1L;
			public boolean isCellEditable(int row, int column) {
				boolean resultado = false;
				return resultado;
			}
		};

		JTable tabla = new JTable(modelo);
		tabla.setRowHeight(30);
		tabla.setFont(new Font("Arial", Font.PLAIN, 14));
		tabla.setForeground(Color.BLACK);
		tabla.setBackground(Color.WHITE);
		tabla.setGridColor(new Color(0, 128, 0));
		tabla.setSelectionBackground(new Color(153, 204, 153));
		tabla.setSelectionForeground(Color.BLACK);

		JTableHeader headerTabla = tabla.getTableHeader();
		headerTabla.setFont(new Font("Arial", Font.BOLD, 14));
		headerTabla.setForeground(new Color(0, 100, 0));
		headerTabla.setBackground(new Color(220, 240, 220));

		JScrollPane scrollPane = new JScrollPane(tabla);
		scrollPane.setBorder(null);
		scrollPane.getViewport().setBackground(Color.WHITE);
		panelTabla.add(scrollPane, BorderLayout.CENTER);

		
		ActionListener listenerFiltro = new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargarDatos(tipoActual);
			}
		};
		comboSemana.addActionListener(listenerFiltro);
		comboMes.addActionListener(listenerFiltro);
		comboAnio.addActionListener(listenerFiltro);

		cargarDatos(tipo);
	}

	/**
	 * Establece el controlador y recarga los datos reales de la BD.
	 *
	 * @param controlador controlador compartido
	 */
	public void setControlador(Controlador controlador) {
		this.controlador = controlador;

		if(controlador !=null && controlador.getUsuarioActivo() !=null){
		    lblUsuarioHeader.setText(controlador.getUsuarioActivo().getNombre());
		}

		cargarDatos(tipoActual);
	}

	/**
	 * Rellena la tabla con datos de la BD segun el tipo de estadistica
	 * y actualiza las cabeceras de las columnas.
	 *
	 * @param tipo tipo de estadistica seleccionada
	 */
	private void cargarDatos(String tipo) {
		modelo.setRowCount(0);
		actualizarCabeceras(tipo);

		if(controlador ==null){
			modelo.addRow(new Object[] { "-", "Sin sesion", "-", "0" });
		}else{
			if(tipo.equals("Top Canciones escuchadas")){
				cargarTopCanciones();
			}else if(tipo.equals("Top Podcasts Escuchados")){
				cargarTopPodcasts();
			}else if(tipo.equals("Top Musicos Escuchados")){
				cargarTopMusicos();
			}else if(tipo.equals("Top Playlist")){
				cargarTopPlaylists();
			}
		}
	}

	/**
	 * Cambia los nombres de las columnas de la tabla segun el tipo de
	 * estadistica para que la cabecera describa el dato mostrado.
	 *
	 * @param tipo tipo de estadistica
	 */
	private void actualizarCabeceras(String tipo) {
		String[] cabeceras;

		if(tipo.equals("Top Canciones escuchadas")){
			cabeceras = new String[] { "Posicion", "Musico", "Cancion", "Reproducciones" };
		}else if(tipo.equals("Top Podcasts Escuchados")){
			cabeceras = new String[] { "Posicion", "Podcaster", "Podcast", "Reproducciones" };
		}else if(tipo.equals("Top Musicos Escuchados")){
			cabeceras = new String[] { "Posicion", "Musico", "Genero", "Reproducciones" };
		}else if(tipo.equals("Top Playlist")){
			cabeceras = new String[] { "Posicion", "Usuario", "Playlist", "Nr canciones" };
		}else{
			cabeceras = new String[] { "Posicion", "Musico", "Cancion", "Reproducciones" };
		}

		modelo.setColumnIdentifiers(cabeceras) ;
	}

	/**
	 * Top canciones por numero de reproducciones (de mayor a menor) aplicando
	 * los filtros de anio/mes/semana sobre la fecha de cada reproduccion.
	 */
	private void cargarTopCanciones() {
		ArrayList<Cancion > lstCanciones = controlador.getTodasCanciones();

		if(lstCanciones !=null && !lstCanciones.isEmpty()){
			HashMap<Integer, Musico> mapaArtistas = new HashMap<>();
			ArrayList<Album> lstAlbumes = controlador.getTodosAlbumes();

			if(lstAlbumes !=null){
				for (Album album : lstAlbumes) {
					mapaArtistas.put(album.getIdAlbum(), album.getMusico());
				}
			}

			final int anio = getAnioFiltro();
			final int mes = getMesFiltro();
			final int semana = getSemanaFiltro();

			final HashMap<Integer, Integer> mapaReproducciones = new HashMap<>();
			for (Cancion cancion : lstCanciones){
				mapaReproducciones.put(cancion.getIdAudio(),
				controlador.getReproduccionesFiltradas(cancion.getIdAudio(), anio, mes, semana));
			}

			Collections.sort(lstCanciones, new Comparator<Cancion>() {
				public int compare(Cancion cancionA, Cancion cancionB) {
					int resultado = Integer.compare(
					mapaReproducciones.get(cancionB.getIdAudio()),
					mapaReproducciones.get(cancionA.getIdAudio()));
					
				return resultado;
				}
			});

			int posicion = 1;
			for (Cancion cancion : lstCanciones){
				String artista = "-";

				if(cancion.getAlbum() !=null){
					Musico musico = mapaArtistas.get(cancion.getAlbum().getIdAlbum());

					if(musico !=null && musico.getNombre() !=null){
						artista = musico.getNombre();
					}
				}

				int reproducciones = mapaReproducciones.get(cancion.getIdAudio());
				modelo.addRow(new Object[] { posicion, artista, cancion.getTitulo(), reproducciones });
				posicion++;
			}
		}
	}

	/**
	 * Top podcasts por numero de reproducciones aplicando los filtros
	 * de anio/mes/semana.
	 */
	private void cargarTopPodcasts() {
		ArrayList<Podcast> lstPodcasts = controlador.getTodosPodcasts();

		if(lstPodcasts !=null && !lstPodcasts.isEmpty()){
			final int anio = getAnioFiltro();
			final int mes = getMesFiltro();
			final int semana = getSemanaFiltro();

			final HashMap<Integer, Integer> mapaReproducciones = new HashMap<>();
			for (Podcast podcast : lstPodcasts ) {
				mapaReproducciones.put(podcast.getIdAudio(),
				controlador.getReproduccionesFiltradas(podcast.getIdAudio(), anio, mes, semana));
			}

			Collections.sort(lstPodcasts, new Comparator<Podcast>(){
				public int compare(Podcast podcastA, Podcast podcastB) {
					int resultado = Integer.compare(
					mapaReproducciones.get(podcastB.getIdAudio()),
					mapaReproducciones.get(podcastA.getIdAudio()));
					
				return resultado;
				}
			});

			int posicion = 1;
			for (Podcast podcast : lstPodcasts){
				String podcaster = "-";

				if(podcast.getPodcaster() !=null){
					podcaster = podcast.getPodcaster().getNombre();
				}

				int reproducciones = mapaReproducciones.get(podcast.getIdAudio());
				modelo.addRow(new Object[] { posicion, podcaster, podcast.getTitulo(), reproducciones });
				posicion++;
			}
		}
	}

	/**
	 * Top musicos por numero total de reproducciones, aplicando filtros de
	 * anio/mes/semana. Toda la logica se hace en una sola consulta SQL con
	 * JOIN + GROUP BY.
	 */
	private void cargarTopMusicos() {
		final int anio = getAnioFiltro();
		final int mes = getMesFiltro();
		final int semana = getSemanaFiltro();

		ArrayList<Object[]> lstFilas = controlador.getTopMusicosFiltrado(anio, mes, semana);

		if(lstFilas !=null && !lstFilas.isEmpty()){
			int posicion = 1;
			for(Object[] fila : lstFilas ){
				Musico musico = (Musico) fila[0];
				Integer reproducciones = (Integer) fila[1];
				modelo.addRow(new Object[] { posicion, musico.getNombre(), musico.getGenero(), reproducciones });
				posicion++;
			}
		}
	}

	/**
	 * Top playlists globales por numero de canciones, aplicando los filtros
	 * de Semana / Mes / Anio sobre la fecha de creacion.
	 */
	private void cargarTopPlaylists() {
		ArrayList<Playlist > lstPlaylists = controlador.getTodasPlaylists();

		if(lstPlaylists ==null || lstPlaylists.isEmpty()){
			modelo.addRow(new Object[] { "-", "Sin playlists", "-", 0 });
		}else{
			ArrayList<Playlist > lstFiltradas = new ArrayList<>();
			
			for (Playlist playlist : lstPlaylists){
				if(pasaFiltroFecha(playlist.getFechaCreacion())){
					lstFiltradas.add(playlist);
				}
			}

			if(lstFiltradas.isEmpty()){
				modelo.addRow(new Object[] { "-", "Sin resultados", "-", 0 });
			}else{
				Collections.sort(lstFiltradas, new Comparator<Playlist>() {
					public int compare(Playlist playlistA, Playlist playlistB) {
						
						int numCancionesA;
						if(playlistA.getCanciones() ==null) {
						    numCancionesA = 0;
						} else {
						    numCancionesA =playlistA.getCanciones().size();
						}

						int numCancionesB;
						if(playlistB.getCanciones() ==null){
						    numCancionesB = 0;
						}else{
						    numCancionesB = playlistB.getCanciones().size();
						}
						
						int resultado =Integer.compare(numCancionesB, numCancionesA);
						
					return resultado;
					}
				});

				int posicion = 1;
				for(Playlist playlist : lstFiltradas){
					String usuario = "-";

					if(playlist.getCliente() !=null && playlist.getCliente().getNombre() !=null){
						usuario = playlist.getCliente().getNombre();
					}

					int numCanciones;
					if (playlist.getCanciones() ==null) {
					    numCanciones = 0;
					}else{
					    numCanciones =playlist.getCanciones().size();
					}
					
					modelo.addRow(new Object[] { posicion, usuario, playlist.getTitulo(), numCanciones });
					posicion++;
				}
			}
		}
	}

	/**
	 * Comprueba si una fecha pasa los filtros activos de Semana/Mes/Anio.
	 * Si todos los combos estan en "Todos/Todas", siempre devuelve true.
	 *
	 * @param fecha fecha a comprobar (puede ser null)
	 * @return true si pasa los filtros
	 */
	private boolean pasaFiltroFecha(java.time.LocalDate fecha) {
		boolean resultado;

		if(fecha ==null){
			resultado = sinFiltros();
		}else{
			resultado = true;

			String anioSel = (String) comboAnio.getSelectedItem();
			if(anioSel !=null && !anioSel.equals("Todos")){
				try{
					int anio = Integer.parseInt(anioSel);
					if(fecha.getYear() != anio){
						resultado =false;
					}
				}catch(NumberFormatException ex) {
				}
			}

			String mesSel = (String) comboMes.getSelectedItem();
			if(resultado && mesSel !=null && !mesSel.equals("Todos")){
				int mes = mesDelNombre(mesSel);
				if(mes > 0 && fecha.getMonthValue() != mes){
					resultado =false;
				}
			}

			String semSel = (String) comboSemana.getSelectedItem();
			if(resultado && semSel !=null && !semSel.equals("Todas")){
				try{
					int semana = Integer.parseInt(semSel);
					int semanaFecha = fecha.get(java.time.temporal.WeekFields.ISO.weekOfWeekBasedYear());
					if(semanaFecha != semana){
						resultado = false;
					}
				}catch(NumberFormatException ex) {
				}
			}
		}

	return resultado;
	}

	/**
	 * Devuelve el anio seleccionado en el combo o 0 si esta en "Todos".
	 *
	 * @return anio seleccionado o 0
	 */
	private int getAnioFiltro() {
		String valor = (String) comboAnio.getSelectedItem();
		int resultado;

		if(valor ==null || valor.equals("Todos")){
			resultado = 0;
		}else{
			try{
				resultado = Integer.parseInt(valor);
			}catch(NumberFormatException ex) {
				resultado = 0;
			}
		}

	return resultado;
	}

	/**
	 * Devuelve el mes seleccionado (1-12) o 0 si esta en "Todos".
	 *
	 * @return mes seleccionado o 0
	 */
	private int getMesFiltro() {
		String valor = (String) comboMes.getSelectedItem();
		int resultado;

		if(valor ==null || valor.equals("Todos")){
			resultado = 0;
		}else{
			resultado = mesDelNombre(valor);
		}

	return resultado;
	}

	/**
	 * Devuelve la semana ISO seleccionada (1-52) o 0 si esta en "Todas".
	 *
	 * @return semana seleccionada o 0
	 */
	private int getSemanaFiltro() {
		String valor = (String) comboSemana.getSelectedItem();
		int resultado;

		if(valor ==null || valor.equals("Todas")){
			resultado = 0;
		}else{
			try{
				resultado = Integer.parseInt(valor);
			}catch(NumberFormatException ex) {
				resultado = 0;
			}
		}

	return resultado;
	}

	/**
	 * Comprueba si todos los combos estan en su opcion "Todos".
	 *
	 * @return true si no hay ningun filtro activo
	 */
	private boolean sinFiltros() {
		
		String semana = (String) comboSemana.getSelectedItem();
		String mes = (String) comboMes.getSelectedItem();
		String anio =(String) comboAnio.getSelectedItem();
		
		boolean resultado ="Todas".equals(semana) && "Todos".equals(mes) && "Todos".equals(anio);
		
	return resultado;
	}

	/**
	 * Convierte un nombre de mes en su numero (1-12) o 0 si no coincide.
	 *
	 * @param nombre nombre del mes
	 * @return numero del mes o 0
	 */
	private int mesDelNombre(String nombre) {
		String[] meses = { "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
				"Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre" };
		
		int resultado = 0;
		for(int i = 0; i< meses.length; i++) {
			
			if(meses[i].equalsIgnoreCase(nombre)){
				resultado = i + 1;
			}
		}
	return resultado;
	}

	/**
	 * Exporta la tabla actual a un fichero .txt elegido por el usuario.
	 * Cada fila se escribe separada por punto y coma (formato CSV simple).
	 */
	private void exportarTablaAFichero() {
		
		if(controlador == null) {
			JOptionPane.showMessageDialog(this, "No hay sesion activa", "Error", JOptionPane.ERROR_MESSAGE);
		} else if(modelo == null || modelo.getRowCount() == 0) {
			JOptionPane.showMessageDialog(this, "No hay datos en la tabla para exportar", "Exportar", JOptionPane.WARNING_MESSAGE);
		} else {
			int numColumnas = modelo.getColumnCount();
			String[] columnas = new String[numColumnas];
			
			for(int col = 0; col < numColumnas; col++) {
				columnas[col] = modelo.getColumnName(col);
			}
			
			ArrayList<Object[]> filas = new ArrayList<>();
			for(int fila = 0; fila < modelo.getRowCount(); fila++) {
				Object[] filaDatos = new Object[numColumnas];
				for(int col = 0; col < numColumnas; col++) {
					filaDatos[col] = modelo.getValueAt(fila, col);
				}
				filas.add(filaDatos);
			}
			try {
				controlador.exportarEstadisticasAFichero(tipoActual, columnas, filas);
				JOptionPane.showMessageDialog(this, "Fichero exportado correctamente en carpeta 'Fichero'",
						"Exportar", JOptionPane.INFORMATION_MESSAGE);
			} catch(Exception ex) {
				JOptionPane.showMessageDialog(this, "Error al exportar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		}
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
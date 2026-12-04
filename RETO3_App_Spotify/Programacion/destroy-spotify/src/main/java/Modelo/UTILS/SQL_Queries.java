package Modelo.UTILS;

/**
 * Constantes con las consultas SQL y llamadas a procedimientos almacenados.
 */
public class SQL_Queries {
	
//USUARIO--------------------------------------------------------------------

	public static final String SELECT_USUARIO_LOGIN =
			"SELECT * FROM usuario WHERE username = ? AND password = ?";

	public static final String SELECT_USUARIO_BY_ID =
			"SELECT * FROM usuario WHERE id_usuario = ?";

	public static final String SELECT_USUARIO_BY_USERNAME =
			"SELECT 1 FROM usuario WHERE username = ?";

	public static final String SELECT_TODOS_USUARIOS =
			"SELECT * FROM usuario";

	public static final String CALL_REGISTRAR_CLIENTE =
			"{CALL registrar_cliente(?, ?, ?, ?, ?, ?, ?, ?)}";

	public static final String CALL_MODIFICAR_USUARIO =
			"{CALL modificar_usuario(?, ?, ?, ?, ?)}";

	public static final String CALL_ACTIVAR_PREMIUM =
			"{CALL activar_premium(?, ?)}";

	
//ARTISTA-------------------------------------------------------------------------------

	public static final String SELECT_TODOS_ARTISTAS =
			"SELECT * FROM artista ORDER BY nombre";

	public static final String SELECT_ARTISTA_BY_ID =
			"SELECT * FROM artista WHERE id_artista = ?";

	public static final String SELECT_ARTISTA_BY_NOMBRE =
			"SELECT * FROM artista WHERE nombre LIKE ? ORDER BY nombre";

	public static final String SELECT_MUSICOS =
			"SELECT * FROM artista WHERE tipo = 'MUSICO' ORDER BY nombre";

	public static final String SELECT_PODCASTERS =
			"SELECT * FROM artista WHERE tipo = 'PODCASTER' ORDER BY nombre";

	public static final String GET_ULTIMO_ID_ARTISTA =
			"SELECT MAX(id_artista) FROM artista";

	public static final String CALL_INSERTAR_ARTISTA =
			"{CALL insertar_artista(?, ?, ?, ?, ?, ?, ?)}";

	public static final String CALL_MODIFICAR_ARTISTA =
			"{CALL modificar_artista(?, ?, ?, ?, ?, ?, ?)}";

	public static final String CALL_BORRAR_ARTISTA =
			"{CALL borrar_artista(?)}";

//ALBUM-------------------------------------------------------------------------------------------

	public static final String SELECT_TODOS_ALBUMES =
			"SELECT * FROM album ORDER BY titulo";

	public static final String SELECT_ALBUM_BY_ID =
			"SELECT * FROM album WHERE id_album = ?";

	public static final String SELECT_TODOS_ALBUMES_CON_ARTISTA =
			"SELECT al.*, ar.nombre AS nombre_artista "
			+ "FROM album al "
			+ "JOIN artista ar ON al.id_artista = ar.id_artista "
			+ "ORDER BY al.titulo";

	public static final String SELECT_ALBUM_BY_ID_CON_ARTISTA =
			"SELECT al.*, ar.nombre AS nombre_artista "
			+ "FROM album al "
			+ "JOIN artista ar ON al.id_artista = ar.id_artista "
			+ "WHERE al.id_album = ?";

	public static final String SELECT_ALBUMES_POR_ARTISTA =
			"SELECT al.*, ar.nombre AS nombre_artista "
			+ "FROM album al "
			+ "JOIN artista ar ON al.id_artista = ar.id_artista "
			+ "WHERE al.id_artista = ?";

	public static final String CALL_INSERTAR_ALBUM =
			"{CALL insertar_album(?, ?, ?, ?, ?, ?)}";

	public static final String CALL_MODIFICAR_ALBUM =
			"{CALL modificar_album(?, ?, ?, ?, ?, ?)}";

	public static final String MODIFICAR_ALBUM_SET_ID_ARTISTA =
			"UPDATE album SET id_artista = ? WHERE id_album = ?";

	public static final String CALL_BORRAR_ALBUM =
			"{CALL borrar_album(?)}";

	
//AUDIO-----------------------------------------------------------------------------

	public static final String SELECT_TIPO_AUDIO =
			"SELECT tipo FROM audio WHERE id_audio = ?";

	public static final String UPDATE_ARCHIVO_AUDIO =
			"UPDATE audio SET archivo_audio = ? WHERE id_audio = ?";

	
//CANCION------------------------------------------------------------------------------------

	public static final String SELECT_TODAS_CANCIONES =
			"SELECT au.*, c.id_album "
			+ "FROM audio au "
			+ "JOIN cancion c ON au.id_audio = c.id_audio "
			+ "ORDER BY au.titulo";

	public static final String SELECT_CANCION_BY_ID =
			"SELECT au.*, c.id_album "
			+ "FROM audio au "
			+ "JOIN cancion c ON au.id_audio = c.id_audio "
			+ "WHERE au.id_audio = ?";

	public static final String SELECT_CANCIONES_POR_ALBUM =
			"SELECT au.*, c.id_album "
			+ "FROM audio au "
			+ "JOIN cancion c ON au.id_audio = c.id_audio "
			+ "WHERE c.id_album = ? "
			+ "ORDER BY au.titulo";

	public static final String SELECT_INVITADOS =
			"SELECT id_artista FROM cancion_artista_invitado WHERE id_cancion = ?";

	public static final String INSERT_INVITADO =
			"INSERT INTO cancion_artista_invitado(id_cancion, id_artista) VALUES (?, ?)";

	public static final String CALL_INSERTAR_CANCION =
			"{CALL insertar_cancion(?, ?, ?, ?)}";

	public static final String CALL_MODIFICAR_CANCION =
			"{CALL modificar_cancion(?, ?, ?, ?, ?)}";

	public static final String CALL_BORRAR_CANCION =
			"{CALL borrar_cancion(?)}";
	

//PODCAST----------------------------------------------------------------------

	public static final String SELECT_TODOS_PODCASTS =
			"SELECT au.*, p.id_podcaster, p.colaboradores "
			+ "FROM audio au "
			+ "JOIN podcast p ON au.id_audio = p.id_audio "
			+ "ORDER BY au.titulo";

	public static final String SELECT_PODCAST_BY_ID =
			"SELECT au.*, p.id_podcaster, p.colaboradores "
			+ "FROM audio au "
			+ "JOIN podcast p ON au.id_audio = p.id_audio "
			+ "WHERE au.id_audio = ?";

	public static final String SELECT_PODCASTS_POR_PODCASTER =
			"SELECT au.*, p.id_podcaster, p.colaboradores "
			+ "FROM audio au "
			+ "JOIN podcast p ON au.id_audio = p.id_audio "
			+ "WHERE p.id_podcaster = ? "
			+ "ORDER BY au.titulo";

	public static final String CALL_INSERTAR_PODCAST =
			"{CALL insertar_podcast(?, ?, ?, ?, ?)}";

	public static final String CALL_MODIFICAR_PODCAST =
			"{CALL modificar_podcast(?, ?, ?, ?, ?, ?)}";

	public static final String CALL_BORRAR_PODCAST =
			"{CALL borrar_podcast(?)}";

	
//PLAYLIST-----------------------------------------------------------------------------

	public static final String SELECT_TODAS_PLAYLISTS =
			"SELECT * FROM playlist ORDER BY fecha_creacion DESC";

	public static final String SELECT_PLAYLIST_BY_ID =
			"SELECT * FROM playlist WHERE id_playlist = ?";

	public static final String SELECT_PLAYLISTS_POR_USUARIO =
			"SELECT * FROM playlist WHERE id_usuario = ? ORDER BY fecha_creacion DESC";

	public static final String SELECT_PLAYLIST_BY_USUARIO_NOMBRE =
			"SELECT id_playlist FROM playlist WHERE id_usuario = ? AND titulo = ?";

	public static final String SELECT_PLAYLIST_BY_USUARIO_TITULO =
			"SELECT * FROM playlist WHERE id_usuario = ? AND titulo = ?";

	public static final String COUNT_PLAYLISTS_USUARIO =
			"SELECT COUNT(*) FROM playlist WHERE id_usuario = ?";

	public static final String COUNT_CANCIONES_PLAYLIST =
			"SELECT COUNT(*) FROM playlist_cancion WHERE id_playlist = ?";

	public static final String SELECT_CANCIONES_PLAYLIST =
			"SELECT id_cancion FROM playlist_cancion WHERE id_playlist = ?";

	
	public static final String SELECT_PODCASTS_PLAYLIST =
			"SELECT pc.id_cancion FROM playlist_cancion pc "
			+ "JOIN podcast p ON pc.id_cancion = p.id_audio "
			+ "WHERE pc.id_playlist = ?";

	public static final String SELECT_CANCION_EXISTE_PLAYLIST =
			"SELECT 1 FROM playlist_cancion WHERE id_playlist = ? AND id_cancion = ?";

	public static final String INSERT_CANCION_PLAYLIST =
			"INSERT INTO playlist_cancion (id_playlist, id_cancion) VALUES (?, ?)";

	public static final String CALL_CREAR_PLAYLIST =
			"{CALL crear_playlist(?, ?)}";

	public static final String CALL_BORRAR_PLAYLIST =
			"{CALL borrar_playlist(?)}";

	public static final String CALL_AGREGAR_CANCION_PLAYLIST =
			"{CALL agregar_cancion_playlist(?, ?)}";

	public static final String CALL_QUITAR_CANCION_PLAYLIST =
			"{CALL quitar_cancion_playlist(?, ?)}";

//FAVORITOS----------------------------------------------------------------------

	public static final String SELECT_ES_FAVORITO =
			"SELECT 1 FROM favoritos WHERE id_usuario = ? AND id_cancion = ?";

	public static final String SELECT_FAVORITOS_USUARIO =
			"SELECT id_cancion FROM favoritos WHERE id_usuario = ?";

	
	public static final String SELECT_PODCASTS_FAVORITOS_USUARIO =
			"SELECT f.id_cancion FROM favoritos f "
			+ "JOIN podcast p ON f.id_cancion = p.id_audio "
			+ "WHERE f.id_usuario = ?";


	public static final String INSERT_FAVORITO =
			"INSERT INTO favoritos (id_usuario, id_cancion) VALUES (?, ?)";

	public static final String CALL_MARCAR_FAVORITO =
			"{CALL marcar_favorito(?, ?)}";

	public static final String CALL_QUITAR_FAVORITO =
			"{CALL quitar_favorito(?, ?)}";
	

//REPRODUCCION----------------------------------------------------------------

	public static final String CALL_REGISTRAR_REPRODUCCION =
			"{CALL registrar_reproduccion(?, ?)}";

	public static final String COUNT_REPRODUCCIONES_AUDIO =
			"SELECT COUNT(*) FROM reproduccion WHERE id_audio = ?";

	/** 
	 * Cuenta reproducciones con filtros opcionales de ano, mes y semana. Pasa 0 para ignorar un filtro. 
	 * */
	public static final String COUNT_REPRODUCCIONES_AUDIO_FILTRADO =
			"SELECT COUNT(*) FROM reproduccion "
			+ "WHERE id_audio = ? "
			+ "  AND (? = 0 OR YEAR(fecha) = ?) "
			+ "  AND (? = 0 OR MONTH(fecha) = ?) "
			+ "  AND (? = 0 OR WEEK(fecha, 3) = ?)";

	public static final String SELECT_REPRODUCCIONES_POR_FECHA =
			"SELECT DATE(fecha) AS dia, COUNT(*) AS num "
			+ "FROM reproduccion "
			+ "WHERE DATE(fecha) BETWEEN ? AND ? "
			+ "GROUP BY DATE(fecha) "
			+ "ORDER BY dia";

	public static final String SELECT_REPRODUCCIONES_ARTISTA =
			"SELECT COUNT(r.id_reproduccion) AS total "
			+ "FROM artista ar "
			+ "JOIN album al ON ar.id_artista = al.id_artista "
			+ "JOIN cancion c ON al.id_album = c.id_album "
			+ "JOIN reproduccion r ON c.id_audio = r.id_audio "
			+ "WHERE ar.id_artista = ?";
	

//ESTADISTICAS---------------------------------------------------------------------------------------------

	public static final String SELECT_TOP_CANCIONES =
			"SELECT titulo, reproducciones FROM vista_top_canciones LIMIT ?";

	public static final String SELECT_TOP_PODCASTS =
			"SELECT titulo, reproducciones FROM vista_top_podcasts LIMIT ?";

	public static final String SELECT_TOP_ARTISTAS =
			"SELECT nombre AS titulo, reproducciones FROM vista_top_artistas LIMIT ?";

	public static final String SELECT_TOP_PLAYLISTS =
			"SELECT playlist AS titulo, total_canciones AS reproducciones FROM vista_top_playlists LIMIT ?";

	public static final String SELECT_ARTISTAS_TOP =
			"SELECT ar.id_artista, ar.nombre, COUNT(r.id_reproduccion) AS total "
			+ "FROM artista ar "
			+ "LEFT JOIN album al ON ar.id_artista = al.id_artista "
			+ "LEFT JOIN cancion c ON al.id_album = c.id_album "
			+ "LEFT JOIN reproduccion r ON c.id_audio = r.id_audio "
			+ "GROUP BY ar.id_artista, ar.nombre "
			+ "ORDER BY total DESC";

	/** Top musicos con reproducciones totales y filtros opcionales de fecha
	 */
	public static final String SELECT_TOP_MUSICOS_FILTRADO =
			"SELECT ar.id_artista, ar.nombre, ar.imagen, ar.genero, ar.anio_inicio, ar.descripcion, ar.tipo_musico, "
			+ "       COUNT(r.id_reproduccion) AS total "
			+ "FROM artista ar "
			+ "LEFT JOIN album al ON al.id_artista = ar.id_artista "
			+ "LEFT JOIN cancion c ON c.id_album = al.id_album "
			+ "LEFT JOIN reproduccion r ON r.id_audio = c.id_audio "
			+ "  AND (? = 0 OR YEAR(r.fecha) = ?) "
			+ "  AND (? = 0 OR MONTH(r.fecha) = ?) "
			+ "  AND (? = 0 OR WEEK(r.fecha, 3) = ?) "
			+ "WHERE ar.tipo = 'MUSICO' "
			+ "GROUP BY ar.id_artista, ar.nombre, ar.imagen, ar.genero, ar.anio_inicio, ar.descripcion, ar.tipo_musico "
			+ "ORDER BY total DESC, ar.nombre ASC";

//ANUNCIO------------------------------------------------------------------------------------------------

	public static final String SELECT_ANUNCIO_ALEATORIO =
			"SELECT id_anuncio, titulo, descripcion, imagen, archivo_audio FROM anuncio ORDER BY RAND() LIMIT 1";

}

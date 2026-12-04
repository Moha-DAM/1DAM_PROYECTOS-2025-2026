package Modelo.DAO;

import java.sql.*;
import java.util.ArrayList;
import Modelo.POO.*;
import Modelo.UTILS.*;

public class PlayListDAO {

	private UsuarioDAO usuarioDAO = new UsuarioDAO();
	private CancionDAO cancionDAO = new CancionDAO();
	private PodcastDAO podcastDAO = new PodcastDAO();

	/**
	 * Anade un audio (cancion o podcast) a una playlist buscando la playlist por
	 * nombre de usuario y titulo.
	 *
	 * @param idUsuario      id del usuario propietario
	 * @param nombrePlaylist titulo de la playlist
	 * @param idAudio        id del audio (cancion o podcast) a anadir
	 * @return 1 si se ha anadido correctamente, 0 si el audio ya estaba en la
	 *         playlist (duplicado), -1 si hubo un error (playlist no encontrada o
	 *         error de BD)
	 */
	public int anadirAudioPlaylistPorNombre(int idUsuario, String nombrePlaylist, int idAudio) {
		
		int resultado = -1;
		Connection con =null;
		PreparedStatement stBuscar = null;
		PreparedStatement stExiste =null;
		ResultSet rs = null;
		ResultSet rsExiste= null;

		try {
			con = DBUtils.getConnection();

			stBuscar = con.prepareStatement(SQL_Queries.SELECT_PLAYLIST_BY_USUARIO_NOMBRE);
			stBuscar.setInt(1, idUsuario);
			stBuscar.setString(2, nombrePlaylist);
			rs = stBuscar.executeQuery();

			if (rs.next()){
				int idPlaylist = rs.getInt("id_playlist");

				stExiste = con.prepareStatement(SQL_Queries.SELECT_CANCION_EXISTE_PLAYLIST);
				stExiste.setInt(1, idPlaylist);
				stExiste.setInt(2, idAudio);
				rsExiste = stExiste.executeQuery();

				if (rsExiste.next()) {
					resultado = 0;
				}else{
					boolean anadido = agregarCancion(idPlaylist, idAudio);
					
					if(anadido) {
						resultado = 1;
					}else{
						resultado = -1;
					}
				}
			}

		} catch (Exception e) {
			System.out.println("Error PlayListDAO anadirAudioPlaylistPorNombre: " + e.getMessage());
			resultado = -1;
		} finally {
			try {
				if(rsExiste !=null)
					rsExiste.close();
			}catch(Exception e) {
			}
			try{
				if (stExiste != null)
					stExiste.close();
			}catch (Exception e) {
			}
			cerrar(con, stBuscar, rs);
		}

		return resultado;
	}

	/**
	 * Anade una cancion a una playlist buscando la playlist por nombre de usuario y
	 * titulo. Metodo de compatibilidad que devuelve boolean.
	 *
	 * @param idUsuario      id del usuario propietario
	 * @param nombrePlaylist titulo de la playlist
	 * @param idCancion      id de la cancion a anadir
	 * @return true si se ha anadido correctamente
	 */
	public boolean anadirCancionPlaylistPorNombre(int idUsuario, String nombrePlaylist, int idCancion) {
		
		boolean anadido =anadirAudioPlaylistPorNombre(idUsuario, nombrePlaylist, idCancion) == 1;
		return anadido;
	}

	/**
	 * Crea una nueva playlist para un usuario.
	 *
	 * @param titulo    titulo de la nueva playlist
	 * @param idUsuario id del usuario propietario
	 * @return true si se ha creado correctamente
	 */
	public boolean crear(String titulo, int idUsuario){
		
		boolean creado = false;
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_CREAR_PLAYLIST);
			st.setString(1, titulo);
			st.setInt(2, idUsuario);
			st.executeUpdate();
			creado = true;

		} catch(SQLException sql) {
			System.out.println("Error BBDD PlayListDAO crear: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico PlayListDAO crear: " + e.getMessage());
		} finally{
			cerrar(con, st, null);
		}

	return creado;
	}

	/**
	 * Borra una playlist por su id.
	 *
	 * @param idPlaylist id de la playlist a borrar
	 * @return true si se ha borrado correctamente
	 */
	public boolean  borrar(int idPlaylist){
		
		boolean borrado = false;
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_BORRAR_PLAYLIST);
			st.setInt(1, idPlaylist);
			st.executeUpdate();
			borrado = true;

		}catch (SQLException sql) {
			System.out.println("Error BBDD PlayListDAO borrar: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico PlayListDAO borrar: " + e.getMessage());
		}finally{
			cerrar(con, st, null);
		}

	return borrado;
	}

	/**
	 * Anade un audio a una playlist comprobando primero si ya existe. Sin limite de
	 * canciones por playlist.
	 *
	 * @param idPlaylist id de la playlist
	 * @param idAudio    id del audio a anadir
	 * @return 1 si se ha anadido correctamente, 0 si ya estaba en la playlist, -1
	 *         si hubo error
	 */
	public int anadirAudio(int idPlaylist, int idAudio) {
		
		int resultado = -1;
		Connection con =null;
		PreparedStatement stExiste =null;
		ResultSet rsExiste =null;

		try {
			con = DBUtils.getConnection();

			stExiste = con.prepareStatement(SQL_Queries.SELECT_CANCION_EXISTE_PLAYLIST);
			stExiste.setInt(1, idPlaylist);
			stExiste.setInt(2, idAudio);
			rsExiste = stExiste.executeQuery();

			if (rsExiste.next()) {
				resultado = 0;
			} else {
				boolean anadido = agregarCancion(idPlaylist, idAudio);
				
				if(anadido){
					resultado = 1;
				}else{
					resultado = -1;
				}
			}

		}catch(Exception e) {
			System.out.println("Error PlayListDAO anadirAudio: " + e.getMessage());
			resultado = -1;
		}finally{
			cerrar(con, stExiste, rsExiste);
		}

		return resultado;
	}

	/**
	 * Anade un audio a una playlist usando el procedimiento almacenado. Metodo
	 * interno sin comprobacion de duplicados.
	 *
	 * @param idPlaylist id de la playlist
	 * @param idAudio    id del audio a anadir
	 * @return true si se ha anadido correctamente
	 */
	public boolean agregarCancion(int idPlaylist, int idAudio){
		
		boolean agregado = false;
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_AGREGAR_CANCION_PLAYLIST);
			st.setInt(1, idPlaylist);
			st.setInt(2, idAudio);
			st.executeUpdate();
			agregado = true;

		} catch(SQLException sql) {
			System.out.println("Error BBDD PlayListDAO agregarCancion: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico PlayListDAO agregarCancion: " + e.getMessage());
		} finally{
			cerrar(con, st, null);
		}

		return agregado;
	}

	/**
	 * Quita una cancion de una playlist.
	 *
	 * @param idPlaylist id de la playlist
	 * @param idCancion  id de la cancion a quitar
	 * @return true si se ha quitado correctamente
	 */
	public boolean quitarCancion(int idPlaylist, int idCancion){
		
		boolean quitado = false;
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_QUITAR_CANCION_PLAYLIST);
			st.setInt(1, idPlaylist);
			st.setInt(2, idCancion);
			st.executeUpdate();
			quitado = true;

		} catch(SQLException sql) {
			System.out.println("Error BBDD PlayListDAO quitarCancion: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico PlayListDAO quitarCancion: " + e.getMessage());
		}finally {
			cerrar(con, st, null);
		}

	return quitado;
	}

	/**
	 * Devuelve una playlist por su id.
	 *
	 * @param idPlaylist id de la playlist
	 * @return playlist encontrada o null si no existe
	 */
	public Playlist obtenerPorId(int  idPlaylist) {
		
		Playlist playlist =null;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try{
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_PLAYLIST_BY_ID);
			st.setInt(1, idPlaylist);
			rs = st.executeQuery();

			if (rs.next()) {
				playlist = mapearPlaylist(rs);
			}

		} catch (SQLException sql){
			System.out.println("Error BBDD PlayListDAO obtenerPorId: " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico PlayListDAO obtenerPorId: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

		return playlist;
	}

	/**
	 * Devuelve todas las playlists de la base de datos.
	 *
	 * @return lista de todas las playlists ordenadas por fecha de creacion DESC
	 */
	public ArrayList<Playlist> obtenerTodas(){
		
		ArrayList<Playlist > lstPlaylists = new ArrayList<>();
		Connection con = null;
		PreparedStatement st =null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_TODAS_PLAYLISTS);
			rs = st.executeQuery();

			while(rs.next()){
				lstPlaylists.add(mapearPlaylist(rs));
			}

		} catch(SQLException sql) {
			System.out.println("Error BBDD PlayListDAO obtenerTodas: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico PlayListDAO obtenerTodas: " + e.getMessage());
		}finally {
			cerrar(con, st, rs);
		}

	return lstPlaylists;
	}

	/**
	 * Devuelve todas las playlists de un usuario.
	 *
	 * @param idUsuario id del usuario
	 * @return lista de playlists del usuario
	 */
	public ArrayList<Playlist> obtenerPorUsuario(int idUsuario) {
		
		ArrayList<Playlist> lstPlaylists = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try{
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_PLAYLISTS_POR_USUARIO);
			st.setInt(1, idUsuario);
			rs = st.executeQuery();

			while (rs.next()) {
				lstPlaylists.add(mapearPlaylist(rs));
			}

		}catch(SQLException sql) {
			System.out.println("Error BBDD PlayListDAO obtenerPorUsuario: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico PlayListDAO obtenerPorUsuario: " + e.getMessage());
		}finally {
			cerrar(con, st, rs);
		}

		return lstPlaylists;
	}

	/**
	 * Cuenta cuantas playlists tiene un usuario.
	 *
	 * @param idUsuario id del usuario
	 * @return numero de playlists del usuario
	 */
	public  int contarPorUsuario(int  idUsuario) {
		
		int total = 0;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try{
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.COUNT_PLAYLISTS_USUARIO);
			st.setInt(1, idUsuario);
			rs = st.executeQuery();

			if (rs.next()) {
				total = rs.getInt(1);
			}

		} catch(SQLException sql) {
			System.out.println("Error BBDD PlayListDAO contarPorUsuario: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico PlayListDAO contarPorUsuario: " + e.getMessage());
		} finally{
			cerrar(con, st, rs);
		}

		return total;
	}

	/**
	 * Cuenta cuantas canciones tiene una playlist.
	 *
	 * @param idPlaylist id de la playlist
	 * @return numero de canciones en la playlist
	 */
	public int contarCanciones(int idPlaylist){
		
		int total = 0;
		Connection con =null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.COUNT_CANCIONES_PLAYLIST);
			st.setInt(1, idPlaylist);
			rs = st.executeQuery();

			if (rs.next()) {
				total = rs.getInt(1);
			}

		} catch (SQLException sql) {
			System.out.println("Error BBDD PlayListDAO contarCanciones: " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico PlayListDAO contarCanciones: " + e.getMessage());
		} finally{
			cerrar(con, st, rs);
		}

		return total;
	}

	/**
	 * Devuelve la lista de canciones de una playlist.
	 *
	 * @param idPlaylist id de la playlist
	 * @return lista de canciones
	 */
	public ArrayList< Cancion> obtenerCanciones(int idPlaylist) {
		
		ArrayList<Cancion > lstCanciones = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_CANCIONES_PLAYLIST);
			st.setInt(1, idPlaylist);
			rs = st.executeQuery();

			while (rs.next()) {
				Cancion cancion = cancionDAO.obtenerPorId(rs.getInt("id_cancion"));
				
				if (cancion !=null) {
					lstCanciones.add(cancion);
				}
			}

		}catch (SQLException sql) {
			System.out.println("Error BBDD PlayListDAO obtenerCanciones: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico PlayListDAO obtenerCanciones: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

	return lstCanciones;
	}

	/**
	 * Devuelve la lista de podcasts de una playlist. Busca en playlist_cancion los
	 * id_audio que existen en la tabla podcast.
	 *
	 * @param idPlaylist id de la playlist
	 * @return lista de podcasts anadidos a la playlist
	 */
	public ArrayList< Podcast> obtenerPodcasts(int idPlaylist) {
		
		ArrayList<Podcast > lstPodcasts = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_PODCASTS_PLAYLIST);
			st.setInt(1, idPlaylist);
			rs = st.executeQuery();

			while(rs.next()) {
				Podcast podcast = podcastDAO.obtenerPorId(rs.getInt("id_cancion"));
				
				if (podcast !=null) {
					lstPodcasts.add(podcast);
				}
			}

		} catch(SQLException sql) {
			System.out.println("Error BBDD PlayListDAO obtenerPodcasts: " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico PlayListDAO obtenerPodcasts: " + e.getMessage());
		}finally {
			cerrar(con, st, rs);
		}

	return lstPodcasts;
	}

	/**
	 * Devuelve una playlist de un usuario buscando por titulo.
	 *
	 * @param idUsuario id del usuario propietario
	 * @param titulo    titulo de la playlist
	 * @return playlist encontrada o null si no existe
	 */
	 public  Playlist obtenerPorUsuarioYTitulo(int idUsuario,  String titulo) {
		
		Playlist playlist = null;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try{
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_PLAYLIST_BY_USUARIO_TITULO);
			st.setInt(1, idUsuario);
			st.setString(2, titulo);
			rs = st.executeQuery();

			if (rs.next()) {
				playlist = mapearPlaylist(rs);
			}

		}catch (SQLException sql) {
			System.out.println("Error BBDD PlayListDAO obtenerPorUsuarioYTitulo: " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico PlayListDAO obtenerPorUsuarioYTitulo: " + e.getMessage());
		}finally {
			cerrar(con, st, rs);
		}

	return playlist;
	}

	/**
	 * Convierte una fila del ResultSet en un objeto Playlist.
	 *
	 * @param rs fila del resultado de la consulta
	 * @return playlist mapeada
	 * @throws SQLException si hay error al leer el ResultSet
	 */
	private Playlist mapearPlaylist(ResultSet  rs) throws SQLException {
		
		Playlist playlist = new Playlist();
		playlist.setIdPlaylist(rs.getInt("id_playlist"));
		playlist.setTitulo(rs.getString("titulo"));
		playlist.setFechaCreacion(rs.getDate("fecha_creacion").toLocalDate());
		playlist.setCliente((Cliente) usuarioDAO.obtenerPorId(rs.getInt("id_usuario")));
		playlist.setCanciones(obtenerCanciones(playlist.getIdPlaylist()));
		
	return playlist;
	}

	/**
	 * Cierra los recursos de base de datos de forma segura.
	 *
	 * @param con conexion a cerrar
	 * @param st  sentencia a cerrar
	 * @param rs  resultado a cerrar
	 */
	private void cerrar(Connection con, Statement st, ResultSet rs) {
		try {
			if (rs != null)
				rs.close();
		} catch (Exception e) {
		}
		try {
			if (st != null)
				st.close();
		} catch (Exception e) {
		}
		try {
			if (con != null)
				con.close();
		} catch (Exception e) {
		}
	}
}

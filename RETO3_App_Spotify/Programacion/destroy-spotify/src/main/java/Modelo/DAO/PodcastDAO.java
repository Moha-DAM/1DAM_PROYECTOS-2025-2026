package Modelo.DAO;

import java.sql.*;
import java.util.ArrayList;
import Modelo.POO.*;
import Modelo.UTILS.*;

public class PodcastDAO {

	private ArtistaDAO artistaDAO = new ArtistaDAO();

	/**
	 * Inserta un podcast en la base de datos.
	 *
	 * @param podcast podcast a insertar
	 * @return true si se ha insertado correctamente
	 */
	public boolean  insertar(Podcast  podcast) {
		
		boolean insertado = false;
		Connection con = null;
		CallableStatement st = null;
		PreparedStatement stId =null;
		PreparedStatement stArchivo = null ;
		ResultSet rs =null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_INSERTAR_PODCAST);
			st.setString(1, podcast.getTitulo());
			st.setInt(2, podcast.getDuracion());
			st.setString(3, podcast.getImagen());
			st.setInt(4, podcast.getPodcaster().getIdArtista());
			st.setString(5, podcast.getColaboradores());
			st.executeUpdate();

			stId = con.prepareStatement("SELECT LAST_INSERT_ID()");
			rs = stId.executeQuery();
			
			if (rs.next()) {
				int nuevoId = rs.getInt(1);
				if(nuevoId> 0){
					stArchivo = con.prepareStatement(SQL_Queries.UPDATE_ARCHIVO_AUDIO);
					stArchivo.setString(1, podcast.getArchivoAudio());
					stArchivo.setInt(2, nuevoId);
					stArchivo.executeUpdate();
				}
			}

		insertado = true;

		}catch (SQLException sql) {
			System.out.println("Error BBDD PodcastDAO insertar: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico PodcastDAO insertar: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
			try {
				if (stId != null)
					stId.close();
			} catch (Exception e) {
			}
			try {
				if (stArchivo != null)
					stArchivo.close();
			} catch (Exception e) {
			}
		}

	return insertado;
	}

	/**
	 * Modifica un podcast existente.
	 *
	 * @param podcast podcast con los nuevos datos (id obligatorio)
	 * @return true si se ha modificado correctamente
	 */
	public  boolean modificar(Podcast  podcast) {
		
		boolean modificado =false;
		Connection con = null;
		CallableStatement st = null;
		PreparedStatement stArchivo = null ;

		try {
			con = DBUtils.getConnection();
			
			st = con.prepareCall(SQL_Queries.CALL_MODIFICAR_PODCAST);
			st.setInt(1, podcast.getIdAudio());
			st.setString(2, podcast.getTitulo());
			st.setInt(3, podcast.getDuracion());
			st.setString(4, podcast.getImagen());
			st.setInt(5, podcast.getPodcaster().getIdArtista());
			st.setString(6, podcast.getColaboradores());
			st.executeUpdate();

			stArchivo = con.prepareStatement(SQL_Queries.UPDATE_ARCHIVO_AUDIO);
			stArchivo.setString(1, podcast.getArchivoAudio());
			stArchivo.setInt(2, podcast.getIdAudio());
			 stArchivo.executeUpdate();

		modificado = true;

		}catch (SQLException sql) {
			System.out.println("Error BBDD PodcastDAO modificar: " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico PodcastDAO modificar: " + e.getMessage());
		} finally{
			cerrar(con, st, null);
			
			try {
				if (stArchivo !=null)
					stArchivo.close();
			}catch(Exception e) {
			}
		}

		return modificado;
	}

	/**
	 * Borra un podcast por su id.
	 *
	 * @param idAudio id del podcast
	 * @return true si se ha borrado correctamente
	 */
	 public boolean borrar (int idAudio) {
		 
		boolean borrado =false;
		Connection con = null;
		CallableStatement st = null;

		try{
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_BORRAR_PODCAST);
			st.setInt(1, idAudio);
			st.executeUpdate();
			borrado = true;

		}catch (SQLException sql) {
			System.out.println("Error BBDD PodcastDAO borrar: " + sql.getMessage());
		} catch(Exception e) {
			System.out.println("Error generico PodcastDAO borrar: " + e.getMessage());
		}finally{
			cerrar(con, st, null);
		}

	return borrado;
	}

	/**
	 * Devuelve un podcast por su id.
	 *
	 * @param idAudio id del podcast
	 * @return podcast encontrado o null si no existe
	 */
	public  Podcast obtenerPorId( int idAudio) {
		
		Podcast podcast = null;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs =null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_PODCAST_BY_ID);
			st.setInt(1, idAudio);
			rs = st.executeQuery();

			if (rs.next()){
				podcast = mapearPodcast(rs);
			}

		} catch(SQLException sql) {
			System.out.println("Error BBDD PodcastDAO obtenerPorId: " + sql.getMessage());
		} catch(Exception e) {
			System.out.println("Error generico PodcastDAO obtenerPorId: " + e.getMessage());
		}finally {
			cerrar(con, st, rs);
		}

	return podcast;
	}

	/**
	 * Devuelve todos los podcasts de la base de datos.
	 *
	 * @return lista de podcasts
	 */
	public ArrayList< Podcast> obtenerTodos() {
		
		ArrayList<Podcast > lstPodcasts =new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try{
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_TODOS_PODCASTS);
			rs = st.executeQuery();

			while(rs.next()) {
				lstPodcasts.add(mapearPodcast(rs));
			}

		}catch (SQLException sql) {
			System.out.println("Error BBDD PodcastDAO obtenerTodos: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico PodcastDAO obtenerTodos: " + e.getMessage());
		} finally{
			cerrar(con, st, rs);
		}

		return lstPodcasts;
	}

	/**
	 * Devuelve todos los podcasts de un podcaster.
	 *
	 * @param idPodcaster id del podcaster
	 * @return lista de podcasts del podcaster
	 */
	public ArrayList< Podcast> obtenerPorPodcaster(int idPodcaster) {
		
		ArrayList< Podcast > lstPodcasts = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_PODCASTS_POR_PODCASTER);
			st.setInt(1, idPodcaster);
			rs = st.executeQuery();

			while (rs.next()) {
				lstPodcasts.add(mapearPodcast(rs));
			}

		}catch (SQLException sql) {
			System.out.println("Error BBDD PodcastDAO obtenerPorPodcaster: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico PodcastDAO obtenerPorPodcaster: " + e.getMessage());
		}finally {
			cerrar(con, st, rs);
		}

		return lstPodcasts;
	}

	/**
	 * Convierte una fila del ResultSet en un objeto Podcast.
	 *
	 * @param rs fila del resultado de la consulta
	 * @return podcast mapeado
	 * @throws SQLException si hay error al leer el ResultSet
	 */
	 private Podcast mapearPodcast( ResultSet rs ) throws SQLException {
		
		Podcast podcast = new Podcast();
		podcast.setIdAudio(rs.getInt("id_audio"));
		podcast.setTitulo(rs.getString("titulo"));
		podcast.setDuracion(rs.getInt("duracion"));
		podcast.setImagen(rs.getString("imagen"));
		podcast.setArchivoAudio(rs.getString("archivo_audio"));
		podcast.setPodcaster((Podcaster) artistaDAO.obtenerPorId(rs.getInt("id_podcaster")));
		podcast.setColaboradores(rs.getString("colaboradores"));
		
	return podcast;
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

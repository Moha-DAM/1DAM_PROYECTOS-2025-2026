package Modelo.DAO;

import java.sql.*;
import java.util.ArrayList;
import Modelo.POO.*;
import Modelo.UTILS.*;

public class FavoritoDAO {

	private CancionDAO cancionDAO = new CancionDAO();
	private PodcastDAO podcastDAO = new PodcastDAO();

	/**
	 * Comprueba si un audio (cancion o podcast) ya esta en favoritos del usuario.
	 *
	 * @param idUsuario id del usuario
	 * @param idAudio   id del audio (cancion o podcast)
	 * @return true si ya es favorito
	 */
	 public boolean esFavorito(int idUsuario,  int idAudio) {
		
		boolean favorito =false;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_ES_FAVORITO);
			st.setInt(1, idUsuario);
			st.setInt(2, idAudio);
			rs = st.executeQuery();
			
			if (rs.next()){
				favorito =true;
			}
		}catch (Exception e) {
			System.out.println("Error FavoritoDAO esFavorito: " + e.getMessage());
		} finally{
			cerrar(con, st, rs);
		}

	return favorito;
	}

	/**
	 * Marca un audio (cancion o podcast) como favorito para un usuario. Comprueba
	 * primero si ya existe para evitar duplicados.
	 *
	 * @param idUsuario id del usuario
	 * @param idAudio   id del audio (cancion o podcast)
	 * @return true si se ha marcado correctamente, false si ya existia o hubo error
	 */
	public boolean marcarFavorito(int idUsuario, int idAudio) {
		
		boolean marcado = false;
		Connection con = null;
		PreparedStatement stExiste = null;
		PreparedStatement stInsertar = null;
		ResultSet rsExiste = null;

		try {
			con = DBUtils.getConnection();

			stExiste = con.prepareStatement(SQL_Queries.SELECT_ES_FAVORITO);
			stExiste.setInt(1, idUsuario);
			stExiste.setInt(2, idAudio);
			rsExiste = stExiste.executeQuery();

			if (!rsExiste.next()) {
				stInsertar = con.prepareStatement(SQL_Queries.INSERT_FAVORITO);
				stInsertar.setInt(1, idUsuario);
				stInsertar.setInt(2, idAudio);
				int filas = stInsertar.executeUpdate();
				
				if (filas >0) {
					marcado =true;
				}
			}

		} catch (Exception e) {
			System.out.println("Error FavoritoDAO marcarFavorito: " + e.getMessage());
		}finally {
			try {
				if (rsExiste != null)
					rsExiste.close();
			} catch (Exception e) {
			}
			try {
				if(stExiste != null)
					stExiste.close();
			} catch (Exception e) {
			}
			try{
				if (stInsertar != null)
					stInsertar.close();
			} catch (Exception e) {
			}
			cerrar(con, null, null);
		}

	return marcado;
	}

	/**
	 * Devuelve las canciones favoritas de un usuario.
	 *
	 * @param idUsuario id del usuario
	 * @return lista de canciones favoritas
	 */
	public ArrayList<Cancion > obtenerFavoritos(int idUsuario) {
		
		ArrayList<Cancion> lstFavoritos = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs =null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_FAVORITOS_USUARIO);
			st.setInt(1, idUsuario);
			rs = st.executeQuery();

			while(rs.next()) {
				Cancion cancion = cancionDAO.obtenerPorId(rs.getInt("id_cancion"));
				
				 if(cancion !=null) {
					lstFavoritos.add(cancion);
				}
			}

		} catch (Exception e){
			System.out.println("Error FavoritoDAO obtenerFavoritos: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

	return lstFavoritos;
	}

	/**
	 * Devuelve los podcasts favoritos de un usuario. Busca en favoritos los
	 * id_audio que existen en la tabla podcast.
	 *
	 * @param idUsuario id del usuario
	 * @return lista de podcasts favoritos
	 */
	public ArrayList<Podcast > obtenerPodcastsFavoritos(int idUsuario) {
		
		ArrayList< Podcast> lstPodcasts = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_PODCASTS_FAVORITOS_USUARIO);
			st.setInt(1, idUsuario);
			rs = st.executeQuery();

			while(rs.next()) {
				Podcast podcast = podcastDAO.obtenerPorId(rs.getInt("id_cancion"));
				
				if (podcast !=null) {
					lstPodcasts.add(podcast);
				}
			}

		}catch(Exception e) {
			System.out.println("Error FavoritoDAO obtenerPodcastsFavoritos: " + e.getMessage());
		} finally{
			cerrar(con, st, rs);
		}

	return lstPodcasts;
	}

	/**
	 * Quita un audio (cancion o podcast) de favoritos del usuario.
	 *
	 * @param idUsuario id del usuario
	 * @param idAudio   id del audio a quitar
	 * @return true si se ha quitado correctamente
	 */
	public boolean quitarFavorito(int idUsuario, int idAudio) {
		
		boolean quitado =false;
		Connection con = null;
		CallableStatement st =null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_QUITAR_FAVORITO);
			st.setInt(1, idUsuario);
			st.setInt(2, idAudio);
			st.executeUpdate();
			quitado =true;
			
		}catch (Exception e) {
			System.out.println("Error FavoritoDAO quitarFavorito: " + e.getMessage());
		} finally{
			cerrar(con, st, null);
		}

		return quitado;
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

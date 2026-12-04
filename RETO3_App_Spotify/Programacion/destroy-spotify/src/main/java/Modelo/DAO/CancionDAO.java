package Modelo.DAO;

import java.sql.*;
import java.util.ArrayList;
import Modelo.POO.*;
import Modelo.UTILS.*;

public class CancionDAO {

	/**
	 * Devuelve las canciones de un album.
	 *
	 * @param idAlbum id del album
	 * @return lista de canciones del album
	 */
	public ArrayList< Cancion> getCancionesPorAlbum(int idAlbum) {
		
		ArrayList<Cancion > lstCanciones = new ArrayList<>();
		Connection con =null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try{
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_CANCIONES_POR_ALBUM);
			st.setInt(1, idAlbum);
			rs = st.executeQuery();

			while(rs.next()) {
				Album album = new Album();
				album.setIdAlbum(rs.getInt("id_album"));

				Cancion cancion = new Cancion(rs.getInt("id_audio"), rs.getString("titulo"), rs.getInt("duracion"),
						rs.getString("imagen"), rs.getString("archivo_audio"), album, new ArrayList<>());

			lstCanciones.add(cancion);
			}

		} catch (SQLException e) {
			System.out.println("Error SQL CancionDAO getCancionesPorAlbum: " + e.getMessage());
		}catch (Exception e) {
			System.out.println("Error general CancionDAO getCancionesPorAlbum: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

	return lstCanciones;
	}

	/**
	 * Devuelve una cancion por su id.
	 *
	 * @param idCancion id de la cancion
	 * @return cancion encontrada o null si no existe
	 */
	public Cancion obtenerPorId(int idCancion) {
		
		Cancion cancion = null;
		Connection con =null;
		PreparedStatement st =null;
		ResultSet rs = null;

		try{
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_CANCION_BY_ID);
			st.setInt(1, idCancion);
			rs = st.executeQuery();

			if (rs.next()){
				Album album = new Album();
				album.setIdAlbum(rs.getInt("id_album"));

				cancion = new Cancion();
				cancion.setIdAudio(rs.getInt("id_audio"));
				cancion.setTitulo(rs.getString("titulo"));
				cancion.setDuracion(rs.getInt("duracion"));
				cancion.setImagen(rs.getString("imagen"));
				cancion.setArchivoAudio(rs.getString("archivo_audio"));
				cancion.setAlbum(album);
				cancion.setArtistasInvitados(new ArrayList<>());
			}

		} catch(SQLException e) {
			System.out.println("Error SQL CancionDAO obtenerPorId: " + e.getMessage());
		}catch (Exception e) {
			System.out.println("Error general CancionDAO obtenerPorId: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

		return cancion;
	}

	/**
	 * Devuelve todas las canciones de la base de datos.
	 *
	 * @return lista de canciones
	 */
	public ArrayList< Cancion> obtenerTodas() {
		
		ArrayList<Cancion> lstCanciones = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_TODAS_CANCIONES);
			rs = st.executeQuery();

			while(rs.next()){
				Album album = new Album();
				album.setIdAlbum(rs.getInt("id_album"));

				Cancion cancion = new Cancion(rs.getInt("id_audio"), rs.getString("titulo"), rs.getInt("duracion"),
						rs.getString("imagen"), rs.getString("archivo_audio"), album, new ArrayList<>());

				lstCanciones.add(cancion);
			}

		}catch(SQLException e) {
			System.out.println("Error SQL CancionDAO obtenerTodas: " + e.getMessage());
		}catch(Exception e) {
			System.out.println("Error general CancionDAO obtenerTodas: " + e.getMessage());
		}finally {
			cerrar(con, st, rs);
		}

		return lstCanciones;
	}

	/**
	 * Inserta una cancion en la base de datos. Si hay artistas invitados, tambien
	 * los inserta.
	 *
	 * @param cancion cancion a insertar
	 * @return true si se ha insertado correctamente
	 */
	public boolean insertar(Cancion  cancion) {
		
		boolean insertado = false;
		Connection con = null;
		CallableStatement st = null;
		PreparedStatement stId = null;
		PreparedStatement stInvitado = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();

			st = con.prepareCall(SQL_Queries.CALL_INSERTAR_CANCION);
			st.setString(1, cancion.getTitulo());
			st.setInt(2, cancion.getDuracion());
			st.setString(3, cancion.getImagen());
			st.setInt(4, cancion.getAlbum().getIdAlbum());
			st.executeUpdate();

			 stId = con.prepareStatement("SELECT LAST_INSERT_ID()");
			rs = stId.executeQuery();
			int nuevoId = -1;
			
			if (rs.next()){
				nuevoId = rs.getInt(1);
			}
			rs.close();
			stId.close();

			if(nuevoId> 0) {
				PreparedStatement stArchivo = con.prepareStatement(SQL_Queries.UPDATE_ARCHIVO_AUDIO);
				stArchivo.setString(1, cancion.getArchivoAudio());
				stArchivo.setInt(2, nuevoId);
				stArchivo.executeUpdate();
				stArchivo.close();

				if(cancion.getArtistasInvitados() !=null && !cancion.getArtistasInvitados().isEmpty()) {
					
					for (Artista artista :cancion.getArtistasInvitados()) {
						stInvitado = con.prepareStatement(SQL_Queries.INSERT_INVITADO);
						stInvitado.setInt(1, nuevoId);
						stInvitado.setInt(2, artista.getIdArtista());
						stInvitado.executeUpdate();
						stInvitado.close();
					}
				}
			}

		insertado = true;

		}catch (SQLException e) {
			System.out.println("Error SQL CancionDAO insertar: " + e.getMessage());
		} catch(Exception e) {
			System.out.println("Error general CancionDAO insertar: " + e.getMessage());
		}finally{
			cerrar(con, st, null);
		}

		return insertado;
	}

	/**
	 * Modifica una cancion existente.
	 *
	 * @param cancion cancion con los nuevos datos
	 * @return true si se ha modificado correctamente
	 */
	public boolean modificar(Cancion  cancion) {
		
		boolean modificado = false;
		Connection con = null;
		CallableStatement st = null;
		PreparedStatement stArchivo = null;

		try{
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_MODIFICAR_CANCION);
			st.setInt(1, cancion.getIdAudio());
			st.setString(2, cancion.getTitulo());
			st.setInt(3, cancion.getDuracion());
			st.setString(4, cancion.getImagen());
			st.setInt(5, cancion.getAlbum().getIdAlbum());
			st.executeUpdate();

			stArchivo =con.prepareStatement(SQL_Queries.UPDATE_ARCHIVO_AUDIO);
			stArchivo.setString(1, cancion.getArchivoAudio());
			 stArchivo.setInt(2, cancion.getIdAudio());
			stArchivo.executeUpdate();

		modificado = true;

		}catch (SQLException e) {
			System.out.println("Error SQL CancionDAO modificar: " + e.getMessage());
		} catch(Exception e) {
			System.out.println("Error general CancionDAO modificar: " + e.getMessage());
		}finally {
			cerrar(con, st, null);
			try {
				if(stArchivo !=null)
					stArchivo.close();
			}catch(Exception e) {
			}
		}

		return modificado;
	}

	/**
	 * Borra una cancion por su id.
	 *
	 * @param idAudio id de la cancion
	 * @return true si se ha borrado correctamente
	 */
	public boolean  borrar(int  idAudio) {
		
		boolean borrado = false;
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_BORRAR_CANCION);
			st.setInt(1, idAudio);
			st.executeUpdate();
			borrado = true;

		} catch(SQLException e) {
			System.out.println("Error SQL CancionDAO borrar: " + e.getMessage());
		}catch (Exception e) {
			System.out.println("Error general CancionDAO borrar: " + e.getMessage());
		}finally{
			cerrar(con, st, null);
		}

	return borrado;
	}

	/**
	 * Devuelve la lista de artistas invitados de una cancion.
	 *
	 * @param idCancion id de la cancion
	 * @return lista de artistas invitados
	 */
	public ArrayList<Artista > obtenerInvitados(int idCancion) {
		
		ArrayList< Artista> lstInvitados = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs =null;
		ArtistaDAO artistaDAO = new ArtistaDAO();

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_INVITADOS);
			st.setInt(1, idCancion);
			rs = st.executeQuery();

			while (rs.next()) {
				
				int idArtista = rs.getInt("id_artista");
				Artista artista = artistaDAO.obtenerPorId(idArtista);
				if(artista !=null) {
					lstInvitados.add(artista);
				}
			}

		} catch(SQLException e) {
			System.out.println("Error SQL CancionDAO obtenerInvitados: " + e.getMessage());
		}catch (Exception e) {
			System.out.println("Error general CancionDAO obtenerInvitados: " + e.getMessage());
		} finally{
			cerrar(con, st, rs);
		}

	return lstInvitados;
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

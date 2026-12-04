package Modelo.DAO;

import java.sql.*;
import Modelo.UTILS.*;

public class ReproduccionDAO {

	/**
	 * Cuenta las reproducciones de un audio con filtros opcionales de fecha. Pasa 0
	 * en cualquier parametro para ignorar ese filtro.
	 *
	 * @param idAudio identificador del audio
	 * @param anio    anio a filtrar (0 = todos)
	 * @param mes     mes a filtrar (0 = todos)
	 * @param semana  semana ISO a filtrar (0 = todas)
	 * @return numero de reproducciones
	 */
	public  int contarReproduccionesAudioFiltrado( int idAudio, int anio, int mes, int semana ) {
		
		int total = 0;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.COUNT_REPRODUCCIONES_AUDIO_FILTRADO);
			st.setInt(1, idAudio);
			st.setInt(2, anio);
			st.setInt(3, anio);
			st.setInt(4, mes);
			st.setInt(5, mes);
			st.setInt(6, semana);
			st.setInt(7, semana);
			rs = st.executeQuery();

			if (rs.next()) {
				total = rs.getInt(1);
			}

		} catch(Exception e) {
			System.out.println("Error ReproduccionDAO contarReproduccionesAudioFiltrado: " + e.getMessage());
		}finally {
			cerrar(con, st, rs);
		}

	return total;
	}

	/**
	 * Cuenta el total de reproducciones de un audio.
	 *
	 * @param idAudio identificador del audio
	 * @return numero de reproducciones
	 */
	public int contarReproduccionesAudio(int idAudio) {
		
		int total = 0;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs =null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.COUNT_REPRODUCCIONES_AUDIO);
			st.setInt(1, idAudio);
			rs = st.executeQuery();

			if(rs.next()) {
				total = rs.getInt(1);
			}

		} catch (Exception e) {
			System.out.println("Error ReproduccionDAO contarReproduccionesAudio: " + e.getMessage());
		} finally {
			cerrar(con, st, rs);
		}

	return total;
	}

	/**
	 * Registra una reproduccion de un audio por un usuario.
	 *
	 * @param idUsuario id del usuario que reproduce
	 * @param idAudio   id del audio reproducido
	 * @return true si se ha registrado correctamente
	 */
	public  boolean registrarReproduccion(int idUsuario, int idAudio) {
		
		boolean registrado = false;
		Connection con = null;
		PreparedStatement st = null;

		try{
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.CALL_REGISTRAR_REPRODUCCION);
			st.setInt(1, idUsuario);
			st.setInt(2, idAudio);
			st.executeUpdate();
			
			registrado = true;

		} catch(Exception e) {
			System.out.println("Error ReproduccionDAO registrarReproduccion: " + e.getMessage());
		}finally{
			cerrar(con, st, null);
		}

		return registrado;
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

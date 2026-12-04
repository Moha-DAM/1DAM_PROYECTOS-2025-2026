package Modelo.DAO;

import java.sql.*;
import Modelo.POO.*;
import Modelo.UTILS.*;

public class AnuncioDAO {

	/**
	 * Obtiene un anuncio aleatorio desde la base de datos.
	 *
	 * @return anuncio aleatorio o null si no existe
	 */
	public Anuncio  obtenerAleatorio() {
		Anuncio anuncio = null;
		Connection con =null;
		PreparedStatement st = null;
		 ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_ANUNCIO_ALEATORIO);
			rs =st.executeQuery();

			if (rs.next()){
				anuncio = new Anuncio();
				anuncio.setIdAnuncio(rs.getInt("id_anuncio"));
				anuncio.setTitulo(rs.getString("titulo"));
				anuncio.setDescripcion(rs.getString("descripcion"));
				anuncio.setImagen(rs.getString("imagen"));
				anuncio.setArchivoAudio(rs.getString("archivo_audio"));
			}

		}catch (Exception e) {
			System.out.println("Error AnuncioDAO obtenerAleatorio: " + e.getMessage());
		} finally{
		 cerrar(con, st, rs);
		}

		return anuncio;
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
		} catch(Exception e) {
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

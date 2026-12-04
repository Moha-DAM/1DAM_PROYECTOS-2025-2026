package Modelo.DAO;

import java.sql.*;
import java.util.ArrayList;
import Modelo.POO.*;
import Modelo.POO.enums.*;
import Modelo.UTILS.*;

public class ArtistaDAO {

	/**
	 * Devuelve el top de musicos con su total de reproducciones, con filtros
	 * opcionales de anio, mes y semana. Pasa 0 en cualquier parametro para ignorar
	 * ese filtro.
	 *
	 * @param anio   anio a filtrar (0 = todos)
	 * @param mes    mes a filtrar (0 = todos)
	 * @param semana semana ISO a filtrar (0 = todas)
	 * @return lista de Object[] donde [0]=Musico, [1]=Integer (total
	 *         reproducciones)
	 */
	public ArrayList<Object[]> getTopMusicosFiltrado(int anio, int mes, int semana){
		
		ArrayList<Object[]> lstResultados = new ArrayList<>();
		Connection con = null;
		PreparedStatement st =null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_TOP_MUSICOS_FILTRADO);
			st.setInt(1, anio);
			st.setInt(2, anio);
			st.setInt(3, mes);
			st.setInt(4, mes);
			st.setInt(5, semana);
			st.setInt(6, semana);
			rs = st.executeQuery();

			while (rs.next()) {
				int idArtista = rs.getInt("id_artista");
				String nombre = rs.getString("nombre");
				String imagen = rs.getString("imagen");
				String genero = rs.getString("genero");
				int anioInicio = rs.getInt("anio_inicio");
				String descripcion = rs.getString("descripcion");
				String tipoStr = rs.getString("tipo_musico");
				int total = rs.getInt("total");

				TipoMusico tipoMusico = null;
				if (tipoStr != null) {
					try {
						tipoMusico = TipoMusico.valueOf(tipoStr);
					} catch (IllegalArgumentException ex) {
						tipoMusico = null;
					}
				}

				Musico musico = new Musico(idArtista, nombre, imagen, genero, anioInicio, descripcion, tipoMusico);
				Object[] fila = new Object[] { musico, Integer.valueOf(total) };
				lstResultados.add(fila);
			}

		} catch (Exception e) {
			System.out.println("Error ArtistaDAO getTopMusicosFiltrado: " + e.getMessage());
		} finally {
			cerrar(con, st, rs);
		}

		return lstResultados;
	}

	/**
	 * Devuelve la lista de todos los musicos desde la base de datos.
	 *
	 * @return lista de musicos disponibles
	 */
	public ArrayList< Musico> getMusicos() {
		
		ArrayList<Musico > lstMusicos = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_MUSICOS);
			rs = st.executeQuery();

			while (rs.next()) {
				int idArtista = rs.getInt("id_artista");
				String nombre = rs.getString("nombre");
				String imagen = rs.getString("imagen");
				String genero = rs.getString("genero");
				int anioInicio = rs.getInt("anio_inicio");
				String descripcion = rs.getString("descripcion");
				String tipoMusicoStr = rs.getString("tipo_musico");

				TipoMusico tipoMusico = TipoMusico.valueOf(tipoMusicoStr);

				Musico musico = new Musico(idArtista, nombre, imagen, genero, anioInicio, descripcion, tipoMusico);
				lstMusicos.add(musico);
			}

		} catch (Exception e) {
			System.out.println("Error ArtistaDAO getMusicos: " + e.getMessage());
		} finally {
			cerrar(con, st, rs);
		}

	return lstMusicos;
	}

	/**
	 * Calcula el numero total de reproducciones de un artista.
	 *
	 * @param idArtista id del artista
	 * @return total de reproducciones
	 */
	public int getReproduccionesArtista(int idArtista) {
		
		int total = 0;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_REPRODUCCIONES_ARTISTA);
			st.setInt(1, idArtista);
			rs = st.executeQuery();

			if (rs.next()) {
				total = rs.getInt("total");
			}

		}catch (Exception e) {
			System.out.println("Error ArtistaDAO getReproduccionesArtista: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

		return total;
	}

	/**
	 * Devuelve un artista por su id como Musico.
	 *
	 * @param idArtista id del artista
	 * @return artista encontrado o null si no existe
	 */
	public Artista getArtistaById(int idArtista) {
		
		Artista artista = null;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_ARTISTA_BY_ID);
			st.setInt(1, idArtista);
			rs = st.executeQuery();

			if (rs.next()) {
				int id = rs.getInt("id_artista");
				String nombre = rs.getString("nombre");
				String imagen = rs.getString("imagen");
				String genero = rs.getString("genero");
				int anioInicio = rs.getInt("anio_inicio");
				String descripcion = rs.getString("descripcion");
				String tipoMusicoStr = rs.getString("tipo_musico");

				TipoMusico tipoMusico = TipoMusico.valueOf(tipoMusicoStr);
				artista = new Musico(id, nombre, imagen, genero, anioInicio, descripcion, tipoMusico);
			}

		}catch (Exception e) {
			System.out.println("Error ArtistaDAO getArtistaById: " + e.getMessage());
		}finally {
			cerrar(con, st, rs);
		}

	return artista;
	}

	/**
	 * Devuelve los albumes de un artista como lista de cadenas de texto.
	 *
	 * @param idArtista id del artista
	 * @return lista de titulos con anio de publicacion
	 */
	public ArrayList<String > getAlbumesPorArtista(int idArtista) {
		ArrayList<String> lstAlbumes = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_ALBUMES_POR_ARTISTA);
			st.setInt(1, idArtista);
			rs = st.executeQuery();

			while (rs.next()){
				
				String titulo = rs.getString("titulo");
				int anioPublicacion = rs.getInt("anio_publicacion");
				lstAlbumes.add(titulo + " (" + anioPublicacion + ")");
			}

		} catch (Exception e) {
			System.out.println("Error ArtistaDAO getAlbumesPorArtista: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

		return lstAlbumes;
	}

	/**
	 * Devuelve la lista de todos los podcasters.
	 *
	 * @return lista de podcasters
	 */
	public ArrayList<Podcaster > obtenerPodcasters() {
		ArrayList< Podcaster> lstPodcasters = new ArrayList<>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try{
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_PODCASTERS);
			rs = st.executeQuery();

			while (rs.next()) {
				lstPodcasters.add((Podcaster) mapearArtista(rs));
			}

		} catch(SQLException sql) {
			System.out.println("Error BBDD ArtistaDAO obtenerPodcasters: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico ArtistaDAO obtenerPodcasters: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

	return lstPodcasters;
	}

	/**
	 * Devuelve un artista por su id. Distingue entre Musico y Podcaster.
	 *
	 * @param idArtista id del artista
	 * @return artista encontrado o null si no existe
	 */
	public Artista obtenerPorId(int idArtista) {
		Artista artista =null;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs =null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_ARTISTA_BY_ID);
			st.setInt(1, idArtista);
			rs = st.executeQuery();

			if (rs.next()) {
				int anioInicio = rs.getInt("anio_inicio");

				if ("MUSICO".equals(rs.getString("tipo"))) {
					Musico musico = new Musico();
					musico.setIdArtista(rs.getInt("id_artista"));
					musico.setNombre(rs.getString("nombre"));
					musico.setImagen(rs.getString("imagen"));
					musico.setGenero(rs.getString("genero"));
					musico.setAnioInicio(anioInicio);
					musico.setDescripcion(rs.getString("descripcion"));
					artista = musico;
				}else{
					Podcaster podcaster = new Podcaster();
					podcaster.setIdArtista(rs.getInt("id_artista"));
					podcaster.setNombre(rs.getString("nombre"));
					podcaster.setImagen(rs.getString("imagen"));
					podcaster.setGenero(rs.getString("genero"));
					podcaster.setAnioInicio(anioInicio);
					podcaster.setDescripcion(rs.getString("descripcion"));
					artista = podcaster;
				}
			}

		} catch(Exception e) {
			System.out.println("Error ArtistaDAO obtenerPorId: " + e.getMessage());
		}finally {
			cerrar(con, st, rs);
		}

	return artista;
	}

	/**
	 * Inserta un artista (musico o podcaster) usando el procedimiento almacenado.
	 *
	 * @param artista artista a insertar
	 * @return true si se ha insertado correctamente
	 */
	public boolean  insertar(Artista  artista) {
		boolean insertado = false ;
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_INSERTAR_ARTISTA);
			st.setString(1, artista.getNombre());
			st.setString(2, artista.getImagen());
			st.setString(3, artista.getGenero());
			st.setInt(4, artista.getAnioInicio());
			st.setString(5, artista.getDescripcion());
			st.setString(6, artista.getTipo().name());

			if(artista instanceof Musico){
				Musico musico = (Musico) artista;
				
				if (musico.getTipomusic() !=null) {
					st.setString(7, musico.getTipomusic().name());
				} else {
					st.setNull(7, java.sql.Types.VARCHAR);
				}
			}else{
				st.setNull(7, java.sql.Types.VARCHAR);
			}

			st.executeUpdate();
			insertado = true;

		} catch(SQLException sql) {
			System.out.println("Error BBDD insertar artista: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico insertar artista: " + e.getMessage());
		}finally{
			cerrar(con, st, null);
		}

		return insertado;
	}

	/**
	 * Modifica un artista existente.
	 *
	 * @param artista artista con los nuevos datos (id obligatorio)
	 * @return true si se ha modificado correctamente
	 */
	public boolean modificar(Artista artista) {
		boolean modificado =false;
		Connection con = null;
		CallableStatement st = null ;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_MODIFICAR_ARTISTA);
			st.setInt(1, artista.getIdArtista());
			st.setString(2, artista.getNombre());
			st.setString(3, artista.getImagen());
			st.setString(4, artista.getGenero());
			st.setInt(5, artista.getAnioInicio());
			st.setString(6, artista.getDescripcion());

			if (artista instanceof Musico) {
				Musico musico = (Musico) artista;
				
				if (musico.getTipomusic() != null){
					st.setString(7, musico.getTipomusic().name());
				}else {
					st.setNull(7, java.sql.Types.VARCHAR);
				}
			}else {
				st.setNull(7, java.sql.Types.VARCHAR);
			}

			st.executeUpdate();
			modificado =true;

		} catch (SQLException sql) {
			System.out.println("Error BBDD modificar artista: " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico modificar artista: " + e.getMessage());
		}finally{
			cerrar(con, st, null);
		}

	return modificado;
	}

	/**
	 * Borra un artista por su id.
	 *
	 * @param idArtista id del artista
	 * @return true si se ha borrado correctamente
	 */
	public boolean borrar(int idArtista) {
		boolean borrado = false;
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_BORRAR_ARTISTA);
			st.setInt(1, idArtista);
			st.executeUpdate();
			borrado = true;

		}catch (SQLException sql) {
			System.out.println("Error BBDD borrar artista: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico borrar artista: " + e.getMessage());
		}finally{
			cerrar(con, st, null);
		}

		return borrado;
	}

	/**
	 * Devuelve el id del ultimo artista insertado en la base de datos.
	 *
	 * @return id del ultimo artista o -1 si no hay ninguno
	 */
	public int  getUltimoId() {
		
		int idUltimo = -1;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try{
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.GET_ULTIMO_ID_ARTISTA);
			rs = st.executeQuery();

			if (rs.next()) {
				idUltimo = rs.getInt(1);
			}

		} catch (Exception e) {
			System.out.println("Error ArtistaDAO  getUltimoId: " + e.getMessage());
		} finally {
			cerrar(con, st, rs);
		}

	return idUltimo;
	}

	/**
	 * Convierte una fila del ResultSet en un Musico o Podcaster segun el tipo.
	 *
	 * @param rs fila del resultado de la consulta
	 * @return artista mapeado
	 * @throws SQLException si hay error al leer el ResultSet
	 */
	private Artista mapearArtista(ResultSet  rs) throws SQLException {
		
		Artista artista = null;
		int id = rs.getInt("id_artista");
		String nombre = rs.getString("nombre");
		String imagen = rs.getString("imagen");
		String genero = rs.getString("genero");
		int anioInicio = rs.getInt("anio_inicio");
		String descripcion = rs.getString("descripcion");
		String tipo = rs.getString("tipo");

		if ("MUSICO".equals(tipo) ) {
			String tipoMusicoStr = rs.getString("tipo_musico");
			TipoMusico tipoMusico;
			
			if (tipoMusicoStr !=null) {
				tipoMusico = TipoMusico.valueOf(tipoMusicoStr);
			}else {
				tipoMusico = TipoMusico.SOLISTA;
			}
			artista = new Musico(id, nombre, imagen, genero, anioInicio, descripcion, tipoMusico);
		}else{
			artista = new Podcaster(id, nombre, imagen, genero, anioInicio, descripcion);
		}

		return artista;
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

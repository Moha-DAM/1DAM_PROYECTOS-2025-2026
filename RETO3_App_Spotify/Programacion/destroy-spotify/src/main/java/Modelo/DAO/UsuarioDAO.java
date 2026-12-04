package Modelo.DAO;

import java.sql.*;
import java.time.LocalDate;
import Modelo.POO.*;
import Modelo.POO.enums.*;
import Modelo.POO.excepciones.*;
import Modelo.UTILS.*;

public class UsuarioDAO {

	/**
	 * Realiza el login de un usuario. Lanza excepcion si las credenciales son
	 * incorrectas.
	 *
	 * @param username nombre de usuario
	 * @param password contrasena del usuario
	 * @return usuario autenticado
	 * @throws LoginIncorrectoException si el usuario o la contrasena no coinciden
	 */
	public  Usuario login(String username, String password) throws LoginIncorrectoException {
		
		Usuario usuario =null;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs =null;

		try{
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_USUARIO_LOGIN);
			st.setString(1, username);
			st.setString(2, password);
			rs = st.executeQuery();

			if (rs.next()) {
				usuario = convertirAUsuario(rs);
			}

		} catch (SQLException sql) {
			System.out.println("Error BBDD UsuarioDAO login: " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico UsuarioDAO login: " + e.getMessage());
		} finally{
			cerrar(con, st, rs);
		}

		if (usuario ==null) {
			throw new LoginIncorrectoException("Usuario o contrasena incorrectos");
		}

		return usuario;
	}

	/**
	 * Registra un nuevo cliente FREE o PREMIUM en la base de datos. Lanza excepcion
	 * si el tipo es ADMIN o si el username ya existe.
	 *
	 * @param cliente  datos del cliente a registrar
	 * @param password contrasena del cliente
	 * @throws RegistroInvalidoException si el registro no es valido
	 */
	public  void registrarCliente(Cliente cliente, String password) throws RegistroInvalidoException {
		
		if(cliente.getTipo() == TipoUsuario.ADMIN) {
			throw new RegistroInvalidoException("No se puede registrar un usuario ADMIN");
		}
		
		if (existeUsername(cliente.getUsername())) {
			throw new RegistroInvalidoException("El nombre de usuario ya existe");
		}

		Connection con = null;
		CallableStatement st =null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_REGISTRAR_CLIENTE);
			st.setString(1, cliente.getNombre());
			st.setString(2, cliente.getApellido());
			st.setString(3, cliente.getIdioma());
			st.setString(4, cliente.getUsername());
			st.setString(5, password);
			st.setDate(6, Date.valueOf(cliente.getFechaNacimiento()));

			String tipoBD = "PREMIUM";
			
			if (cliente.getTipo() ==TipoUsuario.FREE) {
				tipoBD = "FREE";
			}
			st.setString(7, tipoBD);

			if (cliente instanceof ClientePremium ) {
				ClientePremium clientePremium = (ClientePremium) cliente;
				
				if (clientePremium.getFechaRenovacionPremium() !=null){
					st.setDate(8, Date.valueOf(clientePremium.getFechaRenovacionPremium()));
				} else{
					st.setNull(8, Types.DATE);
				}
			}else{
				st.setNull(8, Types.DATE);
			}

			st.executeUpdate();

		} catch(SQLException sql) {
			throw new RegistroInvalidoException("Error en registro: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico UsuarioDAO registrarCliente: " + e.getMessage());
		}finally {
			cerrar(con, st, null);
		}
	}

	/**
	 * Modifica los datos de un usuario existente.
	 *
	 * @param idUsuario id del usuario a modificar
	 * @param nombre    nuevo nombre
	 * @param apellido  nuevo apellido
	 * @param idioma    nuevo idioma
	 * @param password  nueva contrasena
	 * @return true si se ha modificado correctamente
	 */
	public boolean modificar (int idUsuario, String nombre, String apellido, String idioma, String password) {
		
		boolean modificado =false;
		Connection con = null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_MODIFICAR_USUARIO);
			st.setInt(1, idUsuario);
			st.setString(2, nombre);
			st.setString(3, apellido);
			st.setString(4, idioma);
			st.setString(5, password);
			st.executeUpdate();
			
			modificado = true;

		}catch (SQLException sql) {
			System.out.println("Error BBDD UsuarioDAO modificar: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico UsuarioDAO modificar: " + e.getMessage());
		}finally {
			cerrar(con, st, null);
		}

	return modificado;
	}

	/**
	 * Activa o renueva la suscripcion Premium de un usuario.
	 *
	 * @param idUsuario       id del usuario
	 * @param fechaRenovacion nueva fecha de renovacion
	 * @return true si se ha activado correctamente
	 */
	public boolean activarPremium (int idUsuario, LocalDate fechaRenovacion){
		
		boolean activado = false;
		Connection con =null;
		CallableStatement st = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareCall(SQL_Queries.CALL_ACTIVAR_PREMIUM);
			st.setInt(1, idUsuario);
			st.setDate(2, Date.valueOf(fechaRenovacion));
			st.executeUpdate();
			
			activado = true;

		}catch(SQLException sql) {
			System.out.println("Error BBDD UsuarioDAO activarPremium: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico UsuarioDAO activarPremium: " + e.getMessage());
		}finally {
			cerrar(con, st, null);
		}

	return activado;
	}

	/**
	 * Devuelve un usuario por su id.
	 *
	 * @param idUsuario id del usuario
	 * @return usuario encontrado o null si no existe
	 */
	public Usuario obtenerPorId(int  idUsuario) {
		
		Usuario usuario =null;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_USUARIO_BY_ID);
			st.setInt(1, idUsuario);
			rs = st.executeQuery();

			if (rs.next()) {
				usuario =convertirAUsuario(rs);
			}

		}catch (SQLException sql) {
			System.out.println("Error BBDD UsuarioDAO obtenerPorId: " + sql.getMessage());
		}catch (Exception e) {
			System.out.println("Error generico UsuarioDAO obtenerPorId: " + e.getMessage());
		}finally{
			cerrar(con, st, rs);
		}

		return usuario;
	}

	/**
	 * Comprueba si un nombre de usuario ya existe en la base de datos.
	 *
	 * @param username nombre de usuario a comprobar
	 * @return true si el username ya esta en uso
	 */
	public boolean existeUsername(String username) {
		
		boolean existe = false;
		
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DBUtils.getConnection();
			st = con.prepareStatement(SQL_Queries.SELECT_USUARIO_BY_USERNAME);
			st.setString(1, username);
			rs = st.executeQuery();
			
			existe = rs.next();

		} catch (SQLException sql) {
			System.out.println("Error BBDD UsuarioDAO existeUsername: " + sql.getMessage());
		} catch (Exception e) {
			System.out.println("Error generico UsuarioDAO existeUsername: " + e.getMessage());
		} finally {
			cerrar(con, st, rs);
		}

	return existe;
	}

	/**
	 * Convierte una fila del ResultSet en la subclase de Usuario correspondiente
	 * (Admin, ClientePremium o ClienteFree) segun el tipo almacenado en la base de
	 * datos.
	 *
	 * @param rs fila del resultado de la consulta
	 * @return usuario mapeado
	 * @throws SQLException si hay error al leer el ResultSet
	 */
	private Usuario convertirAUsuario (ResultSet  rs) throws SQLException {
		
		Usuario usuario = null;
		String tipo = rs.getString("tipo");

		int id = rs.getInt("id_usuario");
		String nombre = rs.getString("nombre");
		String apellido = rs.getString("apellido");
		String idioma = rs.getString("idioma");
		String username = rs.getString("username");
		String password = rs.getString("password");
		LocalDate fechaNacimiento = rs.getDate("fecha_nacimiento").toLocalDate();
		LocalDate fechaRegistro = rs.getDate("fecha_registro").toLocalDate();

		if ("ADMIN".equals(tipo)) {
			
			usuario = new Admin(id, nombre, apellido, idioma, username, password, fechaNacimiento, 0, fechaRegistro);
			
		}else if("PREMIUM".equals(tipo)){
			
			Date fechaRenovacionSql = rs.getDate("fecha_renovacion_premium");
			LocalDate fechaRenovacion = null;
			
			if (fechaRenovacionSql !=null) {
				fechaRenovacion = fechaRenovacionSql.toLocalDate();
			}
			usuario = new ClientePremium(id, nombre, apellido, idioma, username, password, fechaNacimiento,fechaRegistro, fechaRenovacion);
		}else{
			usuario =new ClienteFree(id, nombre, apellido, idioma, username, password, fechaNacimiento, fechaRegistro);
		}

	return usuario;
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

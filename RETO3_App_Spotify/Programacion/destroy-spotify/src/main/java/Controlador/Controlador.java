package Controlador;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import Modelo.DAO.*;
import Modelo.POO.*;
import Modelo.POO.enums.*;
import Modelo.POO.excepciones.*;

/**
 * Controlador principal de la aplicacion.
 * Se encarga de la logica entre la Vista y el Modelo (DAO).
 * Sigue el patron MVC (Modelo-Vista-Controlador).
 */
public class Controlador {

    private ArtistaDAO artistaDAO = new ArtistaDAO() ;
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private PodcastDAO podcastDAO = new PodcastDAO();
    private PlayListDAO playlistDAO = new PlayListDAO();
    private AnuncioDAO anuncioDAO = new AnuncioDAO();
    private AlbumDAO albumDAO = new AlbumDAO();
    private CancionDAO cancionDAO = new CancionDAO();
    private FavoritoDAO favoritoDAO = new FavoritoDAO();
    private ReproduccionDAO reproduccionDAO = new ReproduccionDAO();
   
    private Usuario usuarioActivo;
    

//===================== SESION =======================================0=======

    /**
     * Verifica usuario y contrasena y abre la sesion.
     *
     * @param username nombre de usuario
     * @param password contrasena
     * @return usuario autenticado
     * @throws LoginIncorrectoException si los datos son incorrectos
     */
    public Usuario login( String username, String password ) throws LoginIncorrectoException {
    	
        Usuario usuario = usuarioDAO.login(username, password);
        this.usuarioActivo = usuario;
        
       return usuario;
    }

    /**
     * Cierra la sesion actual.
     */
    public void cerrarSesion(){
        this.usuarioActivo = null;
    }

    /**
     * Devuelve el usuario que tiene la sesion activa.
     *
     * @return usuario activo o null si no hay sesion
     */
    public Usuario getUsuarioActivo() {
        Usuario usuario = usuarioActivo;
      return usuario;
    }

    /**
     * Devuelve el cliente activo si el usuario es un cliente (no admin).
     *
     * @return cliente activo o null si es admin
     */
    public Cliente getClienteActivo() {
    	
        Cliente cliente = null;
        
        if(usuarioActivo instanceof Cliente){
            cliente = (Cliente) usuarioActivo;
        }
       return cliente;
    }

    /**
     * Comprueba si el usuario activo es administrador.
     *
     * @return true si es admin
     */
    public boolean esAdmin() {
        boolean esAdmin = usuarioActivo != null && usuarioActivo.getTipo() ==TipoUsuario.ADMIN;
        
        return esAdmin;
    }

    /**
     * Devuelve el DAO de usuario.
     *
     * @return usuarioDAO
     */
    public UsuarioDAO getUsuarioDAO() {
        UsuarioDAO usuariodao = usuarioDAO;
        
        return usuariodao;
    }
    
  
    
//===================== USUARIO =====================================0================

    /**
     * Registra un cliente FREE.
     *
     * @param nombre nombre del cliente
     * @param apellido apellido del cliente
     * @param idioma idioma del cliente
     * @param username nombre de usuario
     * @param password contrasena
     * @param fechaNacimiento fecha de nacimiento
     * @throws RegistroInvalidoException si hay errores en los datos
     */
    public  void registrarFree(String nombre, String apellido, String idioma, String username, String password,
            					LocalDate fechaNacimiento) throws RegistroInvalidoException {
    	
        ClienteFree cliente = new ClienteFree();
        cliente.setNombre(nombre);
        cliente.setApellido(apellido);
        cliente.setIdioma(idioma);
        cliente.setUsername(username);
        cliente.setFechaNacimiento(fechaNacimiento) ;
        cliente.setFechaRegistro(LocalDate.now());
        cliente.setTipo(TipoUsuario.FREE);
        
        usuarioDAO.registrarCliente(cliente, password);    
    }

    /**
     * Registra un cliente PREMIUM.
     *
     * @param nombre nombre del cliente
     * @param apellido apellido del cliente
     * @param idioma idioma del cliente
     * @param username nombre de usuario
     * @param password contrasena
     * @param fechaNacimiento fecha de nacimiento
     * @param fechaRenovacion fecha de renovacion premium
     * @throws RegistroInvalidoException si hay errores en los datos
     */
    public void  registrarPremium(String nombre, String apellido, String idioma, String username, String password,
    							LocalDate fechaNacimiento, LocalDate fechaRenovacion) throws RegistroInvalidoException {
    	
        ClientePremium cliente = new ClientePremium();
        cliente.setNombre(nombre);
        cliente.setApellido(apellido);
        cliente.setIdioma(idioma);
        cliente.setUsername(username);
        cliente.setFechaNacimiento(fechaNacimiento) ;
        cliente.setFechaRegistro(LocalDate.now());
        cliente.setTipo(TipoUsuario.PREMIUM);
        cliente.setFechaRenovacionPremium(fechaRenovacion);
        
        usuarioDAO.registrarCliente(cliente, password) ;
    }

    
    /**
     * Modifica los datos del usuario activo.
     *
     * @param usuario usuario con los datos nuevos
     * @return true si se ha modificado correctamente
     */
    public boolean modificarUsuario(Usuario usuario) {
        boolean modificado = usuarioDAO.modificar(usuario.getIdUsuario(), usuario.getNombre(), usuario.getApellido(),
        					usuario.getIdioma(), usuario.getPassword());
        if(modificado){
            this.usuarioActivo = usuario;
        }
        
        return modificado;
    }

    
    /**
     * Activa el plan PREMIUM para el usuario indicado.
     *
     * @param idUsuario id del usuario
     * @param fechaRenovacion fecha de renovacion premium
     * @return true si se ha activado correctamente
     */
    public  boolean activarPremium(int idUsuario , LocalDate fechaRenovacion) {
    	
        boolean activado = usuarioDAO.activarPremium(idUsuario, fechaRenovacion) ;
        
        if(activado){
            this.usuarioActivo = usuarioDAO.obtenerPorId(idUsuario);
        }
     return activado;
    }

    
// ===================== ARTISTA ==========================================0======

    /**
     * Devuelve la lista de todos los musicos.
     *
     * @return lista de musicos
     */
    public ArrayList< Musico > getMusicos() {
        ArrayList<Musico> lstMusicos = artistaDAO.getMusicos() ;
        
        return lstMusicos;
    }

    /**
     * Devuelve el numero total de reproducciones de un artista.
     *
     * @param idArtista id del artista
     * @return numero de reproducciones
     */
    public  int getReproduccionesArtista(int idArtista) {
        int reproducciones = artistaDAO.getReproduccionesArtista(idArtista);
        
        return reproducciones;
    }

    
    /**
     * Devuelve el top de musicos con sus reproducciones filtradas.
     *
     * @param anio anio a filtrar (0 = todos)
     * @param mes mes a filtrar (0 = todos)
     * @param semana semana ISO (0 = todas)
     * @return lista de Object[] donde [0]=Musico, [1]=Integer (total reproducciones)
     */
    public ArrayList< Object[] > getTopMusicosFiltrado(int anio, int mes, int semana) {
        ArrayList<Object[]> lstTop = artistaDAO.getTopMusicosFiltrado(anio, mes, semana) ;
        
      return lstTop;
    }

    
    /**
     * Crea un nuevo musico en la base de datos.
     *
     * @param musico musico nuevo
     * @return true si se ha creado correctamente
     */
    public boolean crearMusico(Musico  musico) {
        boolean creado = artistaDAO.insertar(musico);
        
      return creado;
    }

    
    /**
     * Modifica un musico existente.
     *
     * @param musico musico con datos nuevos
     * @return true si se ha modificado
     */
    public  boolean modificarMusico(Musico musico) {
        boolean modificado = artistaDAO.modificar( musico ) ;
        
        return modificado;
    }

    /**
     * Borra un musico por su id.
     *
     * @param idMusico id del musico
     * @return true si se ha borrado
     */
    public  boolean borrarMusico(int  idMusico) {
        boolean borrado = artistaDAO.borrar(idMusico);
        
       return borrado;
    }

    /**
     * Crea un nuevo podcaster.
     *
     * @param podcaster podcaster nuevo
     * @return true si se ha creado
     */
    public boolean crearPodcaster( Podcaster podcaster) {
        boolean creado = artistaDAO.insertar(podcaster) ;
        
       return creado;
    }

    /**
     * Modifica un podcaster existente.
     *
     * @param podcaster podcaster con datos nuevos
     * @return true si se ha modificado
     */
    public boolean modificarPodcaster(Podcaster podcaster) {
        boolean modificado= artistaDAO.modificar(podcaster) ;
        
      return modificado;
    }

    
    /**
     * Borra un podcaster por su id.
     *
     * @param idPodcaster id del podcaster
     * @return true si se ha borrado
     */
    public boolean borrarPodcaster(int idPodcaster) {
        boolean  borrado = artistaDAO.borrar(idPodcaster);
        
      return borrado;
    }

    /**
     * Devuelve la lista de todos los podcasters.
     *
     * @return lista de podcasters
     */
    public ArrayList<Podcaster> getPodcasters() {
        ArrayList< Podcaster > lstPodcasters = artistaDAO.obtenerPodcasters();
        
       return lstPodcasters;
    }

    
    /**
     * Devuelve un podcaster por su id.
     *
     * @param idArtista id del podcaster
     * @return podcaster encontrado
     */
    public  Podcaster getPodcasterById(int idArtista) {
        Podcaster podcaster= (Podcaster) artistaDAO.obtenerPorId(idArtista) ;
        
      return podcaster;
    }

    
//===================== CANCION ==============================================================00================

    /**
     * Devuelve todas las canciones.
     *
     * @return lista de canciones
     */
    public ArrayList< Cancion > getTodasCanciones() {
    	
        ArrayList<Cancion> lstCanciones = cancionDAO.obtenerTodas();
        
        return lstCanciones;
    }

    /**
     * Devuelve las canciones de un album.
     *
     * @param idAlbum id del album
     * @return lista de canciones
     */
    public ArrayList< Cancion > getCancionesAlbum(int idAlbum) {
    	
        ArrayList<Cancion> lstCanciones = cancionDAO.getCancionesPorAlbum(idAlbum);
        
        return lstCanciones;
    }

    
    /**
     * Devuelve la lista de artistas invitados de una cancion.
     *
     * @param idCancion id de la cancion
     * @return lista de artistas invitados
     */
    public ArrayList<Artista> getArtistasInvitadosCancion(int  idCancion) {
        ArrayList< Artista > lstInvitados = cancionDAO.obtenerInvitados(idCancion);
        
        return lstInvitados;
    }

    /**
     * Crea una cancion nueva.
     *
     * @param cancion cancion a crear
     * @return true si se ha creado
     */
    public boolean crearCancion( Cancion cancion ) {
        boolean creado = cancionDAO.insertar(cancion);
        
       return creado;
    }

    
    /**
     * Modifica una cancion existente.
     *
     * @param cancion cancion con datos nuevos
     * @return true si se ha modificado
     */
    public boolean  modificarCancion(Cancion cancion) {
        boolean modificado = cancionDAO.modificar( cancion);
        
        return modificado;
    }

    /**
     * Borra una cancion por su id.
     *
     * @param idCancion id de la cancion
     * @return true si se ha borrado
     */
    public boolean borrarCancion(int idCancion) {
    	
        boolean borrado= cancionDAO.borrar(idCancion);
        
        return borrado;
    }

    /**
     * Exporta la informacion de una cancion a un fichero de texto en la carpeta Fichero/.
     *
     * @param cancion cancion a exportar
     * @param duracionTotal duracion en segundos
     * @throws IOException si hay un error al escribir el fichero
     */
    public void  exportarCancionAFichero(Cancion  cancion, int duracionTotal)  throws IOException{
    	
        java.io.File carpeta = new java.io.File("Fichero");
        
        if(!carpeta.exists()){
            carpeta.mkdirs();
        }
        
        String nombreFichero = cancion.getTitulo().replaceAll("[\\\\/:*?\"<>|]", "_");
        Album albumCompleto = null;
        
        if(cancion.getAlbum() != null){
            albumCompleto = albumDAO.obtenerPorId( cancion.getAlbum().getIdAlbum());
        }
        
        String nombreAlbum;
        
        if(albumCompleto != null){
            nombreAlbum = albumCompleto.getTitulo();
        } else {
            nombreAlbum = "Desconocido";
        }
        
        String nombreArtista;
        
        if(albumCompleto != null && albumCompleto.getMusico() !=null){
            nombreArtista = albumCompleto.getMusico().getNombre();
        } else{
            nombreArtista = "Desconocido";
        }
        
        int reproducciones = getReproduccionesDe(cancion.getIdAudio());
        int min = duracionTotal / 60;
        int seg = duracionTotal % 60;
        String tiempo = min + ":" + String.format( "%02d", seg);
        
        try(FileWriter fw = new FileWriter("Fichero/" + nombreFichero + ".txt")){
            fw.write("CANCION\n");
            fw.write("-------------------\n");
            fw.write("Titulo: " + cancion.getTitulo() + "\n");
            fw.write("Album: " + nombreAlbum + "\n");
            fw.write("Artista: " + nombreArtista + "\n");
            fw.write("Reproducciones: " + reproducciones + "\n");
            fw.write("Duracion: " + tiempo + "\n");
        }
    }

    
//===================== ALBUM =================================================================0000000=====

    /**
     * Devuelve todos los albumes.
     *
     * @return lista de albumes
     */
    public ArrayList< Album > getTodosAlbumes() {
        ArrayList< Album > lstAlbumes = albumDAO.obtenerTodos();
        
        return lstAlbumes;
    }

    /**
     * Devuelve los albumes de un artista.
     *
     * @param idArtista id del artista
     * @return lista de albumes
     */
    public ArrayList<Album> getAlbumesArtista( int idArtista) {
        ArrayList<Album> lstAlbumes = albumDAO.getAlbumesPorArtista(idArtista);
        
        return lstAlbumes;
    }

    /**
     * Crea un album nuevo.
     *
     * @param album album nuevo
     * @return true si se ha creado
     */
    public boolean crearAlbum(Album album) {
        boolean creado = albumDAO.insertar( album);
        
      return creado;
    }

    
    /**
     * Modifica un album existente.
     *
     * @param album album con datos nuevos
     * @return true si se ha modificado
     */
    public boolean  modificarAlbum(Album album) {
        boolean modificado = albumDAO.modificar(album);
        
     return modificado;
    }

    /**
     * Borra un album por id.
     *
     * @param idAlbum id del album
     * @return true si se ha borrado
     */
    public boolean  borrarAlbum(int idAlbum ) {
        boolean borrado = albumDAO.borrar(idAlbum);
        
     return borrado;
    }

 //===================== PODCAST ===================================================000000=======

    /**
     * Devuelve todos los podcasts.
     *
     * @return lista de podcasts
     */
    public ArrayList<Podcast> getTodosPodcasts() {
        ArrayList< Podcast > lstPodcasts = podcastDAO.obtenerTodos();
        
        return lstPodcasts;
    }

    /**
     * Devuelve la lista de podcasts de un podcaster.
     *
     * @param idPodcaster id del podcaster
     * @return lista de podcasts
     */
    public ArrayList<Podcast > getPodcastsDePodcaster(int idPodcaster) {
        ArrayList< Podcast> lstPodcasts =  podcastDAO.obtenerPorPodcaster(idPodcaster);
        
      return lstPodcasts;
    }

    
    /**
     * Devuelve un podcast por su id.
     *
     * @param idAudio id del podcast
     * @return podcast encontrado
     */
    public Podcast getPodcastById(int idAudio) {
    	
        Podcast podcast = podcastDAO.obtenerPorId(idAudio);
      return podcast;
    }

    /**
     * Crea un podcast nuevo.
     *
     * @param podcast podcast a crear
     * @return true si se ha creado
     */
    public boolean crearPodcast(Podcast podcast) {
        boolean creado = podcastDAO.insertar (podcast);
        
     return creado;
    }

    /**
     * Modifica un podcast existente.
     *
     * @param podcast podcast con datos nuevos
     * @return true si se ha modificado
     */
    public boolean modificarPodcast (Podcast podcast) {
    	
        boolean modificado = podcastDAO.modificar(podcast);
        
        return modificado;
    }

    
    /**
     * Borra un podcast por su id.
     *
     * @param idPodcast id del podcast
     * @return true si se ha borrado
     */
    public boolean borrarPodcast( int idPodcast ) {
        boolean borrado = podcastDAO.borrar(idPodcast);
        
        return borrado;
    }

    /**
     * Exporta la informacion de un podcast a un fichero de texto en la carpeta Fichero/.
     *
     * @param podcast podcast a exportar
     * @param podcaster podcaster del podcast
     * @param duracionTotal duracion en segundos
     * @throws IOException si hay un error al escribir el fichero
     */
    public void exportarPodcastAFichero(Podcast podcast, Podcaster podcaster, int duracionTotal) throws IOException {
    	
        java.io.File carpeta = new java.io.File( "Fichero");
        
        if(!carpeta.exists()){
            carpeta.mkdirs();
        }
        
        String nombreFichero = podcast.getTitulo().replaceAll("[\\\\/:*?\"<>|]", "_");
        String nombrePodcaster;
        
        if(podcaster != null){
            nombrePodcaster = podcaster.getNombre();
        } else {
            nombrePodcaster = "Desconocido";
        }
        String colaboradores = podcast.getColaboradores();
        
        if(colaboradores == null){
            colaboradores = "";
        }
        
        int reproducciones = getReproduccionesDe( podcast.getIdAudio());
        int min = duracionTotal / 60;
        int seg = duracionTotal % 60;
        String tiempo = min + ":" + String.format("%02d", seg);
        
        try(FileWriter fw = new FileWriter("Fichero/" + nombreFichero + ".txt")){
            fw.write("PODCAST\n");
            fw.write("-------------------\n");
            fw.write("Titulo: " + podcast.getTitulo() + "\n");
            fw.write("Podcaster: " + nombrePodcaster + "\n");
            fw.write("Descripcion: " + colaboradores + "\n");
            fw.write("Reproducciones: " + reproducciones + "\n");
            fw.write("Duracion: " + tiempo + "\n");
        }
    }

 //===================== PLAYLIST ========================================================================

    /**
     * Devuelve todas las playlists de la base de datos.
     * Se usa para estadisticas globales desde la administracion.
     *
     * @return lista con todas las playlists
     */
    public ArrayList<Playlist> getTodasPlaylists() {
        ArrayList< Playlist > lstPlaylists = playlistDAO.obtenerTodas();
        
      return lstPlaylists;
    }

    
    /**
     * Devuelve las playlists del usuario activo.
     *
     * @return lista de playlists del usuario activo
     */
    public ArrayList<Playlist> getPlaylistsUsuario() {
        ArrayList<Playlist> lstPlaylists = new ArrayList<>();
        
        if(usuarioActivo !=null){
            lstPlaylists = playlistDAO.obtenerPorUsuario( usuarioActivo.getIdUsuario());
        }
     return lstPlaylists;
    }

    
    /**
     * Devuelve una playlist por su id.
     *
     * @param idPlaylist id de la playlist
     * @return playlist encontrada
     */
    public  Playlist getPlaylistById(int idPlaylist) {
        Playlist playlist = playlistDAO.obtenerPorId(idPlaylist);
        
        return playlist;
    }

    
    /**
     * Busca una playlist del usuario activo por titulo.
     *
     * @param titulo titulo de la playlist
     * @return playlist encontrada o null si no existe
     */
    public Playlist getPlaylistPorTitulo(String titulo) {
        Playlist playlist = null;
        
        if(usuarioActivo !=null){
            playlist = playlistDAO.obtenerPorUsuarioYTitulo(usuarioActivo.getIdUsuario(), titulo);
        }
        return playlist;
    }

    
    /**
     * Crea una nueva playlist para el usuario activo.
     *
     * @param titulo titulo de la playlist
     * @return true si se ha creado correctamente
     * @throws LimiteFreeException si el usuario FREE supera el limite de playlists
     */
    public  boolean crearPlaylist(String titulo) throws LimiteFreeException {
        boolean creado = false;
        
        if(usuarioActivo != null){
        	
            Cliente cliente = getClienteActivo();
            int total = playlistDAO.contarPorUsuario( usuarioActivo.getIdUsuario());
            
            if(cliente !=null && !cliente.crearPlaylist(total)){ 
            	throw new LimiteFreeException("Un cliente FREE no puede tener mas de " + ClienteFree.MAX_PLAYLISTS+ " playlists. Hazte Premium");
            }
            
            creado = playlistDAO.crear(titulo, usuarioActivo.getIdUsuario());
        }
      return creado;
    }

    
    /**
     * Borra una playlist por su id.
     *
     * @param idPlaylist id de la playlist
     * @return true si se ha borrado correctamente
     */
     public boolean borrarPlaylist( int idPlaylist) {
        boolean borrado = playlistDAO.borrar(idPlaylist);
        
        return borrado;
    }

    /**
     * Anade un audio (cancion o podcast) a una playlist sin limite de cantidad.
     * Comprueba si ya existe antes de insertar.
     *
     * @param idPlaylist id de la playlist
     * @param idAudio id del audio (cancion o podcast) a anadir
     * @return 1 si se ha anadido, 0 si ya estaba en la playlist, -1 si hubo error
     */
    public  int anadirCancionPlaylist(int idPlaylist, int  idAudio) {
        int resultado = playlistDAO.anadirAudio(idPlaylist,  idAudio ) ;
        
        return resultado;
    }

    /**
     * Quita una cancion de una playlist.
     *
     * @param idPlaylist id de la playlist
     * @param idCancion id de la cancion
     * @return true si se ha quitado correctamente
     */
    public boolean quitarCancionPlaylist (int idPlaylist,  int idCancion) {
        boolean quitado = playlistDAO.quitarCancion(idPlaylist,  idCancion);
        
        return quitado;
    }

    
    /**
     * Devuelve las canciones de una playlist.
     *
     * @param idPlaylist id de la playlist
     * @return lista de canciones
     */
    public ArrayList< Cancion > getCancionesPlaylist(int idPlaylist){
        ArrayList<Cancion> lstCanciones = playlistDAO.obtenerCanciones(idPlaylist);
      return lstCanciones;
    }

    /**
     * Devuelve los podcasts anadidos a una playlist.
     *
     * @param idPlaylist id de la playlist
     * @return lista de podcasts de la playlist
     */
    public ArrayList<Podcast> getPodcastsPlaylist(int  idPlaylist) {
        ArrayList< Podcast > lstPodcasts = playlistDAO.obtenerPodcasts(idPlaylist);
        
        return lstPodcasts;
    }

    /**
     * Anade un audio (cancion o podcast) a una playlist buscandola por nombre.
     * Devuelve int para distinguir exito (1), duplicado (0) y error (-1).
     *
     * @param idUsuario id del usuario
     * @param nombrePlaylist nombre de la playlist
     * @param idAudio id del audio (cancion o podcast)
     * @return 1=anadido, 0=ya existia, -1=error
     */
    public int  anadirAudioPlaylistPorNombre(int idUsuario, String nombrePlaylist, int idAudio) {
        int resultado = playlistDAO.anadirAudioPlaylistPorNombre(idUsuario, nombrePlaylist, idAudio);
        
        return resultado;
    }

    /**
     * Anade una cancion a una playlist buscandola por nombre.
     * Metodo legacy para compatibilidad con canciones (devuelve boolean).
     *
     * @param idUsuario id del usuario
     * @param nombrePlaylist nombre de la playlist
     * @param idCancion id de la cancion
     * @return true si se ha anadido correctamente
     */
     public boolean anadirCancionPlaylistPorNombre(int idUsuario, String nombrePlaylist, int idCancion) {
        boolean anadido =playlistDAO.anadirCancionPlaylistPorNombre(idUsuario, nombrePlaylist, idCancion);
        
        return anadido;
    }

    /**
     * Exporta todas las playlists del usuario activo a un fichero de texto.
     *
     * @param ruta ruta del fichero de destino
     * @throws IOException si hay un error al escribir el fichero
     */
    public  void exportarPlaylists(String ruta)  throws IOException {
    	
        if(usuarioActivo ==null){
            throw new IOException("No hay usuario activo");
        }
        
        ArrayList<Playlist> lstPlaylists = getPlaylistsUsuario();
        
        try(BufferedWriter bw =new BufferedWriter( new FileWriter(ruta))){
        	
            for (Playlist playlist : lstPlaylists ){
                bw.write("PLAYLIST");
                bw.newLine();
                bw.write("-------------------");
                bw.newLine();
                bw.write("Titulo: " + playlist.getTitulo());
                bw.newLine();
                bw.write("Fecha: " + LocalDate.now());
                bw.newLine();
            
                ArrayList<Cancion> lstCanciones = getCancionesPlaylist(playlist.getIdPlaylist());
                
                for(Cancion cancion :  lstCanciones){
                    int dur = cancion.getDuracion();
                    String tiempo = (dur / 60) + ":" + String.format("%02d", dur % 60);
                    Album albumCompleto = null;
                    
                    if(cancion.getAlbum() !=null){
                        albumCompleto = albumDAO.obtenerPorId(cancion.getAlbum().getIdAlbum());
                    }
                    String nombreArtista;
                    
                    if(albumCompleto != null && albumCompleto.getMusico() != null){
                        nombreArtista = albumCompleto.getMusico().getNombre();
                    }else {
                        nombreArtista = "Desconocido";
                    }
                    
                    int reproducciones = getReproduccionesDe(cancion.getIdAudio());
                    bw.write("\nCANCION");
                    bw.newLine();
                    bw.write("-------------------");
                    bw.newLine();
                    bw.write("Id: " + cancion.getIdAudio());
                    bw.newLine();
                    bw.write("Titulo: " + cancion.getTitulo());
                    bw.newLine();
                    bw.write("Artista: " + nombreArtista);
                    bw.newLine();
                    bw.write("Reproducciones: " + reproducciones);
                    bw.newLine();
                    bw.write("Duracion: " + tiempo);
                    bw.newLine();
                }
          
                ArrayList< Podcast > lstPodcasts = getPodcastsPlaylist( playlist.getIdPlaylist());
                
                for(Podcast podcast : lstPodcasts){
                    int dur = podcast.getDuracion();
                    String tiempo = (dur / 60) + ":" + String.format("%02d", dur % 60);
                    String nombrePodcaster;
                    
                    if(podcast.getPodcaster() !=null){
                        nombrePodcaster = podcast.getPodcaster().getNombre();
                    } else {
                        nombrePodcaster = "Desconocido";
                    }
                    String descripcion;
                    
                    if(podcast.getColaboradores() != null && !podcast.getColaboradores().isEmpty()){
                        descripcion = podcast.getColaboradores();
                    } else{
                        descripcion = "Sin descripcion";
                    }
                    
                    int reproducciones = getReproduccionesDe(podcast.getIdAudio());
                    bw.write("\nPODCAST");
                    bw.newLine();
                    bw.write("-------------------");
                    bw.newLine();
                    bw.write("Id: " + podcast.getIdAudio());
                    bw.newLine();
                    bw.write("Titulo: " + podcast.getTitulo());
                    bw.newLine();
                    bw.write("Podcaster: " + nombrePodcaster);
                    bw.newLine();
                    bw.write("Descripcion: " + descripcion);
                    bw.newLine();
                    bw.write("Reproducciones: " + reproducciones);
                    bw.newLine();
                    bw.write("Duracion: " + tiempo);
                    bw.newLine();
                }
                bw.newLine();
            }
        }
    }

    
    /**
     * Importa playlists desde un fichero de texto, borrando las actuales.
     *
     * @param ruta ruta del fichero a leer
     * @throws IOException si hay un error al leer el fichero
     * @throws LimiteFreeException si se supera el limite FREE al importar
     */
     public void importarPlaylists( String ruta) throws IOException, LimiteFreeException  {
    	 
        if(usuarioActivo ==null){
            throw new IOException("No hay usuario activo");
        }
        
        for(Playlist playlist : getPlaylistsUsuario()){
            playlistDAO.borrar(playlist.getIdPlaylist());
        }
        
        try(BufferedReader lector = new BufferedReader( new FileReader(ruta))){
        	
            String linea;
            int idPlaylistActual = -1;
            boolean enPlaylist = false;
            boolean enAudio =false;
            
            while((linea = lector.readLine()) != null){
                linea = linea.trim();
                
                if(!linea.isEmpty()){
                	
                    if(linea.equals("PLAYLIST")){
                        enPlaylist = true;
                        enAudio = false;
                        idPlaylistActual = -1;
                        
                    } else if(linea.equals("CANCION") || linea.equals("PODCAST")){
                        enAudio = true;
                        
                    } else if(linea.startsWith("Titulo:") && enPlaylist && !enAudio){
                        String titulo = linea.substring("Titulo:".length()).trim();
                        crearPlaylist( titulo );
                        Playlist playlistNueva = getPlaylistPorTitulo(titulo);
                        
                        if(playlistNueva != null){
                            idPlaylistActual = playlistNueva.getIdPlaylist();
                        }
                        
                    } else if(linea.startsWith("Id:") && enAudio && idPlaylistActual > 0){
                        try{
                            int idAudio = Integer.parseInt(linea.substring("Id:".length()).trim());
                            anadirCancionPlaylist(idPlaylistActual, idAudio);
                        }catch(NumberFormatException ex){
                            System.out.println("Error leyendo id audio en importar: " + ex.getMessage());
                        }
                    }
                }
            }
        }
    }

     
     
  //===================== FAVORITOS =============================================================================================

    /**
     * Comprueba si un audio (cancion o podcast) ya esta en favoritos del usuario.
     *
     * @param idUsuario id del usuario
     * @param idAudio id del audio (cancion o podcast)
     * @return true si ya es favorito
     */
    public boolean esFavorito( int idUsuario, int idAudio) {
    	
        boolean esFavorito = favoritoDAO.esFavorito(idUsuario, idAudio);
        
        return esFavorito;
    }

    /**
     * Marca un audio (cancion o podcast) como favorito para el usuario indicado.
     *
     * @param idUsuario id del usuario
     * @param idAudio id del audio (cancion o podcast)
     * @return true si se ha marcado correctamente
     */
    public boolean  marcarFavorito(int idUsuario, int idAudio)  {
        boolean marcado = favoritoDAO.marcarFavorito(idUsuario, idAudio) ;
        
        return marcado;
    }

    
    /**
     * Quita un audio (cancion o podcast) de favoritos del usuario activo.
     *
     * @param idAudio id del audio a quitar
     * @return true si se ha quitado correctamente
     */
    public boolean quitarFavorito(int idAudio){
        boolean quitado = false;
        
        if(usuarioActivo !=null){
            quitado = favoritoDAO.quitarFavorito(usuarioActivo.getIdUsuario(), idAudio) ;
        }
        
       return quitado;
    }

    /**
     * Obtiene la lista de canciones favoritas del usuario activo.
     *
     * @return lista de canciones favoritas
     */
    public ArrayList< Cancion > getCancionesFavoritas()  {
        ArrayList<Cancion> lstFavoritas = new ArrayList<Cancion>();
        
        if(usuarioActivo != null){
            lstFavoritas = favoritoDAO.obtenerFavoritos(usuarioActivo.getIdUsuario());
        }
        
       return lstFavoritas;
    }

    
    /**
     * Obtiene la lista de podcasts favoritos del usuario activo.
     *
     * @return lista de podcasts favoritos
     */
    public ArrayList<Podcast> getPodcastsFavoritos() {
    	
        ArrayList<Podcast> lstFavoritos= new ArrayList<Podcast>();
        
        if(usuarioActivo !=null){
            lstFavoritos = favoritoDAO.obtenerPodcastsFavoritos(usuarioActivo.getIdUsuario()) ;
        }
        
       return lstFavoritos;
    }
    

 //===================== REPRODUCCION ======================================================================================000====

    /**
     * Registra una reproduccion de un audio para el usuario activo.
     *
     * @param idAudio id del audio reproducido
     * @return true si se ha registrado correctamente
     */
     public boolean registrarReproduccion(int idAudio) {
    	
        boolean registrado = false;
        
        if(usuarioActivo !=null){
            registrado = reproduccionDAO.registrarReproduccion(usuarioActivo.getIdUsuario(), idAudio);
        }
        
        return registrado;
    }

     
    /**
     * Devuelve el numero de reproducciones de un audio.
     *
     * @param idAudio id del audio
     * @return numero de reproducciones
     */
    public int getReproduccionesDe( int idAudio ) {
        int reproducciones = reproduccionDAO.contarReproduccionesAudio(idAudio) ;
        
       return reproducciones;
    }

    
    /**
     * Devuelve el numero de reproducciones de un audio filtrado por anio, mes y semana.
     * Cualquier parametro a 0 se ignora.
     *
     * @param idAudio id del audio
     * @param anio anio (0 = todos)
     * @param mes mes (0 = todos)
     * @param semana semana ISO (0 = todas)
     * @return numero de reproducciones
     */
    public int getReproduccionesFiltradas( int idAudio, int anio, int mes,  int semana ) {
        int reproducciones = reproduccionDAO.contarReproduccionesAudioFiltrado(idAudio, anio, mes, semana);
        
       return reproducciones;
    }

    
//===================== ANUNCIO ===========================================================================================

    /**
     * Obtiene un anuncio aleatorio desde la base de datos.
     *
     * @return anuncio aleatorio o null si no hay anuncios
     */
    public  Anuncio getAnuncioAleatorio() {
        Anuncio anuncio = anuncioDAO.obtenerAleatorio();
        
     return  anuncio;
    }

   
 //===================== ESTADISTICAS ========================================================================0

    /**
     * Exporta los datos de una tabla de estadisticas a un fichero .txt en la carpeta Fichero/.
     * Los datos se muestran como una tabla alineada con bordes ASCII.
     *
     * @param tipoActual nombre del tipo de estadistica
     * @param columnas nombres de las columnas de la tabla
     * @param filas filas de datos de la tabla
     * @throws IOException si hay un error al escribir el fichero
     */
     public void exportarEstadisticasAFichero(String tipoActual, String[] columnas , ArrayList<Object[]> filas) throws IOException {
       
    	java.io.File carpeta = new java.io.File("Fichero");
        
        if(!carpeta.exists()){
            carpeta.mkdirs();
        }
        
        String nombreTipo;
        
        if(tipoActual ==null){
            nombreTipo = "datos";
        } else {
            nombreTipo = tipoActual.replaceAll("[\\\\/:*?\"<>| ]", "_");
        }
        
        String nombreFichero = "estadisticas_" + nombreTipo + "_" +  LocalDate.now() + ".txt";
        int[] anchos = new int[columnas.length];
        
        for(int col = 0; col < columnas.length; col++ ){
            anchos[col] = columnas[col].length();
        }
        
        for(Object[] fila : filas){
        	
            for(int col = 0; col < fila.length; col++){
                String valor;
                
                if(fila[col] == null){
                    valor = "";
                } else {
                    valor = fila[col].toString() ;
                }
                
                if(valor.length() > anchos[col]){
                    anchos[col] = valor.length();
                }
            }
        }
        
        StringBuilder separador = new StringBuilder("+");
        
        for(int col = 0; col <  anchos.length; col++){
        	
            for(int i = 0; i < anchos[col] + 2; i++){
                separador.append("-");
            }
            separador.append("+");
        }
        
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("Fichero/" + nombreFichero))){
        	
            String encabezado = "Estadistica: " + tipoActual + "   |   Fecha: " + LocalDate.now();
            bw.write(encabezado);
            bw.newLine();
            bw.write(separador.toString());
            bw.newLine();
            StringBuilder filaHeader = new StringBuilder( "|");
            
            for(int col = 0; col < columnas.length; col++){
                String celda = String.format(" %-" + anchos[col] + "s ", columnas[col]);
                filaHeader.append(celda).append("|");
            }
            
            bw.write(filaHeader.toString());
            bw.newLine();
            bw.write(separador.toString());
            bw.newLine();
            
            for(Object[] fila : filas){
                StringBuilder filaTxt = new StringBuilder("|");
                
                for(int col = 0; col < fila.length; col++){
                    String valor;
                    
                    if(fila[col] == null){
                        valor = "";
                    }else{
                        valor = fila[col].toString();
                    }
                    
                    String celda = String.format(" %-" + anchos[col] + "s ", valor);
                    filaTxt.append(celda).append("|");
                }
                
                bw.write(filaTxt.toString());
                bw.newLine();
            }
            
            bw.write(separador.toString()) ;
            bw.newLine();
        }
    }
}
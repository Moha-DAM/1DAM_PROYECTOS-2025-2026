// Cogemos el id del artista desde la URL
const parametros = new URLSearchParams(window.location.search);
const idArtista = parametros.get("id");

// Elementos de la pagina
const imagenArtista = document.getElementById("imagen-artista");
const nombreArtista = document.getElementById("nombre-artista");
const infoArtista = document.getElementById("info-artista");
const listaAlbumes = document.getElementById("lista-albumes");

// Leemos el archivo XML
const xmlrequest = new XMLHttpRequest();
xmlrequest.open("GET", "../data/xml/datos.xml", true);
xmlrequest.send();

xmlrequest.onload = function () {
  const xml = xmlrequest.responseXML;
  buscarArtista(xml);
};

// Busca el artista dentro del XML
function buscarArtista(xml) {
  const artistas = xml.getElementsByTagName("artista");

  let artistaEncontrado = null;

  for (let i = 0; i < artistas.length; i++) {
    if (artistas[i].getAttribute("id") === idArtista) {
      artistaEncontrado = artistas[i];
    }
  }

  if (artistaEncontrado === null) {
    nombreArtista.textContent = "Artista no encontrado";
  } else {
    mostrarArtista(artistaEncontrado);
  }
}

// Devuelve el texto de una etiqueta
function obtenerTexto(elemento, etiqueta) {
  let resultado = "";
  const datos = elemento.getElementsByTagName(etiqueta);

  if (datos.length > 0) {
    resultado = datos[0].textContent;
  }

  return resultado;
}

// mostrar los datos del artista
function mostrarArtista(artista) {
  const nombre = obtenerTexto(artista, "nombre");
  const genero = obtenerTexto(artista, "genero");
  const descripcion = obtenerTexto(artista, "descripcion");
  const imagen = obtenerTexto(artista, "imagen").replace("img/", "../Multi/images/artistas/");
  const albumes = artista.getElementsByTagName("album");

  imagenArtista.src = imagen;
  imagenArtista.alt = nombre;
  nombreArtista.textContent = nombre;
  infoArtista.textContent = genero + " · " + descripcion;

  mostrarAlbumes(albumes);
}

// Mmostrar los albumes del artista
function mostrarAlbumes(albumes) {
  let tarjetasAlbumes = "";

  for (let i = 0; i < albumes.length; i++) {
    const album = albumes[i];

    const idAlbum = album.getAttribute("id");
    const titulo = obtenerTexto(album, "titulo");
    const anio = obtenerTexto(album, "anio_publicacion");
    const portada = obtenerTexto(album, "imagen_portada").replace("img/", "../Multi/images/albumes/");
    const numeroCanciones = album.getElementsByTagName("cancion").length;

    tarjetasAlbumes = tarjetasAlbumes + `
      <a class="card-spotify" href="album.html?id=${idAlbum}">
        <img src="${portada}" alt="${titulo}">
        <h3>${titulo}</h3>
        <p>${anio} · ${numeroCanciones} canciones</p>
      </a>
    `;
  }

  listaAlbumes.innerHTML = tarjetasAlbumes;
}
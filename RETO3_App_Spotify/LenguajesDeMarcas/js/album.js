// Cogemos el id del album desde la URL
const parametros = new URLSearchParams(window.location.search);
const idAlbum = parametros.get("id");

// Elementos de la pagina
const imagenAlbum = document.getElementById("imagen-album");
const tituloAlbum = document.getElementById("titulo-album");
const infoAlbum = document.getElementById("info-album");
const tablaCanciones = document.getElementById("tabla-canciones");

// Variables para controlar el audio
let audioActual = new Audio();
let filaActual = null;

// Leemos el archivo XML
const xmlrequest = new XMLHttpRequest();
xmlrequest.open("GET", "../data/xml/datos.xml", true);
xmlrequest.send();

xmlrequest.onload = function () {
  const xml = xmlrequest.responseXML;
  buscarAlbum(xml);
};

// Busca el album dentro del XML
function buscarAlbum(xml) {
  const albumes = xml.getElementsByTagName("album");

  let albumEncontrado = null;
  let nombreArtista = "";

  for (let i = 0; i < albumes.length; i++) {
    if (albumes[i].getAttribute("id") === idAlbum) {
      albumEncontrado = albumes[i];
      nombreArtista = albumes[i].parentNode.parentNode.getElementsByTagName("nombre")[0].textContent;
    }
  }

  if (albumEncontrado === null) {
    tituloAlbum.textContent = "Álbum no encontrado";
  } else {
    mostrarAlbum(albumEncontrado, nombreArtista);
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

// Convierte segundos a formato minutos:segundos
function convertirDuracion(segundos) {
  const total = parseInt(segundos);
  const minutos = Math.floor(total / 60);
  const resto = total % 60;

  return minutos + ":" + resto.toString().padStart(2, "0");
}

// Muestra los datos del album
function mostrarAlbum(album, artista) {
  const titulo = obtenerTexto(album, "titulo");
  const anio = obtenerTexto(album, "anio_publicacion");
  const portada = obtenerTexto(album, "imagen_portada").replace("img/", "../Multi/images/albumes/");
  const canciones = album.getElementsByTagName("cancion");

  let filasCanciones = "";
  let totalSegundos = 0;

  for (let i = 0; i < canciones.length; i++) {
    const cancion = canciones[i];

    const tituloCancion = obtenerTexto(cancion, "titulo");
    const duracion = obtenerTexto(cancion, "duracion");
    const audio = obtenerTexto(cancion, "audio");

    totalSegundos = totalSegundos + parseInt(duracion);

    filasCanciones = filasCanciones + `
      <tr class="fila-cancion" data-duracion="${duracion}" data-audio="../Multi/${audio}">
        <td class="numero-track">
          <button class="boton-play-cancion" type="button" onclick="reproducirCancion(this)">▶</button>
        </td>
        <td class="nombre-track">
          <strong>${tituloCancion}</strong>
          <span>${artista}</span>
        </td>
        <td class="duracion-track">${convertirDuracion(duracion)}</td>
      </tr>
    `;
  }

  const minutosTotales = Math.floor(totalSegundos / 60);
  const segundosTotales = totalSegundos % 60;

  imagenAlbum.src = portada;
  imagenAlbum.alt = titulo;
  tituloAlbum.textContent = titulo;

  infoAlbum.textContent =
    artista + " · " + anio + " · " + canciones.length +
    " canciones, " + minutosTotales + " min " + segundosTotales + " s";

  tablaCanciones.innerHTML = filasCanciones;
}

// Reproduce o pausa una canción
function reproducirCancion(boton) {
  const fila = boton.parentNode.parentNode;
  const rutaAudio = fila.dataset.audio;

  if (rutaAudio === "../Multi/") {
    alert("No hay audio disponible para esta cancion");
  } else {
    if (filaActual === fila && audioActual.paused === false) {
      pausarCancion(boton, fila);
    } else {
      reproducirNuevaCancion(boton, fila, rutaAudio);
    }
  }
}

// Pausa la canción actual
function pausarCancion(boton, fila) {
  audioActual.pause();
  boton.textContent = "▶";
  fila.classList.remove("cancion-activa");
}

// Reproduce una nueva canción
function reproducirNuevaCancion(boton, fila, rutaAudio) {
  pararCancionAnterior();

  audioActual = new Audio(rutaAudio);
  audioActual.play();

  boton.textContent = "⏸";
  fila.classList.add("cancion-activa");
  filaActual = fila;
}

// Para la canción anterior
function pararCancionAnterior() {
  if (filaActual !== null) {
    filaActual.classList.remove("cancion-activa");

    const botonAnterior = filaActual.querySelector(".boton-play-cancion");

    if (botonAnterior !== null) {
      botonAnterior.textContent = "▶";
    }
  }

  audioActual.pause();
}
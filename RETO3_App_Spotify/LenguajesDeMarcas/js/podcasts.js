// Cogemos el id del podcaster desde la URL
const parametros = new URLSearchParams(window.location.search);
const idPodcaster = parametros.get("id");

// Elementos de la pagina
const imagenPodcaster = document.getElementById("imagen-podcaster");
const nombrePodcaster = document.getElementById("nombre-podcaster");
const infoPodcaster = document.getElementById("info-podcaster");
const listaPodcasts = document.getElementById("lista-podcasts");

// Variables para controlar el audio
let audioPodcastActual = new Audio();
let podcastActual = null;

// Leemos el archivo XML
const xmlrequest = new XMLHttpRequest();
xmlrequest.open("GET", "../data/xml/datos.xml", true);
xmlrequest.send();

xmlrequest.onload = function () {
  const xml = xmlrequest.responseXML;
  buscarPodcaster(xml);
};

// Busca el podcaster dentro del XML
function buscarPodcaster(xml) {
  const podcasters = xml.getElementsByTagName("podcaster");

  let podcasterEncontrado = null;

  for (let i = 0; i < podcasters.length; i++) {
    if (podcasters[i].getAttribute("id") === idPodcaster) {
      podcasterEncontrado = podcasters[i];
    }
  }

  if (podcasterEncontrado === null) {
    nombrePodcaster.textContent = "Podcaster no encontrado";
  } else {
    mostrarPodcaster(podcasterEncontrado);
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

// Convierte segundos a minutos
function convertirDuracion(segundos) {
  const total = parseInt(segundos);
  const minutos = Math.floor(total / 60);

  return minutos + " min";
}

// Muestra los datos del podcaster
function mostrarPodcaster(podcaster) {
  const nombre = obtenerTexto(podcaster, "nombre");
  const genero = obtenerTexto(podcaster, "genero");
  const descripcion = obtenerTexto(podcaster, "descripcion");
  const imagen = obtenerTexto(podcaster, "imagen").replace("img/", "../Multi/images/podcasters/");
  const podcasts = podcaster.getElementsByTagName("podcast");

  imagenPodcaster.src = imagen;
  imagenPodcaster.alt = nombre;
  nombrePodcaster.textContent = nombre;
  infoPodcaster.textContent = genero + " · " + descripcion;

  mostrarPodcasts(podcasts);
}

// Muestra los podcasts del podcaster
function mostrarPodcasts(podcasts) {
  let tarjetasPodcasts = "";

  for (let i = 0; i < podcasts.length; i++) {
    const podcast = podcasts[i];

    const titulo = obtenerTexto(podcast, "titulo");
    const imagen = obtenerTexto(podcast, "imagen").replace("img/", "../Multi/images/podcasters/");
    const duracion = obtenerTexto(podcast, "duracion");
    const colaboradores = obtenerTexto(podcast, "colaboradores");
    const audio = obtenerTexto(podcast, "audio");

    tarjetasPodcasts = tarjetasPodcasts + `
      <article class="card-spotify podcast-card" data-audio="../Multi/${audio}">
        <button class="boton-play-podcast" type="button" onclick="reproducirPodcast(this)">▶</button>
        <img src="${imagen}" alt="${titulo}">
        <h3>${titulo}</h3>
        <p>${convertirDuracion(duracion)}</p>
        <p>${colaboradores}</p>
      </article>
    `;
  }

  listaPodcasts.innerHTML = tarjetasPodcasts;
}

// Reproduce o pausa un podcast
function reproducirPodcast(boton) {
  const tarjeta = boton.parentNode;
  const rutaAudio = tarjeta.dataset.audio;

  if (rutaAudio === "../Multi/") {
    alert("No hay audio disponible para este podcast");
  } else {
    if (podcastActual === tarjeta && audioPodcastActual.paused === false) {
      pausarPodcast(boton, tarjeta);
    } else {
      reproducirNuevoPodcast(boton, tarjeta, rutaAudio);
    }
  }
}

// Pausa el podcast actual
function pausarPodcast(boton, tarjeta) {
  audioPodcastActual.pause();
  boton.textContent = "▶";
  tarjeta.classList.remove("podcast-activo");
}

// Reproduce un nuevo podcast
function reproducirNuevoPodcast(boton, tarjeta, rutaAudio) {
  pararPodcastAnterior();

  audioPodcastActual = new Audio(rutaAudio);
  audioPodcastActual.play();

  boton.textContent = "⏸";
  tarjeta.classList.add("podcast-activo");
  podcastActual = tarjeta;
}

// Para el podcast anterior
function pararPodcastAnterior() {
  if (podcastActual !== null) {
    podcastActual.classList.remove("podcast-activo");

    const botonAnterior = podcastActual.querySelector(".boton-play-podcast");

    if (botonAnterior !== null) {
      botonAnterior.textContent = "▶";
    }
  }

  audioPodcastActual.pause();
}
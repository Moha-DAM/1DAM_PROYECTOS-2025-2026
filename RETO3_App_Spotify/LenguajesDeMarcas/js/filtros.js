// Filtro de artistas
function filtrarArtistas() {
    const filtroArtista = document.getElementById("filtroGeneroArtista");
    const artistas = document.querySelectorAll("#artistas .card-spotify");

    if (filtroArtista !== null) {
        const generoSeleccionado = filtroArtista.value;

        for (let i = 0; i < artistas.length; i++) {
            const generoArtista = artistas[i].dataset.genero;

            if (generoSeleccionado === "todos" || generoArtista === generoSeleccionado) {
                artistas[i].classList.remove("oculto");
            } else {
                artistas[i].classList.add("oculto");
            }
        }
    }
}


// Filtro de albumes
function filtrarAlbumes() {
    const filtroAlbum = document.getElementById("filtroAnioAlbum");
    const albumes = document.querySelectorAll("#albumes .card-spotify");

    if (filtroAlbum !== null) {
        const anioSeleccionado = filtroAlbum.value;

        for (let i = 0; i < albumes.length; i++) {
            const anioAlbum = parseInt(albumes[i].dataset.anio);

            if (
                anioSeleccionado === "todos" ||
                anioAlbum === parseInt(anioSeleccionado) ||
                anioSeleccionado === "anteriores" && anioAlbum < 2023
            ) {
                albumes[i].classList.remove("oculto");
            } else {
                albumes[i].classList.add("oculto");
            }
        }
    }
}


// Filtro de canciones
function filtrarCanciones() {
    const filtroCancion = document.getElementById("filtroDuracionCancion");
    const canciones = document.querySelectorAll("#canciones .card-spotify");

    if (filtroCancion !== null) {
        const duracionSeleccionada = filtroCancion.value;

        for (let i = 0; i < canciones.length; i++) {
            const duracion = canciones[i].dataset.duracion;
            const segundos = convertirASegundos(duracion);

            if (
                duracionSeleccionada === "todos" ||
                duracionSeleccionada === "corta" && segundos < 180 ||
                duracionSeleccionada === "media" && segundos >= 180 && segundos <= 240 ||
                duracionSeleccionada === "larga" && segundos > 240
            ) {
                canciones[i].classList.remove("oculto");
            } else {
                canciones[i].classList.add("oculto");
            }
        }
    }
}


// Convierte la duracion a segundos
function convertirASegundos(duracion) {
    let segundosTotales = 0;

    if (duracion !== undefined && duracion !== "") {
        duracion = duracion.trim();

        if (duracion.includes(":")) {
            const partes = duracion.split(":");
            const minutos = parseInt(partes[0], 10);
            const segundos = parseInt(partes[1], 10);

            segundosTotales = minutos * 60 + segundos;
        } else {
            segundosTotales = parseInt(duracion, 10);
        }
    }

    return segundosTotales;
}


// Filtro de podcasts
function filtrarPodcasts() {
    const filtroPodcast = document.getElementById("filtroGeneroPodcast");
    const podcasts = document.querySelectorAll("#podcasters .card-spotify");

    if (filtroPodcast !== null) {
        const generoSeleccionado = filtroPodcast.value;

        for (let i = 0; i < podcasts.length; i++) {
            const generoPodcast = podcasts[i].dataset.genero;

            if (generoSeleccionado === "todos" || generoPodcast === generoSeleccionado) {
                podcasts[i].classList.remove("oculto");
            } else {
                podcasts[i].classList.add("oculto");
            }
        }
    }
}


// Audio del catalogo
let audioCatalogo = new Audio();
let botonCatalogoActual = null;


// Reproduce una cancion del catalogo
function reproducirCancionCatalogo(boton) {
    const tarjeta = boton.parentNode.parentNode;
    const audio = tarjeta.dataset.audio;
    const rutaAudio = "../../Multi/" + audio;

    if (audio === "" || audio === undefined) {
        alert("No hay audio disponible para esta cancion");
    } else {
        if (botonCatalogoActual === boton && audioCatalogo.paused === false) {
            pausarCancionCatalogo(boton, tarjeta);
        } else {
            reproducirNuevaCancionCatalogo(boton, tarjeta, rutaAudio);
        }
    }
}


// Pausa la cancion actual del catalogo
function pausarCancionCatalogo(boton, tarjeta) {
    audioCatalogo.pause();
    boton.textContent = "▶";
    tarjeta.classList.remove("cancion-activa");
}


// Reproduce una nueva cancion del catalogo
function reproducirNuevaCancionCatalogo(boton, tarjeta, rutaAudio) {
    pararCancionCatalogo();

    audioCatalogo = new Audio(rutaAudio);
    audioCatalogo.play();

    boton.textContent = "⏸";
    tarjeta.classList.add("cancion-activa");
    botonCatalogoActual = boton;
}


// Para la cancion anterior del catalogo
function pararCancionCatalogo() {
    if (botonCatalogoActual !== null) {
        botonCatalogoActual.textContent = "▶";

        const tarjetaAnterior = botonCatalogoActual.parentNode.parentNode;
        tarjetaAnterior.classList.remove("cancion-activa");
    }

    audioCatalogo.pause();
}
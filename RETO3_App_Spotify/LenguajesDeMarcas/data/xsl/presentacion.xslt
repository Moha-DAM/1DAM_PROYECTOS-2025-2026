<?xml version="1.0" encoding="UTF-8"?>

<xsl:stylesheet version="1.0"
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8" indent="yes" />

    <!-- plantilla principal del XML -->
    <xsl:template match="/plataforma_musica">
        <html lang="es">
            <head>
                <meta charset="UTF-8" />
                <title>Datos universo musical</title>
                <link rel="stylesheet" href="../../css/style.css" />
            </head>

            <body>
                <div class="contenedor-principal">

                    <!-- Cabecera de la página -->
                    <header class="cabecera">
                        <div class="area-logo">
                            <img class="logo-header"
                                src="../../Multi/images/spotify-icon.png"
                                width="48"
                                height="48"
                                alt="Spotify Icon" />
                            <h1>Universo Musical</h1>
                        </div>

                        <a class="boton-salir" href="../../pages/login.html">Salir</a>
                    </header>

                    <!-- Menu de navegación -->
                    <nav class="navegacion">
                        <a class="enlace-nav activo" href="../xml/datos.xml">Catálogo</a>
                        <a class="enlace-nav" href="#artistas">Artistas</a>
                        <a class="enlace-nav" href="#albumes">Álbumes</a>
                        <a class="enlace-nav" href="#canciones">Canciones</a>
                        <a class="enlace-nav" href="#podcasters">Podcasts</a>
                    </nav>

                    <!-- Contenido principal -->
                    <main class="contenido-principal">

                        <div class="mensaje-bienvenida">
                            <p>Bienvenido al catálogo de Universo Musical</p>
                        </div>

                        <!-- Seccion de artistas -->
                        <section id="artistas" class="seccion-spotify">
                            <div class="filtro-spotify">
                                <span>Filtrar artistas</span>

                                 <select id="filtroGeneroArtista" onchange="filtrarArtistas()">
                                    <option value="todos">Todos los géneros</option>
                                    <option value="Pop">Pop</option>
                                    <option value="Rock">Rock</option>
                                    <option value="Trap">Trap</option>
                                    <option value="Urbano">Urbano</option>
                                    <option value="Reggaeton">Reggaeton</option>
                                    <option value="Electrónica">Electrónica</option>
                                    <option value="Alternative">Alternative</option>
                                </select>
                            </div>

                            <div class="cabecera-seccion">
                                <h2 class="titulo-seccion">Artistas populares</h2>
                            </div>

                            <div class="fila-horizontal">
                                <xsl:for-each select="artistas/artista">
                                    <article class="card-spotify artista">
                                        <xsl:attribute name="data-genero">
                                            <xsl:value-of select="genero" />
                                        </xsl:attribute>

                                        <a>
                                            <xsl:attribute name="href">
                                                <xsl:value-of select="concat('../../pages/artista.html?id=', @id)" />
                                            </xsl:attribute>

                                            <img>
                                                <xsl:attribute name="src">
                                                    <xsl:value-of select="concat('../../Multi/images/artistas/', substring-after(imagen, 'img/'))" />
                                                </xsl:attribute>

                                                <xsl:attribute name="alt">
                                                    <xsl:value-of select="nombre" />
                                                </xsl:attribute>
                                            </img>

                                            <h3>
                                                <xsl:value-of select="nombre" />
                                            </h3>

                                            <p>Artista</p>
                                        </a>
                                    </article>
                                </xsl:for-each>
                            </div>
                        </section>

                        <!-- Seccion de albumes -->
                        <section id="albumes" class="seccion-spotify">
                            <div class="filtro-spotify">
                                <span>Filtrar álbumes</span>

                                <select id="filtroAnioAlbum" onchange="filtrarAlbumes()">
                                    <option value="todos">Todos los años</option>
                                    <option value="2026">2026</option>
                                    <option value="2025">2025</option>
                                    <option value="2024">2024</option>
                                    <option value="2023">2023</option>
                                    <option value="anteriores">Anteriores</option>
                                </select>
                            </div>

                            <h2 class="titulo-seccion">Álbumes y sencillos populares</h2>

                            <div class="fila-horizontal">
                                <xsl:for-each select="artistas/artista/albumes/album">
                                    <article class="card-spotify">
                                        <xsl:attribute name="data-anio">
                                            <xsl:value-of select="anio_publicacion" />
                                        </xsl:attribute>

                                        <a>
                                            <xsl:attribute name="href">
                                                <xsl:value-of select="concat('../../pages/album.html?id=', @id)" />
                                            </xsl:attribute>

                                            <img>
                                                <xsl:attribute name="src">
                                                    <xsl:value-of select="concat('../../Multi/images/albumes/', substring-after(imagen_portada, 'img/'))" />
                                                </xsl:attribute>

                                                <xsl:attribute name="alt">
                                                    <xsl:value-of select="titulo" />
                                                </xsl:attribute>
                                            </img>

                                            <h3>
                                                <xsl:value-of select="titulo" />
                                            </h3>

                                            <p>
                                                <xsl:value-of select="../../nombre" />
                                            </p>

                                            <p>
                                                <xsl:value-of select="anio_publicacion" /> · Álbum
                                            </p>
                                        </a>
                                    </article>
                                </xsl:for-each>
                            </div>
                        </section>

                        <!-- Seccion de canciones -->
                        <section id="canciones" class="seccion-spotify">
                            <div class="filtro-spotify">
                                <span>Filtrar canciones</span>

                                 <select id="filtroDuracionCancion" onchange="filtrarCanciones()">
                                    <option value="todos">Todas las duraciones</option>
                                    <option value="corta">Menos de 3 minutos</option>
                                    <option value="media">Entre 3 y 4 minutos</option>
                                    <option value="larga">Más de 4 minutos</option>
                                </select>
                            </div>

                            <div class="cabecera-seccion">
                                <h2 class="titulo-seccion">Canciones populares</h2>
                            </div>

                            <div class="fila-horizontal">
                                <xsl:for-each select="artistas/artista/albumes/album/canciones/cancion">
                                    <article class="card-spotify cancion">
                                        <xsl:attribute name="data-duracion">
                                            <xsl:value-of select="duracion" />
                                        </xsl:attribute>

                                        <xsl:attribute name="data-audio">
                                            <xsl:value-of select="audio" />
                                        </xsl:attribute>

                                        <div class="contenedor-imagen-card">
                                            <img>
                                                <xsl:attribute name="src">
                                                    <xsl:value-of select="concat('../../Multi/images/albumes/', substring-after(../../imagen_portada, 'img/'))" />
                                                </xsl:attribute>

                                                <xsl:attribute name="alt">
                                                    <xsl:value-of select="titulo" />
                                                </xsl:attribute>
                                            </img>

                                            <button class="boton-play-card" type="button" onclick="reproducirCancionCatalogo(this)">▶</button>
                                        </div>

                                        <h3><xsl:value-of select="titulo" /></h3>
                                        
                                        <p><xsl:value-of select="../../../../nombre" /></p>
                                        <p><xsl:value-of select="duracion" /> segundos · Canción</p>
                                    </article>
                                </xsl:for-each>
                            </div>
                        </section>

                        <!-- Secion de podcasts -->
                        <section id="podcasters" class="seccion-spotify">
                            <div class="filtro-spotify">
                                <span>Filtrar podcasts</span>

                                 <select id="filtroGeneroPodcast" onchange="filtrarPodcasts()">
                                    <option value="todos">Todos los géneros</option>
                                    <option value="Tecnología">Tecnología</option>
                                    <option value="Comedia">Comedia</option>
                                    <option value="Historia">Historia</option>
                                    <option value="Cine">Cine</option>
                                    <option value="Deportes">Deportes</option>
                                </select>
                            </div>

                            <h2 class="titulo-seccion">Podcasts populares</h2>

                            <div class="fila-horizontal">
                                <xsl:for-each select="podcasters/podcaster">
                                    <article class="card-spotify artista">
                                        <xsl:attribute name="data-genero">
                                            <xsl:value-of select="genero" />
                                        </xsl:attribute>

                                        <a>
                                            <xsl:attribute name="href">
                                                <xsl:value-of select="concat('../../pages/podcasts.html?id=', @id)" />
                                            </xsl:attribute>

                                            <img>
                                                <xsl:attribute name="src">
                                                    <xsl:value-of select="concat('../../Multi/images/podcasters/', substring-after(imagen, 'img/'))" />
                                                </xsl:attribute>

                                                <xsl:attribute name="alt">
                                                    <xsl:value-of select="nombre" />
                                                </xsl:attribute>
                                            </img>

                                            <h3>
                                                <xsl:value-of select="nombre" />
                                            </h3>

                                            <p>
                                                <xsl:value-of select="genero" />
                                            </p>
                                        </a>
                                    </article>
                                </xsl:for-each>
                            </div>
                        </section>
                    </main>

                    <!--pie de pagina-->
                    <footer class="pie-pagina">
                        <p>© 2026 Universo Musical - Intranet Corporativa</p>
                    </footer>

                </div>
                <script src="../../js/filtros.js"></script>
            </body>
        </html>
    </xsl:template>

</xsl:stylesheet>
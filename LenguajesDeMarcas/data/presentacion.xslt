<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8" indent="yes"/>
    <xsl:strip-space elements="*"/>

    <!-- Template principal -->
    <xsl:template match="plataforma_musica">
        <html lang="es">
            <head>
                <meta charset="UTF-8"/>
                <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
                <title>Music Platform - Datos</title>
                <link rel="stylesheet" href="../css/style.css"/>
            </head>
            <body>
                <div class="dashboard-container">
                    <!-- Header -->
                    <div class="dashboard-header">
                        <div class="header-left">
                            <h1>MUSIC<span class="titulo-1">CORP</span></h1>
                            <p>Plataforma de Datos</p>
                        </div>
                    </div>

                    <!-- Navegacion -->
                    <div class="dashboard-nav">
                        <a href="../index.html" class="nav-link">LOGIN</a>
                        <a href="panelPrincipal.html" class="nav-link">INICIO</a>
                        <a href="artistas.html" class="nav-link">ARTISTAS</a>
                        <a href="albumes.html" class="nav-link">ALBUMES</a>
                        <a href="canciones.html" class="nav-link">CANCIONES</a>
                        <a href="podcasts.html" class="nav-link">PODCASTS</a>
                    </div>

                    <!-- Contenido -->
                    <div class="dashboard-main">
                        <div class="welcome-message">
                            <p>📊 <strong>Vista de Datos XML</strong> - Total de artistas: <xsl:value-of select="count(artistas/artista)"/> | Total podcasts: <xsl:value-of select="count(podcasters/podcaster/podcasts/podcast)"/></p>
                        </div>

                        <div class="grid">
                            <xsl:apply-templates select="artistas"/>
                            <xsl:apply-templates select="podcasters"/>
                        </div>
                    </div>

                    <!-- Footer -->
                    <div class="dashboard-footer">
                        <p>© 2024 Music Corp - Intranet Corporativa</p>
                    </div>
                </div>
            </body>
        </html>
    </xsl:template>

    <!-- Mostrar artistas -->
    <xsl:template match="artistas">
        <div class="tarjeta">
            <div class="placeholder-img">🎤</div>
            <h3>ARTISTAS</h3>
            <p>Total: <xsl:value-of select="count(artista)"/> artistas</p>
            <p>Géneros: Pop, Rock, Urbano, Trap, Electrónica</p>
        </div>
    </xsl:template>

    <!-- Mostrar podcasters -->
    <xsl:template match="podcasters">
        <div class="tarjeta">
            <div class="placeholder-img">🎙️</div>
            <h3>📻 PODCASTERS</h3>
            <p>Total: <xsl:value-of select="count(podcaster)"/> podcasters</p>
            <p>Categorías: Tecnología, Comedia, Historia, Cine, Deportes</p>
        </div>
    </xsl:template>

    <!-- Lista artistas detallada -->
    <xsl:template match="artista" name="artista-detalle">
        <div class="tarjeta">
            <div class="placeholder-img"></div>
            <h3><xsl:value-of select="nombre"/></h3>
            <p>Género: <xsl:value-of select="genero"/></p>
            <p><xsl:value-of select="descripcion"/></p>
            <p>Álbumes: <xsl:value-of select="count(albumes/album)"/></p>
            <p>Canciones: <xsl:value-of select="count(albumes/album/canciones/cancion)"/></p>
        </div>
    </xsl:template>

    <!-- Lista podcasts detallada -->
    <xsl:template match="podcaster">
        <div class="tarjeta">
            <div class="placeholder-img">🎙️</div>
            <h3><xsl:value-of select="nombre"/></h3>
            <p> Género: <xsl:value-of select="genero"/></p>
            <p><xsl:value-of select="descripcion"/></p>
            <p>Episodios: <xsl:value-of select="count(podcasts/podcast)"/></p>
        </div>
    </xsl:template>

</xsl:stylesheet>
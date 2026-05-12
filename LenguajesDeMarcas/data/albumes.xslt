<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/">
        <html>
            <head>
                <meta charset="UTF-8"/>
                <title>Lista de Álbumes</title>
                <link rel="stylesheet" href="estiloAlbumes.css"/>
            </head>

            <body>
                <h1>Lista de Álbumes</h1>

                <div class="grid">
                    <xsl:for-each select="albumes/album">
                        <xsl:sort select="titulo" order="ascending"/>

                        <div class="tarjeta">
                            <img src="{imagen}" class="foto"/>

                            <h3><xsl:value-of select="titulo"/></h3>

                            <p><b>Artista:</b> <xsl:value-of select="artista"/></p>
                            <p><b>Año:</b> <xsl:value-of select="anio"/></p>
                            <p><b>Género:</b> <xsl:value-of select="genero"/></p>
                        </div>

                    </xsl:for-each>
                </div>

            </body>
        </html>
    </xsl:template>

</xsl:stylesheet>

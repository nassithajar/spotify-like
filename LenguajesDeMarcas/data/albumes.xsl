<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    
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
                        <div class="tarjeta">
                            <h3><xsl:value-of select="titulo"/></h3>
                            <p><strong>Artista:</strong> <xsl:value-of select="artista"/></p>
                            <p><strong>Año:</strong> <xsl:value-of select="anio"/></p>
                            <p><strong>Género:</strong> <xsl:value-of select="genero"/></p>
                            <p><strong>Nº Canciones:</strong> <xsl:value-of select="numCanciones"/></p>
                        </div>
                    </xsl:for-each>
                </div>
            </body>
        </html>
    </xsl:template>
    
</xsl:stylesheet>
<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8" omit-xml-declaration="no" indent="yes" />

    <xsl:template match="/">
        <html>
            <head>
                <meta charset="UTF-8" />
                <title>Lista de Artistas</title>
                <link rel="stylesheet" href="estiloArtistas.css" />
            </head>
            <body>
                <h1>Lista de Artistas</h1>
                <div class="grid">
                    <xsl:for-each select="artistas/artista">
                        <xsl:sort select="nombre" order="ascending" />
                        <div class="tarjeta">
                            <h3>
                                <xsl:value-of select="nombre" />
                            </h3>
                            <p>Género: 
                                <xsl:value-of select="genero" /></p>
                            <p>País: 
                                <xsl:value-of select="pais" /></p>
                            <p>Descripción: 
                                <xsl:value-of select="descripcion" /></p>
                            <p> Estado: 
                                <xsl:choose>
                                    <xsl:when test="activo = true()">Activo</xsl:when>
                                    <xsl:otherwise>Inactivo</xsl:otherwise>
                                </xsl:choose>
                            </p>
                        </div>
                    </xsl:for-each>
                </div>
            </body>
        </html>
    </xsl:template>

</xsl:stylesheet>
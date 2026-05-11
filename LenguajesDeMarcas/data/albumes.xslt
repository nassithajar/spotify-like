<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    
    <xsl:template match="/">
        <html>
            <head>
                <meta charset="UTF-8"/>
                <title>Lista de Álbumes</title>
                <style>
                    * {
                        margin: 0;
                        padding: 0;
                        box-sizing: border-box;
                    }
                    body {
                        font-family: Arial, sans-serif;
                        background: #1a1a1a;
                        color: white;
                        padding: 20px;
                    }
                    h1 {
                        color: #e63946;
                        margin-bottom: 20px;
                    }
                    .grid {
                        display: flex;
                        flex-wrap: wrap;
                        gap: 20px;
                    }
                    .tarjeta {
                        background: #222;
                        border-radius: 8px;
                        padding: 15px;
                        width: 250px;
                        border: 1px solid #333;
                    }
                    .tarjeta h3 {
                        color: #e63946;
                        margin-bottom: 10px;
                    }
                    .tarjeta p {
                        color: #ccc;
                        margin: 5px 0;
                    }
                </style>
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
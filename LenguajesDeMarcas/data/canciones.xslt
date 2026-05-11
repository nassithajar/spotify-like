<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    
    <xsl:template match="/">
        <html>
            <head>
                <meta charset="UTF-8"/>
                <title>Lista de Canciones</title>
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
                    table {
                        width: 100%;
                        border-collapse: collapse;
                        background: #222;
                    }
                    th {
                        background: #e63946;
                        color: white;
                        padding: 10px;
                        text-align: left;
                    }
                    td {
                        padding: 10px;
                        border-bottom: 1px solid #333;
                        color: #ccc;
                    }
                    tr:hover td {
                        background: #333;
                    }
                </style>
            </head>
            <body>
                <h1>Lista de Canciones</h1>
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Título</th>
                            <th>Artista</th>
                            <th>Álbum</th>
                            <th>Género</th>
                            <th>Duración</th>
                        </tr>
                    </thead>
                    <tbody>
                        <xsl:for-each select="canciones/cancion">
                            <tr>
                                <td><xsl:value-of select="numero"/></td>
                                <td><xsl:value-of select="titulo"/></td>
                                <td><xsl:value-of select="artista"/></td>
                                <td><xsl:value-of select="album"/></td>
                                <td><xsl:value-of select="genero"/></td>
                                <td><xsl:value-of select="duracion"/></td>
                            </tr>
                        </xsl:for-each>
                    </tbody>
                </table>
            </body>
        </html>
    </xsl:template>
    
</xsl:stylesheet>
let datosXML = null;

function cargarXML(funcionCallback) {
    let xhttp = new XMLHttpRequest();
    
    xhttp.onreadystatechange = function() {
        if (xhttp.readyState === 4 && xhttp.status === 200) {
            let procesador = new DOMParser();
            datosXML = procesador.parseFromString(xhttp .responseText, "text/xml");
            
            if (funcionCallback) {
                funcionCallback(datosXML);
            }
        }
    };
    
    xhttp.open("GET", "../data/datos.xml", true);
    xhttp.send();
}

function obtenerTodosArtistas() {
    let lista = [];
    
    if (datosXML) {
        let elementos = datosXML.querySelectorAll("artistas artista");
        
        for (let i = 0; i < elementos.length; i++) {
            let artista = elementos[i];
            lista.push({
                id: artista.getAttribute("id"),
                nombre: getTexto(artista, "nombre"),
                imagen: getTexto(artista, "imagen"),
                genero: getTexto(artista, "genero"),
                descripcion: getTexto(artista, "descripcion"),
                tipoMusico: getTexto(artista, "tipo_musico")
            });
        }
    }
    
    return lista;
}

function obtenerTodosAlbumes() {
    let lista = [];
    
    if (datosXML) {
        let elementos = datosXML.querySelectorAll("album");
        
        for (let i = 0; i < elementos.length; i++) {
            let album = elementos[i];
            lista.push({
                id: album.getAttribute("id"),
                titulo: getTexto(album, "titulo"),
                genero: getTexto(album, "genero"),
                descripcion: getTexto(album, "descripcion"),
                anio: getTexto(album, "anio_publicacion"),
                imagen: getTexto(album, "imagen_portada")
            });
        }
    }
    
    return lista;
}

function obtenerTodasCanciones() {
    let lista = [];
    
    if (datosXML) {
        let elementos = datosXML.querySelectorAll("cancion");
        
        for (let i = 0; i < elementos.length; i++) {
            let cancion = elementos[i];
            lista.push({
                id: cancion.getAttribute("id"),
                titulo: getTexto(cancion, "titulo"),
                duracion: getTexto(cancion, "duracion"),
                imagen: getTexto(cancion, "imagen")
            });
        }
    }
    
    return lista;
}

function obtenerTodosPodcasters() {
    let lista = [];
    
    if (datosXML) {
        let elementos = datosXML.querySelectorAll("podcaster");
        
        for (let i = 0; i < elementos.length; i++) {
            let podcaster = elementos[i];
            lista.push({
                id: podcaster.getAttribute("id"),
                nombre: getTexto(podcaster, "nombre"),
                imagen: getTexto(podcaster, "imagen"),
                genero: getTexto(podcaster, "genero"),
                descripcion: getTexto(podcaster, "descripcion")
            });
        }
    }
    
    return lista;
}

function obtenerTodosPodcasts() {
    let lista = [];
    
    if (datosXML) {
        let elementos = datosXML.querySelectorAll("podcast");
        
        for (let i = 0; i < elementos.length; i++) {
            let podcast = elementos[i];
            lista.push({
                id: podcast.getAttribute("id"),
                titulo: getTexto(podcast, "titulo"),
                duracion: getTexto(podcast, "duracion"),
                imagen: getTexto(podcast, "imagen"),
                colaboradores: getTexto(podcast, "colaboradores")
            });
        }
    }
    
    return lista;
}

function getTexto(elemento, etiqueta) {
    let encontrado = elemento.getElementsByTagName(etiqueta);
    let resultado = "";
    
    if (encontrado.length > 0) {
        resultado = encontrado[0].textContent;
    }
    
    return resultado;
}

function formatearDuracion(segundos) {
    let resultado = "0:00";
    
    if (segundos) {
        let minutos = Math.floor(segundos / 60);
        let restoSegundos = segundos % 60;
        let segundosFormateados = restoSegundos;
        
        if (restoSegundos < 10) {
            segundosFormateados = "0" + restoSegundos;
        }
        
        resultado = minutos + ":" + segundosFormateados;
    }
    
    return resultado;
}
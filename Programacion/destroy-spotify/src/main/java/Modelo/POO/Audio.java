package Modelo.POO;

import Modelo.POO.enums.TipoAudio;
import Modelo.POO.interfaces.Reproducible;

public abstract class Audio implements Reproducible {
    protected int idAudio;
    protected String titulo;
    protected int duracion; // duración en segundos
    protected String imagen;
    protected String archivoAudio; 
    protected TipoAudio tipo;
    
    // Campos de estado (no se guardan en BD)
    protected boolean reproduciendo;
    protected int segundoActual;

    public Audio() {
        super();
        this.reproduciendo = false;
        this.segundoActual = 0;
    }

    public Audio(int idAudio, String titulo, int duracion, String imagen, String archivoAudio, TipoAudio tipo) {
        this.idAudio = idAudio;
        this.titulo = titulo;
        this.duracion = duracion;
        this.imagen = imagen;
        this.archivoAudio = archivoAudio;
        this.tipo = tipo;
        this.reproduciendo = false;
        this.segundoActual = 0;
    }

    // Getters y Setters
    public int getIdAudio() {
        return idAudio;
    }

    public void setIdAudio(int idAudio) {
        this.idAudio = idAudio;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
    
    public String getArchivoAudio() {
        return archivoAudio;
    }
    
    public void setArchivoAudio(String archivoAudio) {
        this.archivoAudio = archivoAudio;
    }

    public TipoAudio getTipo() {
        return tipo;
    }

    protected void setTipo(TipoAudio tipo) {
        this.tipo = tipo;
    }

    public boolean isReproduciendo() {
        return reproduciendo;
    }

    public int getSegundoActual() {
        return segundoActual;
    }

    public void setSegundoActual(int segundoActual) {
        this.segundoActual = segundoActual;
    }

    // Métodos de la interfaz Reproducible
    @Override
    public void reproducir() {
        if (this.duracion > 0 && this.segundoActual < this.duracion) {
            this.reproduciendo = true;
            System.out.println("Reproduciendo: " + this.titulo);
        } else if (this.segundoActual >= this.duracion) {
            System.out.println("El audio ya ha terminado. Usa detener() y luego reproducir() para reiniciar.");
        }
    }

    @Override
    public void pausar() {
        if (this.reproduciendo) {
            this.reproduciendo = false;
            System.out.println("Pausado en segundo " + this.segundoActual + ": " + this.titulo);
        }
    }

    @Override
    public void detener() {
        this.reproduciendo = false;
        this.segundoActual = 0;
        System.out.println("Detenido: " + this.titulo);
    }
    
    // Método para avanzar en la reproducción
    public void avanzar(int segundos) {
        if (reproduciendo) {
            int nuevoSegundo = this.segundoActual + segundos;
            if (nuevoSegundo <= this.duracion) {
                this.segundoActual = nuevoSegundo;
                System.out.println("Avanzando a segundo " + this.segundoActual);
            } else {
                this.segundoActual = this.duracion;
                System.out.println("Llegaste al final del audio");
                detener();
            }
        } else {
            System.out.println("El audio no está reproduciéndose. Usa reproducir() primero.");
        }
    }
    
    // Método para retroceder en la reproducción
    public void retroceder(int segundos) {
        if (reproduciendo) {
            this.segundoActual = Math.max(0, this.segundoActual - segundos);
            System.out.println("Retrocediendo a segundo " + this.segundoActual);
        } else {
            System.out.println("El audio no está reproduciéndose. Usa reproducir() primero.");
        }
    }

    // Método para mostrar el tiempo actual
    public String mostrarTiempoActual() {
        int minutos = segundoActual / 60;
        int segundos = segundoActual % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }
    
    // Método para mostrar la duración total
    public String mostrarDuracionTotal() {
        int minutos = duracion / 60;
        int segundos = duracion % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }

    @Override
    public String toString() {
        return String.format("Audio [id=%d, titulo='%s', duracion=%d, tipo=%s, archivo='%s']", 
                            idAudio, titulo, duracion, tipo, archivoAudio);
    }
    
    // Método para obtener información resumida (útil para mostrar en UI)
    public String getInfoResumida() {
        return String.format("%s - %s (%s)", titulo, tipo, mostrarDuracionTotal());
    }
}
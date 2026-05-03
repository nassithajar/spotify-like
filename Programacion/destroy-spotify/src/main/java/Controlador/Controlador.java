package Controlador;

import java.time.LocalDate;

import Modelo.DAO.UsuarioDAO;
import Modelo.POO.Cliente;
import Modelo.POO.ClienteFree;
import Modelo.POO.ClientePremium;
import Modelo.POO.Usuario;
import Modelo.POO.enums.TipoUsuario;
import Modelo.POO.excepciones.LoginIncorrectoException;
import Modelo.POO.excepciones.RegistroInvalidoException;

/**
 * Controlador - Se encarga de la lógica entre la Vista y el Modelo (DAO)
 * Sigue el patrón MVC (Modelo-Vista-Controlador)
 */
public class Controlador {

// ==================== DAOs ====================
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    // Usuario que ha iniciado sesión
    private Usuario usuarioActivo;

// ==================== LOGIN ====================
    
    /**
     * Verifica usuario y contraseña
     * @throws LoginIncorrectoException si los datos son incorrectos
     */
    public Usuario login(String username, String password) throws LoginIncorrectoException {
        Usuario u = usuarioDAO.login(username, password);
        this.usuarioActivo = u;
        return u;
    }

    /**
     * Cierra la sesión actual
     */
    public void cerrarSesion() {
        this.usuarioActivo = null;
    }

// ==================== REGISTRO ====================
    
    /**
     * Registra un cliente FREE
     * @throws RegistroInvalidoException si hay errores en los datos
     */
    public void registrarFree(String nombre, String apellido, String idioma,
            String username, String password, LocalDate fechaNacimiento) 
            throws RegistroInvalidoException {

        // Crear el cliente FREE
        ClienteFree cliente = new ClienteFree();
        cliente.setNombre(nombre);
        cliente.setApellido(apellido);
        cliente.setIdioma(idioma);
        cliente.setUsername(username);
        cliente.setFechaNacimiento(fechaNacimiento);
        cliente.setFechaRegistro(LocalDate.now());
        cliente.setTipo(TipoUsuario.FREE);

        // Guardar en la base de datos
        usuarioDAO.registrarCliente(cliente, password);
    }

    /**
     * Registra un cliente PREMIUM
     * @throws RegistroInvalidoException si hay errores en los datos
     */
    public void registrarPremium(String nombre, String apellido, String idioma,
            String username, String password, LocalDate fechaNacimiento,
            LocalDate fechaRenovacion) throws RegistroInvalidoException {

        // Crear el cliente PREMIUM
        ClientePremium cliente = new ClientePremium();
        cliente.setNombre(nombre);
        cliente.setApellido(apellido);
        cliente.setIdioma(idioma);
        cliente.setUsername(username);
        cliente.setFechaNacimiento(fechaNacimiento);
        cliente.setFechaRegistro(LocalDate.now());
        cliente.setTipo(TipoUsuario.PREMIUM);
        cliente.setFechaRenovacionPremium(fechaRenovacion);

        // Guardar en la base de datos
        usuarioDAO.registrarCliente(cliente, password);
    }

// ==================== GETTERS para las Vistas ====================
    
    /**
     * Devuelve el usuario que tiene la sesión activa
     */
    public Usuario getUsuarioActivo() {
        return usuarioActivo;
    }

    /**
     * Devuelve el cliente activo (si es un cliente, no admin)
     */
    public Cliente getClienteActivo() {
        if (usuarioActivo instanceof Cliente) {
            return (Cliente) usuarioActivo;
        }
        return null;
    }

    /**
     * Comprueba si el usuario activo es administrador
     */
    public boolean esAdmin() {
        return usuarioActivo != null && usuarioActivo.getTipo() == TipoUsuario.ADMIN;
    }

    // ==================== GETTER de DAO (para otras consultas si se necesitan) ====================
    
    public UsuarioDAO getUsuarioDAO() {
        return usuarioDAO;
    }
}
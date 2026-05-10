package Vista.ClienteVentanas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import Controlador.Controlador;
import Modelo.POO.Cancion;
import Modelo.POO.Cliente;
import Modelo.POO.Playlist;
import Modelo.POO.enums.TipoUsuario;
import Modelo.POO.excepciones.LimiteFreeException;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class VentanaGestionPlaylist extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JList<String> listPlaylists;
    private DefaultListModel<String> modeloPlaylists;
    private JButton btnNueva;
    private JButton btnBorrar;
    private JButton btnImportar;
    private JButton btnExportar;

    private Controlador controlador;
    private List<Playlist> playlists;
    

    public VentanaGestionPlaylist(Controlador controlador) {
        this.controlador = controlador;

        setFont(new Font("Dialog", Font.BOLD, 14));
        setForeground(new Color(0, 102, 0));
        setIconImage(Toolkit.getDefaultToolkit().getImage(
                VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
        setTitle("Mis Playlists");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 612, 505);
        
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

        // HEADER
        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(new Color(46, 139, 87));
        panelHeader.setPreferredSize(new Dimension(0, 70));
        contentPane.add(panelHeader, BorderLayout.NORTH);
        panelHeader.setLayout(new BorderLayout(0, 0));

        JLabel LabelTitulo = new JLabel("MIS PLAYLISTS");
        LabelTitulo.setForeground(new Color(240, 248, 255));
        LabelTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
        LabelTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        LabelTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelHeader.add(LabelTitulo);

        JLabel LabeliconMusic = new JLabel("");
        try {
            LabeliconMusic.setIcon(new ImageIcon(
                VentanaMenu.class.getResource("/images/icones/music.png")));
        } catch (Exception e) {}
        LabeliconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelHeader.add(LabeliconMusic, BorderLayout.WEST);

        String nombreUsuario = (controlador.getUsuarioActivo() != null)
                ? controlador.getUsuarioActivo().getNombre() : "Usuario";
        JLabel LabeliconUser = new JLabel(nombreUsuario);
        try {
            LabeliconUser.setIcon(new ImageIcon(
                VentanaMenu.class.getResource("/images/icones/profil.png")));
        } catch (Exception e) {}
        LabeliconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelHeader.add(LabeliconUser, BorderLayout.EAST);

        // FOOTER
        JPanel panelFooter = new JPanel();
        panelFooter.setBackground(new Color(153, 204, 153));
        panelFooter.setPreferredSize(new Dimension(0, 70));
        panelFooter.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
        panelFooter.setLayout(new BorderLayout(0, 0));
        contentPane.add(panelFooter, BorderLayout.SOUTH);

        JPanel panelLeft = new JPanel();
        panelLeft.setOpaque(false);
        panelLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panelFooter.add(panelLeft, BorderLayout.WEST);

        JButton btnAtras = new JButton("Atras");
        btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
        btnAtras.setForeground(new Color(51, 153, 0));
        try {
            btnAtras.setIcon(new ImageIcon(
                VentanaMenu.class.getResource("/images/icones/iconAtras (1).png")));
        } catch (Exception e) {}
        btnAtras.setPreferredSize(new Dimension(135, 35));
        btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
        panelLeft.add(btnAtras);

        JPanel panelRight = new JPanel();
        panelRight.setOpaque(false);
        panelFooter.add(panelRight, BorderLayout.EAST);
        panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));

        JButton btnPerfil = new JButton("Perfil");
        btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
        btnPerfil.setForeground(new Color(51, 153, 0));
        try {
            btnPerfil.setIcon(new ImageIcon(
                VentanaMenu.class.getResource("/images/icones/profil.png")));
        } catch (Exception e) {}
        btnPerfil.setPreferredSize(new Dimension(135, 35));
        panelRight.add(btnPerfil);

        // CENTRO
        JPanel panelCentro = new JPanel(new GridLayout(1, 2, 15, 0));
        panelCentro.setBackground(new Color(240, 240, 240));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        contentPane.add(panelCentro, BorderLayout.CENTER);

        // IZQUIERDA: lista
        JPanel panelIzq = new JPanel(new BorderLayout(0, 5));
        panelIzq.setOpaque(false);
        panelCentro.add(panelIzq);

        modeloPlaylists = new DefaultListModel<>();
        listPlaylists = new JList<>(modeloPlaylists);
        listPlaylists.setFont(new Font("Arial", Font.PLAIN, 13));
        listPlaylists.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scroll = new JScrollPane(listPlaylists);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
        panelIzq.add(scroll, BorderLayout.CENTER);

        // DERECHA: botones
        JPanel panelDer = new JPanel();
        panelDer.setOpaque(false);
        panelDer.setLayout(new GridLayout(5, 1, 0, 15));
        panelDer.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
        panelCentro.add(panelDer);

        Dimension dimBtn = new Dimension(160, 40);

        btnNueva = new JButton("Crear nueva");
        btnNueva.setFont(new Font("Arial", Font.BOLD, 14));
        btnNueva.setForeground(new Color(51, 153, 0));
        btnNueva.setPreferredSize(dimBtn);

        btnBorrar = new JButton("Borrar playlist");
        btnBorrar.setFont(new Font("Arial", Font.BOLD, 14));
        btnBorrar.setForeground(new Color(51, 153, 0));
        btnBorrar.setPreferredSize(dimBtn);

        btnImportar = new JButton("Importar");
        btnImportar.setFont(new Font("Arial", Font.BOLD, 14));
        btnImportar.setForeground(new Color(51, 153, 0));
        btnImportar.setPreferredSize(dimBtn);

        btnExportar = new JButton("Exportar");
        btnExportar.setFont(new Font("Arial", Font.BOLD, 14));
        btnExportar.setForeground(new Color(51, 153, 0));
        btnExportar.setPreferredSize(dimBtn);
        
        JButton btnFavoritos = new JButton("Favoritos");
        btnFavoritos.setFont(new Font("Arial", Font.BOLD, 14));
        btnFavoritos.setForeground(new Color(51, 153, 0));
        btnFavoritos.setPreferredSize(dimBtn);

        panelDer.add(btnNueva);
        panelDer.add(btnBorrar);
        panelDer.add(btnImportar);
        panelDer.add(btnExportar);
        panelDer.add(btnFavoritos);

        // Cargar playlists
        recargarPlaylists();

        // ==================== LISTENERS ====================
        btnAtras.addActionListener(e -> {
            new VentanaMenu(controlador).setVisible(true);
            dispose();
        });

        btnPerfil.addActionListener(e -> mostrarPerfil());
        btnNueva.addActionListener(e -> crearNueva());
        btnBorrar.addActionListener(e -> borrarSeleccionada());
        btnImportar.addActionListener(e -> importarDesdeFichero());
        btnExportar.addActionListener(e -> exportarAFichero());

        listPlaylists.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int idx = listPlaylists.getSelectedIndex();
                    if (idx >= 0 && idx < playlists.size()) {
                        new VentanaPlaylist(controlador, playlists.get(idx)).setVisible(true);
                        dispose();
                    }
                }
            }
        });
        
        btnFavoritos.addActionListener(e -> {
        	ArrayList<Cancion> favoritas = controlador.getCancionesFavoritas();

        	new VentanaPlaylist(controlador, favoritas).setVisible(true);

        	dispose();
        });
    }

    private void mostrarPerfil() {
        Cliente c = controlador.getClienteActivo();
        if (c == null) {
            JOptionPane.showMessageDialog(this, 
                "Perfil de Administrador\nUsuario: " + controlador.getUsuarioActivo().getUsername(),
                "Perfil", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String tipo = (c.getTipo() == TipoUsuario.PREMIUM) ? "PREMIUM" : "FREE";
        JOptionPane.showMessageDialog(this,
            "Nombre: " + c.getNombre() + " " + c.getApellido() + "\n"
            + "Usuario: " + c.getUsername() + "\n"
            + "Idioma: " + c.getIdioma() + "\n"
            + "Tipo: " + tipo,
            "Perfil", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Recarga la lista de playlists del usuario activo. */
    private void recargarPlaylists() {
        playlists = controlador.getPlaylistsUsuario();
        modeloPlaylists.clear();
        for (Playlist p : playlists) {
            int n = p.getCanciones() != null ? p.getCanciones().size() : 0;
            modeloPlaylists.addElement(p.getTitulo() + " (" + n + " canciones)");
        }
    }

    /** Crea una nueva playlist pidiendo el nombre. */
    private void crearNueva() {
        String titulo = JOptionPane.showInputDialog(this,
                "Nombre de la nueva playlist:", "Crear playlist",
                JOptionPane.PLAIN_MESSAGE);
        if (titulo == null || titulo.isBlank()) return;

        try {
            boolean ok = controlador.crearPlaylist(titulo.trim());
            if (ok) {
                JOptionPane.showMessageDialog(this, "Playlist creada");
                recargarPlaylists();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo crear la playlist",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (LimiteFreeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Limite FREE", JOptionPane.WARNING_MESSAGE);
        }
    }

    /** Borra la playlist seleccionada. */
    private void borrarSeleccionada() {
        int idx = listPlaylists.getSelectedIndex();
        if (idx < 0 || idx >= playlists.size()) {
            JOptionPane.showMessageDialog(this, "Selecciona una playlist");
            return;
        }
        Playlist p = playlists.get(idx);
        int res = JOptionPane.showConfirmDialog(this,
                "¿Seguro que quieres borrar la playlist \"" + p.getTitulo() + "\"?",
                "Confirmar borrado", JOptionPane.YES_NO_OPTION);
        if (res != JOptionPane.YES_OPTION) return;

        if (controlador.borrarPlaylist(p.getIdPlaylist())) {
            recargarPlaylists();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo borrar",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Importa todas las playlists desde un fichero. */
    private void importarDesdeFichero() {
        JFileChooser chooser = new JFileChooser();
        int res = chooser.showOpenDialog(this);
        if (res != JFileChooser.APPROVE_OPTION) return;

        File f = chooser.getSelectedFile();
        int conf = JOptionPane.showConfirmDialog(this,
                "Esto borrara todas tus playlists actuales. ¿Continuar?",
                "Confirmar importar", JOptionPane.YES_NO_OPTION);
        if (conf != JOptionPane.YES_OPTION) return;

        try {
            controlador.importarPlaylists(f.getAbsolutePath());
            JOptionPane.showMessageDialog(this, "Playlists importadas correctamente");
            recargarPlaylists();
        } catch (LimiteFreeException ex) {
            JOptionPane.showMessageDialog(this,
                    "Importado parcialmente: " + ex.getMessage(),
                    "Limite FREE", JOptionPane.WARNING_MESSAGE);
            recargarPlaylists();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al importar: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Exporta todas las playlists del usuario a un fichero. */
    private void exportarAFichero() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Guardar playlists");
        chooser.setSelectedFile(new File("mis_playlists_" + java.time.LocalDate.now() + ".txt"));
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos de texto (*.txt)", "txt"));
        
        int resultado = chooser.showSaveDialog(this);
        if (resultado != JFileChooser.APPROVE_OPTION) {
            return;
        }
        
        File fichero = chooser.getSelectedFile();
        String ruta = fichero.getAbsolutePath();
        if (!ruta.endsWith(".txt")) {
            ruta += ".txt";
        }
        
        try {
            controlador.exportarPlaylists(ruta);
            JOptionPane.showMessageDialog(this,
                "✓ Playlists exportadas correctamente a:\n" + ruta,
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                "✗ Error al exportar:\n" + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
}
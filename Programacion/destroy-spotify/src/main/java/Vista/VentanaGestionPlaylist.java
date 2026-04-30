package Vista;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.Toolkit;

/**
 * Ventana de Gestion de Playlists (Mis Playlists).
 * Izquierda: lista de playlists. Derecha: botones Crear nueva, Borrar playlist, Importar, Exportar.
 */
public class VentanaGestionPlaylist extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JList<String> listPlaylists;
    private DefaultListModel<String> modeloPlaylists;
    private JButton btnAtras;
    private JButton btnPerfil;
    private JButton btnNueva;
    private JButton btnBorrar;
    private JButton btnImportar;
    private JButton btnExportar;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                VentanaGestionPlaylist frame = new VentanaGestionPlaylist();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public VentanaGestionPlaylist() {
        setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaGestionPlaylist.class.getResource("/images/icones/iconoMusic.png")));
        setTitle("Mis Playlists");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 650, 500);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

        // HEADER
        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(new Color(46, 139, 87));
        panelHeader.setPreferredSize(new Dimension(0, 70));
        panelHeader.setLayout(new BorderLayout(0, 0));
        contentPane.add(panelHeader, BorderLayout.NORTH);

        btnAtras = new JButton("Atrás");
        btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
        btnAtras.setForeground(new Color(51, 153, 0));
        btnAtras.setIcon(new ImageIcon(VentanaGestionPlaylist.class.getResource("/images/icones/iconAtras (1).png")));
        btnAtras.setPreferredSize(new Dimension(135, 35));
        JPanel panelHeaderLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 17));
        panelHeaderLeft.setOpaque(false);
        panelHeaderLeft.add(btnAtras);
        panelHeader.add(panelHeaderLeft, BorderLayout.WEST);

        JLabel lblTitulo = new JLabel("Mis Playlists");
        lblTitulo.setForeground(new Color(240, 248, 255));
        lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelHeader.add(lblTitulo, BorderLayout.CENTER);

        btnPerfil = new JButton("Perfil");
        btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
        btnPerfil.setForeground(new Color(51, 153, 0));
        btnPerfil.setIcon(new ImageIcon(VentanaGestionPlaylist.class.getResource("/images/icones/profil.png")));
        btnPerfil.setPreferredSize(new Dimension(100, 35));
        JPanel panelHeaderRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 17));
        panelHeaderRight.setOpaque(false);
        panelHeaderRight.add(btnPerfil);
        panelHeader.add(panelHeaderRight, BorderLayout.EAST);

        // CENTRO - dividido: izquierda lista, derecha botones
        JPanel panelCentro = new JPanel(new GridLayout(1, 2, 15, 0));
        panelCentro.setBackground(new Color(169, 169, 169));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        contentPane.add(panelCentro, BorderLayout.CENTER);

        // Panel izquierdo - lista playlists
        JPanel panelIzq = new JPanel(new BorderLayout(0, 5));
        panelIzq.setOpaque(false);
        panelCentro.add(panelIzq);

        modeloPlaylists = new DefaultListModel<>();
        modeloPlaylists.addElement("Lista de favoritos");
        modeloPlaylists.addElement("Música en euskera");
        modeloPlaylists.addElement("Música clásica");
        modeloPlaylists.addElement("Rap");
        modeloPlaylists.addElement("Para hacer deporte");
        modeloPlaylists.addElement("Pop");

        listPlaylists = new JList<>(modeloPlaylists);
        listPlaylists.setFont(new Font("Arial", Font.PLAIN, 13));
        listPlaylists.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scroll = new JScrollPane(listPlaylists);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
        panelIzq.add(scroll, BorderLayout.CENTER);

        // Panel derecho - botones
        JPanel panelDer = new JPanel();
        panelDer.setOpaque(false);
        panelDer.setLayout(new GridLayout(4, 1, 0, 15));
        panelDer.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
        panelCentro.add(panelDer);

        Dimension dimBtn = new Dimension(160, 40);

        btnNueva = new JButton("Crear nueva");
        btnNueva.setFont(new Font("Arial", Font.BOLD, 12));
        btnNueva.setForeground(new Color(51, 153, 0));
        btnNueva.setPreferredSize(dimBtn);

        btnBorrar = new JButton("Borrar playlist");
        btnBorrar.setFont(new Font("Arial", Font.BOLD, 12));
        btnBorrar.setForeground(new Color(51, 153, 0));
        btnBorrar.setPreferredSize(dimBtn);

        btnImportar = new JButton("Importar");
        btnImportar.setFont(new Font("Arial", Font.BOLD, 12));
        btnImportar.setForeground(new Color(51, 153, 0));
        btnImportar.setPreferredSize(dimBtn);

        btnExportar = new JButton("Exportar");
        btnExportar.setFont(new Font("Arial", Font.BOLD, 12));
        btnExportar.setForeground(new Color(51, 153, 0));
        btnExportar.setPreferredSize(dimBtn);

        panelDer.add(btnNueva);
        panelDer.add(btnBorrar);
        panelDer.add(btnImportar);
        panelDer.add(btnExportar);

        // FOOTER
        JPanel panelFooter = new JPanel();
        panelFooter.setBackground(new Color(153, 204, 153));
        panelFooter.setPreferredSize(new Dimension(0, 50));
        panelFooter.setLayout(new FlowLayout(FlowLayout.CENTER));
        JLabel lblHint = new JLabel("Haz clic en una playlist para verla");
        lblHint.setFont(new Font("Arial", Font.ITALIC, 11));
        lblHint.setForeground(new Color(51, 102, 0));
        panelFooter.add(lblHint);
        contentPane.add(panelFooter, BorderLayout.SOUTH);
    }
}

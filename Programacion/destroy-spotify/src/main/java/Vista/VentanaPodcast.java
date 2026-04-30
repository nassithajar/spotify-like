package Vista;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.Toolkit;

/**
 * Ventana que muestra la lista de episodios de un Podcaster.
 * Al hacer clic en un episodio se abre VentanaReproduccionPodcast.
 * (Equivalente a VentanaAlbum pero para podcast, sin sección de álbum)
 */
public class VentanaPodcast extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JList<String> listEpisodios;
    private DefaultListModel<String> modeloEpisodios;
    private JTextArea txtInfoPodcaster;
    private JButton btnAtras;
    private JButton btnPerfil;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                VentanaPodcast frame = new VentanaPodcast();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public VentanaPodcast() {
        setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaPodcast.class.getResource("/images/icones/iconoMusic.png")));
        setTitle("Podcast");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 700, 550);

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
        btnAtras.setFont(new Font("Arial", Font.BOLD, 14));
        btnAtras.setForeground(new Color(51, 153, 0));
        btnAtras.setIcon(new ImageIcon(VentanaPodcast.class.getResource("/images/icones/iconAtras (1).png")));
        btnAtras.setPreferredSize(new Dimension(135, 35));
        JPanel panelHeaderLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 17));
        panelHeaderLeft.setOpaque(false);
        panelHeaderLeft.add(btnAtras);
        panelHeader.add(panelHeaderLeft, BorderLayout.WEST);

        JLabel lblTitulo = new JLabel("True Crime Spain");
        lblTitulo.setForeground(new Color(240, 248, 255));
        lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 24));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelHeader.add(lblTitulo, BorderLayout.CENTER);

        btnPerfil = new JButton("Perfil");
        btnPerfil.setFont(new Font("Arial", Font.BOLD, 14));
        btnPerfil.setForeground(new Color(51, 153, 0));
        btnPerfil.setIcon(new ImageIcon(VentanaPodcast.class.getResource("/images/icones/profil.png")));
        btnPerfil.setPreferredSize(new Dimension(135, 35));
        JPanel panelHeaderRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 17));
        panelHeaderRight.setOpaque(false);
        panelHeaderRight.add(btnPerfil);
        panelHeader.add(panelHeaderRight, BorderLayout.EAST);

        // CENTRO - dividido en izquierda (episodios) y derecha (info podcaster)
        JPanel panelCentro = new JPanel(new GridLayout(1, 2, 10, 0));
        panelCentro.setBackground(new Color(169, 169, 169));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        contentPane.add(panelCentro, BorderLayout.CENTER);

        // Panel izquierdo - lista de episodios
        JPanel panelIzq = new JPanel(new BorderLayout(0, 5));
        panelIzq.setOpaque(false);
        panelCentro.add(panelIzq);

        JLabel lblEpisodios = new JLabel("Lista de episodios");
        lblEpisodios.setFont(new Font("Arial", Font.BOLD, 14));
        lblEpisodios.setForeground(new Color(51, 153, 102));
        lblEpisodios.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 0));
        panelIzq.add(lblEpisodios, BorderLayout.NORTH);

        modeloEpisodios = new DefaultListModel<>();
        modeloEpisodios.addElement("El Caso Urquijo - 35:22");
        modeloEpisodios.addElement("El Crimen de los Galindos - 42:10");
        modeloEpisodios.addElement("El Asesino del Naipe - 28:45");
        modeloEpisodios.addElement("La Vampira de Barcelona - 51:03");
        modeloEpisodios.addElement("El Crim del Carrer Ponent - 38:17");
        modeloEpisodios.addElement("Los Crímenes de Huelva - 44:30");

        listEpisodios = new JList<>(modeloEpisodios);
        listEpisodios.setFont(new Font("Arial", Font.PLAIN, 12));
        listEpisodios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollEpisodios = new JScrollPane(listEpisodios);
        scrollEpisodios.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
        panelIzq.add(scrollEpisodios, BorderLayout.CENTER);

        // Panel derecho - información del podcaster
        JPanel panelDer = new JPanel(new BorderLayout(0, 5));
        panelDer.setOpaque(false);
        panelCentro.add(panelDer);

        JLabel lblInfo = new JLabel("Información");
        lblInfo.setFont(new Font("Arial", Font.BOLD, 14));
        lblInfo.setForeground(new Color(51, 153, 102));
        lblInfo.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 0));
        panelDer.add(lblInfo, BorderLayout.NORTH);

        txtInfoPodcaster = new JTextArea();
        txtInfoPodcaster.setFont(new Font("Arial", Font.PLAIN, 13));
        txtInfoPodcaster.setEditable(false);
        txtInfoPodcaster.setLineWrap(true);
        txtInfoPodcaster.setWrapStyleWord(true);
        txtInfoPodcaster.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        txtInfoPodcaster.setText("Género: True Crime\nAño de inicio: 2018\n\nDescripción:\nTrue Crime Spain es un podcast dedicado a los crímenes más impactantes de la historia de España. Cada episodio narra en detalle un caso real con rigor periodístico y narrativa envolvente.");

        JScrollPane scrollInfo = new JScrollPane(txtInfoPodcaster);
        scrollInfo.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
        panelDer.add(scrollInfo, BorderLayout.CENTER);

        // FOOTER
        JPanel panelFooter = new JPanel();
        panelFooter.setBackground(new Color(153, 204, 153));
        panelFooter.setPreferredSize(new Dimension(0, 50));
        panelFooter.setLayout(new FlowLayout(FlowLayout.CENTER));
        JLabel lblHint = new JLabel("Haz clic en un episodio para reproducirlo");
        lblHint.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 14));
        lblHint.setForeground(new Color(255, 0, 0));
        panelFooter.add(lblHint);
        contentPane.add(panelFooter, BorderLayout.SOUTH);
    }
}

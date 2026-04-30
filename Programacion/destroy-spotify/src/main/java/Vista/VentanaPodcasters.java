package Vista;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.Toolkit;

/**
 * Ventana que muestra la lista de Podcasters disponibles.
 * Al hacer clic en un podcaster se abre VentanaPodcast.
 */
public class VentanaPodcasters extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JList<String> listPodcasters;
    private DefaultListModel<String> modeloPodcasters;
    private JButton btnAtras;
    private JButton btnPerfil;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                VentanaPodcasters frame = new VentanaPodcasters();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public VentanaPodcasters() {
        setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaPodcasters.class.getResource("/images/icones/iconoMusic.png")));
        setTitle("Descubrir Podcast");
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
        btnAtras.setFont(new Font("Arial", Font.BOLD, 14));
        btnAtras.setForeground(new Color(51, 153, 0));
        btnAtras.setIcon(new ImageIcon(VentanaPodcasters.class.getResource("/images/icones/iconAtras (1).png")));
        btnAtras.setPreferredSize(new Dimension(135, 35));
        JPanel panelHeaderLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 17));
        panelHeaderLeft.setOpaque(false);
        panelHeaderLeft.add(btnAtras);
        panelHeader.add(panelHeaderLeft, BorderLayout.WEST);

        JLabel lblTitulo = new JLabel("Lista de Podcasters");
        lblTitulo.setForeground(new Color(240, 248, 255));
        lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 24));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelHeader.add(lblTitulo, BorderLayout.CENTER);

        btnPerfil = new JButton("Perfil");
        btnPerfil.setFont(new Font("Arial", Font.BOLD, 14));
        btnPerfil.setForeground(new Color(51, 153, 0));
        btnPerfil.setIcon(new ImageIcon(VentanaPodcasters.class.getResource("/images/icones/profil.png")));
        btnPerfil.setPreferredSize(new Dimension(135, 35));
        JPanel panelHeaderRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 17));
        panelHeaderRight.setOpaque(false);
        panelHeaderRight.add(btnPerfil);
        panelHeader.add(panelHeaderRight, BorderLayout.EAST);

        // CENTRO - lista de podcasters
        JPanel panelCentro = new JPanel(new BorderLayout());
        panelCentro.setBackground(new Color(169, 169, 169));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));
        contentPane.add(panelCentro, BorderLayout.CENTER);

        JLabel lblColumna = new JLabel("Lista de Podcasters (Num. reproducciones)");
        lblColumna.setFont(new Font("Arial", Font.BOLD, 15));
        lblColumna.setForeground(new Color(51, 153, 102));
        lblColumna.setBorder(BorderFactory.createEmptyBorder(0, 5, 5, 0));
        panelCentro.add(lblColumna, BorderLayout.NORTH);

        modeloPodcasters = new DefaultListModel<>();
        modeloPodcasters.addElement("True Crime Spain (234.457 reproducciones)");
        modeloPodcasters.addElement("Kaizen Podcast (184.652 reproducciones)");
        modeloPodcasters.addElement("Wild Project (145.804 reproducciones)");
        modeloPodcasters.addElement("No Lo Sabía (78.912 reproducciones)");
        modeloPodcasters.addElement("Gabinete de Crisis (23.456 reproducciones)");

        listPodcasters = new JList<>(modeloPodcasters);
        listPodcasters.setFont(new Font("Arial", Font.PLAIN, 13));
        listPodcasters.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listPodcasters.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));

        JScrollPane scroll = new JScrollPane(listPodcasters);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
        panelCentro.add(scroll, BorderLayout.CENTER);

        // FOOTER
        JPanel panelFooter = new JPanel();
        panelFooter.setBackground(new Color(153, 204, 153));
        panelFooter.setPreferredSize(new Dimension(0, 50));
        panelFooter.setLayout(new FlowLayout(FlowLayout.CENTER));
        JLabel lblInfo = new JLabel("Haz clic en un podcaster para verlo");
        lblInfo.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 14));
        lblInfo.setForeground(new Color(255, 0, 0));
        panelFooter.add(lblInfo);
        contentPane.add(panelFooter, BorderLayout.SOUTH);
    }
}

package Vista.ClienteVentanas;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.Toolkit;

/**
 * Ventana de reproduccion de un episodio de Podcast.
 */
public class VentanaReproduccionPodcast extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JButton btnAtras;
    private JButton btnPerfil;
    private JButton btnMenu;
    private JButton btnAnterior;
    private JButton btnPlay;
    private JButton btnSiguiente;
    private JButton btnFavorito;
    private JLabel lblImagen;
    private JLabel lblTitulo;
    private JLabel lblInfo;
    private JLabel lblTiempo;
    private JComboBox<String> cmbVelocidad;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                VentanaReproduccionPodcast frame = new VentanaReproduccionPodcast();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public VentanaReproduccionPodcast() {
        setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaReproduccionPodcast.class.getResource("/images/icones/iconoMusic.png")));
        setTitle("Reproducción de Podcast");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 650, 580);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

        // CABECERA -------------------------------------------------------------------
        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(new Color(46, 139, 87));
        panelHeader.setPreferredSize(new Dimension(0, 70));
        panelHeader.setLayout(new BorderLayout(0, 0));
        contentPane.add(panelHeader, BorderLayout.NORTH);

        btnAtras = new JButton("Atrás");
        btnAtras.setFont(new Font("Arial", Font.BOLD, 14));
        btnAtras.setForeground(new Color(51, 153, 0));
        btnAtras.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/iconAtras (1).png")));
        btnAtras.setPreferredSize(new Dimension(135, 35));
        JPanel panelHeaderLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 17));
        panelHeaderLeft.setOpaque(false);
        panelHeaderLeft.add(btnAtras);
        panelHeader.add(panelHeaderLeft, BorderLayout.WEST);

        JLabel lblTituloHeader = new JLabel("Reproducción de Podcast");
        lblTituloHeader.setForeground(new Color(240, 248, 255));
        lblTituloHeader.setFont(new Font("Times New Roman", Font.BOLD, 24));
        lblTituloHeader.setHorizontalAlignment(SwingConstants.CENTER);
        panelHeader.add(lblTituloHeader, BorderLayout.CENTER);

        btnPerfil = new JButton("Perfil");
        btnPerfil.setFont(new Font("Arial", Font.BOLD, 14));
        btnPerfil.setForeground(new Color(51, 153, 0));
        btnPerfil.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/profil.png")));
        btnPerfil.setPreferredSize(new Dimension(135, 35));
        JPanel panelHeaderRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 17));
        panelHeaderRight.setOpaque(false);
        panelHeaderRight.add(btnPerfil);
        panelHeader.add(panelHeaderRight, BorderLayout.EAST);

        // CENTRO  ------------------------------------------------------------------------------
        JPanel panelCentro = new JPanel(new BorderLayout(0, 10));
        panelCentro.setBackground(new Color(240, 255, 240));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(15, 30, 10, 30));
        contentPane.add(panelCentro, BorderLayout.CENTER);

        // Imagen del podcast (zona superior)
        lblImagen = new JLabel();
        lblImagen.setPreferredSize(new Dimension(200, 200));
        lblImagen.setHorizontalAlignment(SwingConstants.CENTER);
        lblImagen.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102), 2));
        lblImagen.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/profil.png")));
        JPanel panelImagen = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelImagen.setOpaque(false);
        panelImagen.add(lblImagen);
        panelCentro.add(panelImagen, BorderLayout.CENTER);

        // Info del episodio (zona inferior del centro)
        JPanel panelInfo = new JPanel(new GridLayout(4, 1, 0, 2));
        panelInfo.setOpaque(false);
        panelInfo.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));

        lblTitulo = new JLabel("Información");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 13));
        lblTitulo.setForeground(new Color(51, 102, 0));

        JLabel lblEpisodio = new JLabel("Podcast: El Caso Urquijo");
        lblEpisodio.setFont(new Font("Arial", Font.PLAIN, 13));

        JLabel lblPodcaster = new JLabel("Podcaster: True Crime Spain");
        lblPodcaster.setFont(new Font("Arial", Font.PLAIN, 13));

        lblTiempo = new JLabel("0:00 / 35:22");
        lblTiempo.setFont(new Font("Arial", Font.BOLD, 14));
        lblTiempo.setForeground(new Color(46, 139, 87));

        panelInfo.add(lblTitulo);
        panelInfo.add(lblEpisodio);
        panelInfo.add(lblPodcaster);
        panelInfo.add(lblTiempo);
        panelCentro.add(panelInfo, BorderLayout.SOUTH);

        // PIE --------------------------------------------------------------
        JPanel panelFooter = new JPanel();
        panelFooter.setBackground(new Color(153, 204, 153));
        panelFooter.setPreferredSize(new Dimension(0, 100));
        panelFooter.setLayout(new BorderLayout(0, 0));
        contentPane.add(panelFooter, BorderLayout.SOUTH);

        // Fila superior del PIE: botones de reproduccion
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        panelBotones.setOpaque(false);

        btnMenu = new JButton("Menú");
        btnMenu.setFont(new Font("Arial", Font.BOLD, 13));
        btnMenu.setForeground(new Color(51, 153, 0));
        btnMenu.setPreferredSize(new Dimension(90, 30));

        btnAnterior = new JButton("<");
        btnAnterior.setFont(new Font("Arial", Font.BOLD, 13));
        btnAnterior.setForeground(new Color(51, 153, 0));
        btnAnterior.setPreferredSize(new Dimension(50, 30));

        btnPlay = new JButton("Play");
        btnPlay.setFont(new Font("Arial", Font.BOLD, 13));
        btnPlay.setForeground(new Color(51, 153, 0));
        btnPlay.setPreferredSize(new Dimension(65, 30));

        btnSiguiente = new JButton(">");
        btnSiguiente.setFont(new Font("Arial", Font.BOLD, 13));
        btnSiguiente.setForeground(new Color(51, 153, 0));
        btnSiguiente.setPreferredSize(new Dimension(50, 30));

        btnFavorito = new JButton("Favorito");
        btnFavorito.setFont(new Font("Arial", Font.BOLD, 13));
        btnFavorito.setForeground(new Color(51, 153, 0));
        btnFavorito.setPreferredSize(new Dimension(100, 30));

        panelBotones.add(btnMenu);
        panelBotones.add(btnAnterior);
        panelBotones.add(btnPlay);
        panelBotones.add(btnSiguiente);
        panelBotones.add(btnFavorito);
        panelFooter.add(panelBotones, BorderLayout.CENTER);

        // Fila inferior del PIE
        JPanel panelVelocidad = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 2));
        panelVelocidad.setOpaque(false);

        JLabel lblVel = new JLabel("Velocidad:");
        lblVel.setFont(new Font("Arial", Font.BOLD, 13));
        lblVel.setForeground(new Color(51, 102, 0));

        cmbVelocidad = new JComboBox<>(new String[]{"0.5x", "1x", "1.5x"});
        cmbVelocidad.setSelectedItem("1x");
        cmbVelocidad.setFont(new Font("Arial", Font.PLAIN, 13));
        cmbVelocidad.setPreferredSize(new Dimension(70, 25));

        panelVelocidad.add(lblVel);
        panelVelocidad.add(cmbVelocidad);
        panelFooter.add(panelVelocidad, BorderLayout.SOUTH);
    }
}

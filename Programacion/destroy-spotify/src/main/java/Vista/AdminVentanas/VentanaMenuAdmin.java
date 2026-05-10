package Vista.AdminVentanas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import Controlador.Controlador;
import Modelo.POO.Usuario;
import Vista.ClienteVentanas.VentanaMenu;
import Vista.ClienteVentanas.VentanaLogin;

public class VentanaMenuAdmin extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private Controlador controlador;

    /**
     * Create the frame.
     */
    public VentanaMenuAdmin(Controlador controlador) {
        this.controlador = controlador;
        
        setFont(new Font("Dialog", Font.BOLD, 14));
        setForeground(new Color(0, 102, 0));
        setIconImage(Toolkit.getDefaultToolkit().getImage(
            VentanaMenuAdmin.class.getResource("/images/icones/iconoMusic.png")));
        setTitle("Menu Administrador");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 612, 505);
        
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

        // HEADER
        JPanel panelHeader = new JPanel();
        panelHeader.setBorder(new EmptyBorder(0, 0, 0, 0));
        panelHeader.setBackground(new Color(46, 139, 87));
        panelHeader.setPreferredSize(new Dimension(0, 70));
        contentPane.add(panelHeader, BorderLayout.NORTH);
        panelHeader.setLayout(new BorderLayout(0, 0));

        JLabel LabelTitulo = new JLabel("MENU ADMINISTRADOR");
        LabelTitulo.setForeground(new Color(240, 248, 255));
        LabelTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
        LabelTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        LabelTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelHeader.add(LabelTitulo);

        JLabel LabeliconMusic = new JLabel("");
        LabeliconMusic.setIcon(new ImageIcon(VentanaMenuAdmin.class.getResource("/images/icones/music.png")));
        LabeliconMusic.setHorizontalAlignment(SwingConstants.CENTER);
        LabeliconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelHeader.add(LabeliconMusic, BorderLayout.WEST);

        String nombreAdmin = "Admin";
        if (controlador.getUsuarioActivo() != null) {
            nombreAdmin = controlador.getUsuarioActivo().getNombre();
        }
        JLabel LabeliconUser = new JLabel(nombreAdmin);
        LabeliconUser.setIcon(new ImageIcon(VentanaMenuAdmin.class.getResource("/images/icones/profil.png")));
        LabeliconUser.setHorizontalAlignment(SwingConstants.CENTER);
        LabeliconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelHeader.add(LabeliconUser, BorderLayout.EAST);

        // FOOTER
        JPanel panelFooter = new JPanel();
        panelFooter.setBackground(new Color(153, 204, 153));
        panelFooter.setPreferredSize(new Dimension(0, 70));
        panelFooter.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
        panelFooter.setLayout(new BorderLayout(0, 0));
        contentPane.add(panelFooter, BorderLayout.SOUTH);

        // LEFT PANEL
        JPanel panelLeft = new JPanel();
        panelLeft.setBorder(new EmptyBorder(0, 0, 0, 0));
        panelLeft.setOpaque(false);
        panelLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panelFooter.add(panelLeft, BorderLayout.WEST);

        JButton btnAtras = new JButton("Atras");
        btnAtras.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                controlador.cerrarSesion();
                new VentanaLogin(controlador).setVisible(true);
                dispose();
            }
        });
        btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
        btnAtras.setForeground(new Color(51, 153, 0));
        btnAtras.setIcon(new ImageIcon(VentanaMenuAdmin.class.getResource("/images/icones/iconAtras (1).png")));
        btnAtras.setPreferredSize(new Dimension(135, 35));
        btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
        panelLeft.add(btnAtras);

        // RIGHT PANEL
        JPanel panelRight = new JPanel();
        panelRight.setBorder(new EmptyBorder(0, 0, 0, 0));
        panelRight.setOpaque(false);
        panelFooter.add(panelRight, BorderLayout.EAST);
        panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));

        JButton btnPerfil = new JButton("Perfil");
        btnPerfil.addActionListener(e -> {
            mostrarPerfil();
        });
        btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
        btnPerfil.setForeground(new Color(51, 153, 0));
        btnPerfil.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
        btnPerfil.setPreferredSize(new Dimension(135, 35));
        panelRight.add(btnPerfil);

        // CENTRO
        JPanel panelCentro = new JPanel();
        panelCentro.setBorder(new EmptyBorder(0, 0, 0, 0));
        panelCentro.setBackground(new Color(240, 255, 240));
        contentPane.add(panelCentro, BorderLayout.CENTER);
        panelCentro.setLayout(new BorderLayout(0, 0));

        JPanel panelCards = new JPanel();
        panelCards.setBackground(new Color(240, 240, 240));
        panelCentro.add(panelCards, BorderLayout.CENTER);
        panelCards.setLayout(new GridLayout(3, 1, 20, 20));
        panelCards.setBorder(BorderFactory.createEmptyBorder(40, 120, 40, 120));

        // Music
        JPanel panelMusica = new JPanel();
        panelMusica.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new VentanaGestionMusica(controlador).setVisible(true);
                dispose();
            }
        });
        panelMusica.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panelMusica.setBackground(new Color(245, 255, 250));
        panelCards.add(panelMusica);
        panelMusica.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        panelMusica.setLayout(new BorderLayout(0, 0));

        JLabel lbliconMusic = new JLabel("");
        lbliconMusic.setIcon(new ImageIcon(VentanaMenuAdmin.class.getResource("/images/icones/iconoMusic.png")));
        panelMusica.add(lbliconMusic, BorderLayout.WEST);

        JLabel lblTextMusic = new JLabel("Gestionar musica");
        lblTextMusic.setBackground(new Color(240, 255, 240));
        lblTextMusic.setForeground(new Color(51, 153, 102));
        lblTextMusic.setFont(new Font("Arial", Font.BOLD, 16));
        lblTextMusic.setHorizontalAlignment(SwingConstants.CENTER);
        panelMusica.add(lblTextMusic, BorderLayout.CENTER);

        JLabel lblarrow1 = new JLabel(">");
        lblarrow1.setForeground(new Color(51, 153, 51));
        lblarrow1.setFont(new Font("Arial", Font.BOLD, 18));
        panelMusica.add(lblarrow1, BorderLayout.EAST);

        // Podcast
        JPanel panelPodcast = new JPanel();
        panelPodcast.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new VentanaGestionPodcast(controlador).setVisible(true);
                dispose();
            }
        });
        panelPodcast.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panelPodcast.setBackground(new Color(245, 255, 250));
        panelPodcast.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        panelCards.add(panelPodcast);
        panelPodcast.setLayout(new BorderLayout(0, 0));

        JLabel lblIconPodcast = new JLabel("");
        lblIconPodcast.setIcon(new ImageIcon(VentanaMenuAdmin.class.getResource("/images/icones/iconoPodcast.png")));
        panelPodcast.add(lblIconPodcast, BorderLayout.WEST);

        JLabel lblTextPoscast = new JLabel("Gestionar podcast");
        lblTextPoscast.setForeground(new Color(51, 153, 102));
        lblTextPoscast.setFont(new Font("Arial", Font.BOLD, 16));
        lblTextPoscast.setHorizontalAlignment(SwingConstants.CENTER);
        panelPodcast.add(lblTextPoscast, BorderLayout.CENTER);

        JLabel lblarrow2 = new JLabel(">");
        lblarrow2.setForeground(new Color(51, 153, 51));
        lblarrow2.setFont(new Font("Arial", Font.BOLD, 18));
        panelPodcast.add(lblarrow2, BorderLayout.EAST);

        // Estadisticas
        JPanel panelEstadisticas = new JPanel();
        panelEstadisticas.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new VentanaMenuEstadisticas().setVisible(true);
                dispose();
            }
        });
        panelEstadisticas.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panelEstadisticas.setBackground(new Color(245, 255, 250));
        panelEstadisticas.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        panelCards.add(panelEstadisticas);
        panelEstadisticas.setLayout(new BorderLayout(0, 0));

        JLabel lblIconEstadisticas = new JLabel();
        lblIconEstadisticas.setIcon(new ImageIcon(VentanaMenuAdmin.class.getResource("/images/icones/iconoPlaylist.png")));
        panelEstadisticas.add(lblIconEstadisticas, BorderLayout.WEST);

        JLabel lblTextEstadisticas = new JLabel("Estadisticas");
        lblTextEstadisticas.setForeground(new Color(51, 153, 102));
        lblTextEstadisticas.setFont(new Font("Arial", Font.BOLD, 16));
        lblTextEstadisticas.setHorizontalAlignment(SwingConstants.CENTER);
        panelEstadisticas.add(lblTextEstadisticas, BorderLayout.CENTER);

        JLabel lblarrow3 = new JLabel(">");
        lblarrow3.setForeground(new Color(51, 153, 51));
        lblarrow3.setFont(new Font("Arial", Font.BOLD, 18));
        panelEstadisticas.add(lblarrow3, BorderLayout.EAST);
    }

    /*
     * mostrar Perfil activo
     */
    private void mostrarPerfil() {
        String mensaje;
        String titulo = "Perfil de Administrador";
        int tipo = JOptionPane.INFORMATION_MESSAGE;

        if (controlador == null || controlador.getUsuarioActivo() == null) {
            mensaje = "No hay sesion activa";
            titulo = "Error";
            tipo = JOptionPane.ERROR_MESSAGE;
        } else {
            Usuario admin = controlador.getUsuarioActivo();
            mensaje = "Usuario: " + admin.getUsername() + "\n" 
                    + "Nombre: " + admin.getNombre() + " " + admin.getApellido() + "\n"
                    + "Idioma: " + admin.getIdioma() + "\n" 
                    + "Tipo: ADMINISTRADOR";
        }

        JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
    }
}
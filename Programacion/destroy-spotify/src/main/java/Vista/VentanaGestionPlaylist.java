package Vista.ClienteVentanas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Ventana de Gestion de Playlists (Mis Playlists).
 * Lista de playlists. Derecha: botones Crear nueva, Borrar playlist, Importar, Exportar.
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
       
    	setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Menu Principal");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 612, 505);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panelHeader = new JPanel();
		panelHeader.setBorder(new EmptyBorder(0, 0, 0, 0));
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
		LabeliconMusic.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/music.png")));
		LabeliconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		LabeliconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(LabeliconMusic, BorderLayout.WEST);

		JLabel LabeliconUser = new JLabel("Hajar");
		LabeliconUser.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		LabeliconUser.setHorizontalAlignment(SwingConstants.CENTER);
		LabeliconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(LabeliconUser, BorderLayout.EAST);

		JPanel panelFooter = new JPanel();
		panelFooter.setBackground(new Color(153, 204, 153));
		panelFooter.setPreferredSize(new Dimension(0, 70));
		panelFooter.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
		panelFooter.setLayout(new BorderLayout(0, 0));
		contentPane.add(panelFooter, BorderLayout.SOUTH);

		//LEFT PANEL
		JPanel panelLeft = new JPanel();
		panelLeft.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelLeft.setOpaque(false);
		panelLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
		panelFooter.add(panelLeft, BorderLayout.WEST);

		JButton btnAtras = new JButton("Atras");
		btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
		btnAtras.setForeground(new Color(51, 153, 0));
		btnAtras.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/iconAtras (1).png")));
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelLeft.add(btnAtras);
		
		//RIGHT PANEL
		JPanel panelRight = new JPanel();
		panelRight.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelRight.setOpaque(false);
		panelFooter.add(panelRight, BorderLayout.EAST);
		panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));
		
		
		JButton btnPerfil = new JButton("Perfil");
		btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
		btnPerfil.setForeground(new Color(51, 153, 0));
		btnPerfil.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelRight.add(btnPerfil);
		
        // CENTRO --------------------------------------------------------------------
        JPanel panelCentro = new JPanel(new GridLayout(1, 2, 15, 0));
        panelCentro.setBackground(new Color(240, 240, 240));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        contentPane.add(panelCentro, BorderLayout.CENTER);

        // Panel lista playlists ------------------------------------------------------------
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

        // Panel  botones ---------------------------------------------------------
        JPanel panelDer = new JPanel();
        panelDer.setOpaque(false);
        panelDer.setLayout(new GridLayout(4, 1, 0, 15));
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

        panelDer.add(btnNueva);
        panelDer.add(btnBorrar);
        panelDer.add(btnImportar);
        panelDer.add(btnExportar);
       
    }
}

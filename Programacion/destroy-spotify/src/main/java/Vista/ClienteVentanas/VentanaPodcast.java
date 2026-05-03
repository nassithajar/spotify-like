package Vista.ClienteVentanas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;

/**
 * Ventana que muestra la lista de episodios de un Podcaster.
 * Al hacer clic en un episodio se abre VentanaReproduccionPodcast
 * 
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

		JLabel LabelTitulo = new JLabel("True Crime Spain");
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

   // CENTRO -----------------------------------------------------------------------
        JPanel panelCentro = new JPanel(new GridLayout(1, 2, 10, 0));
        panelCentro.setBackground(new Color(240, 240, 240));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        contentPane.add(panelCentro, BorderLayout.CENTER);

        // Panel lista de episodios -----------------------------------------------------------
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

        // Panel  informacion del podcaster ----------------------------------------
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

       
    }
}

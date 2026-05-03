package Vista.ClienteVentanas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;

/**
 * Ventana que muestra la lista de Podcasters disponibles
 * Al hacer clic en un podcaster se abre VentanaPodcast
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

		JLabel LabelTitulo = new JLabel("LISTA DE PODCASTERS");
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
       
        // CENTRO : lista de podcasters
        JPanel panelCentro = new JPanel(new BorderLayout());
        panelCentro.setBackground(new Color(240,240,240));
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
     
    }
}

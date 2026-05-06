package Vista.ClienteVentanas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import Controlador.Controlador;
import Modelo.POO.Cliente;
import Modelo.POO.Podcaster;
import Modelo.POO.enums.TipoUsuario;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

/**
 * Ventana "Descubrir Podcast":
 * Muestra los podcasters disponibles. Doble click -> VentanaPodcast.
 */
public class VentanaPodcasters extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JList<String> listPodcasters;
	private DefaultListModel<String> modeloPodcasters;

	private Controlador controlador;
	private List<Podcaster> podcasters;



	public VentanaPodcasters(Controlador controlador) {
		this.controlador = controlador;
		this.podcasters = controlador.getPodcasters();

		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(
				VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Descubrir Podcast");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 612, 505);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panelHeader = new JPanel();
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
		LabeliconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(LabeliconMusic, BorderLayout.WEST);

		String nombreUsuario = (controlador.getUsuarioActivo() != null)
				? controlador.getUsuarioActivo().getNombre() : "Usuario";
		JLabel LabeliconUser = new JLabel(nombreUsuario);
		LabeliconUser.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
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
		btnAtras.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/iconAtras (1).png")));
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
		btnPerfil.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelRight.add(btnPerfil);

		// CENTRO
		JPanel panelCentro = new JPanel(new BorderLayout());
		panelCentro.setBackground(new Color(240, 240, 240));
		panelCentro.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));
		contentPane.add(panelCentro, BorderLayout.CENTER);

		JLabel lblColumna = new JLabel("Lista de Podcasters (Num. reproducciones)");
		lblColumna.setFont(new Font("Arial", Font.BOLD, 15));
		lblColumna.setForeground(new Color(51, 153, 102));
		lblColumna.setBorder(BorderFactory.createEmptyBorder(0, 5, 5, 0));
		panelCentro.add(lblColumna, BorderLayout.NORTH);

		modeloPodcasters = new DefaultListModel<>();
		for (Podcaster p : podcasters) {
			int repros = 0;
			for (Modelo.POO.Podcast pod : controlador.getPodcastsDePodcaster(p.getIdArtista())) {
				repros += controlador.getReproduccionesDe(pod.getIdAudio());
			}
			modeloPodcasters.addElement(p.getNombre() + " (" + repros + " reproducciones)");
		}

		listPodcasters = new JList<>(modeloPodcasters);
		listPodcasters.setFont(new Font("Arial", Font.PLAIN, 13));
		listPodcasters.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		listPodcasters.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));

		JScrollPane scroll = new JScrollPane(listPodcasters);
		scroll.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		panelCentro.add(scroll, BorderLayout.CENTER);

		// =====================================================
		// LISTENERS
		// =====================================================

		btnAtras.addActionListener(e -> {
			new VentanaMenu(controlador).setVisible(true);
			dispose();
		});

		 btnPerfil.addActionListener(e -> mostrarPerfil());

		listPodcasters.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					int idx = listPodcasters.getSelectedIndex();
					if (idx >= 0 && idx < podcasters.size()) {
						new VentanaPodcast(controlador, podcasters.get(idx)).setVisible(true);
						dispose();
					}
				}
			}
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
    
}

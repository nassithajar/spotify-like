package Vista.ClienteVentanas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import Controlador.Controlador;
import Modelo.POO.Cliente;
import Modelo.POO.Podcast;
import Modelo.POO.Podcaster;
import Modelo.POO.enums.TipoUsuario;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Ventana que muestra los podcasts (episodios) de un Podcaster.
 * Doble click en un episodio -> reproduccion del podcast.
 */
public class VentanaPodcast extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JList<String> listEpisodios;
	private DefaultListModel<String> modeloEpisodios;
	private JTextArea txtInfoPodcaster;

	private Controlador controlador;
	private Podcaster podcaster;
	private List<Podcast> podcasts;


	public VentanaPodcast(Controlador controlador, Podcaster podcaster) {
		this.controlador = controlador;
		this.podcaster = podcaster;
		this.podcasts = new ArrayList<>();
		if (podcaster != null) {
			this.podcasts = controlador.getPodcastsDePodcaster(podcaster.getIdArtista());
		}

		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(
				VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle(podcaster != null ? podcaster.getNombre() : "Podcasts");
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

		JLabel LabelTitulo = new JLabel(podcaster != null ? podcaster.getNombre() : "PODCASTS");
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
		JPanel panelCentro = new JPanel(new GridLayout(1, 2, 10, 0));
		panelCentro.setBackground(new Color(240, 240, 240));
		panelCentro.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		contentPane.add(panelCentro, BorderLayout.CENTER);

		// IZQUIERDA: lista de episodios
		JPanel panelIzq = new JPanel(new BorderLayout(0, 5));
		panelIzq.setOpaque(false);
		panelCentro.add(panelIzq);

		JLabel lblEpisodios = new JLabel("Lista de episodios");
		lblEpisodios.setFont(new Font("Arial", Font.BOLD, 14));
		lblEpisodios.setForeground(new Color(51, 153, 102));
		lblEpisodios.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 0));
		panelIzq.add(lblEpisodios, BorderLayout.NORTH);

		modeloEpisodios = new DefaultListModel<>();
		for (Podcast p : podcasts) {
			int dur = p.getDuracion();
			String tiempo = (dur / 60) + ":" + String.format("%02d", dur % 60);
			modeloEpisodios.addElement(p.getTitulo() + " - " + tiempo);
		}

		listEpisodios = new JList<>(modeloEpisodios);
		listEpisodios.setFont(new Font("Arial", Font.PLAIN, 12));
		listEpisodios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		JScrollPane scrollEpisodios = new JScrollPane(listEpisodios);
		scrollEpisodios.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		panelIzq.add(scrollEpisodios, BorderLayout.CENTER);

		// DERECHA: info del podcaster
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

		if (podcaster != null) {
			txtInfoPodcaster.setText(
					"Nombre: " + podcaster.getNombre()
					+ "\nGenero: " + podcaster.getGenero()
					+ "\n\nDescripcion:\n"
					+ (podcaster.getDescripcion() != null ? podcaster.getDescripcion() : "-"));
		} else {
			txtInfoPodcaster.setText("(sin podcaster seleccionado)");
		}

		JScrollPane scrollInfo = new JScrollPane(txtInfoPodcaster);
		scrollInfo.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		panelDer.add(scrollInfo, BorderLayout.CENTER);

		// =====================================================
		// LISTENERS
		// =====================================================

		btnAtras.addActionListener(e -> {
			new VentanaPodcasters(controlador).setVisible(true);
			dispose();
		});

		btnPerfil.addActionListener(e -> mostrarPerfil());

		// Doble click en un episodio -> reproduccion sencilla
		listEpisodios.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					int idx = listEpisodios.getSelectedIndex();
					if (idx >= 0 && idx < podcasts.size()) {
						reproducirPodcast(podcasts.get(idx));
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

	/**
	 * Simulacion de reproduccion del podcast.
	 * 
	 */
	private void reproducirPodcast(Podcast pod) {
	    int idx = podcasts.indexOf(pod);
	    new VentanaReproduccionPodcast(controlador, new ArrayList<>(podcasts), idx, podcaster).setVisible(true);
	    dispose();
	}
}

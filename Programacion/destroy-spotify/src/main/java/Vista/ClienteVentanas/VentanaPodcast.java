package Vista.ClienteVentanas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import Controlador.Controlador;
import Modelo.POO.Podcast;
import Modelo.POO.Podcaster;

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
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Ventana Podcast");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 612, 579);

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

		JLabel LabelTitulo = new JLabel("EXPLORAR PODCAST");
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

		String nombreUsuario = "Usuario";

		if (controlador.getUsuarioActivo() != null) {
			nombreUsuario = controlador.getUsuarioActivo().getNombre();
		}

		JLabel LabeliconUser = new JLabel(nombreUsuario);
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

		JPanel panelLeft = new JPanel();
		panelLeft.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelLeft.setOpaque(false);
		panelLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
		panelFooter.add(panelLeft, BorderLayout.WEST);

		JButton btnAtras = new JButton("Atras");
		btnAtras.addActionListener(e -> {
			new VentanaPodcasters(controlador).setVisible(true);
			dispose();
		});
		btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
		btnAtras.setForeground(new Color(51, 153, 0));
		btnAtras.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/iconAtras (1).png")));
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelLeft.add(btnAtras);

		JPanel panelRight = new JPanel();
		panelRight.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelRight.setOpaque(false);
		panelFooter.add(panelRight, BorderLayout.EAST);
		panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));

		JButton btnPerfil = new JButton("Perfil");
		btnPerfil.addActionListener(e -> {
			new VentanaPerfil(controlador).setVisible(true);
			dispose();
		});
		btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
		btnPerfil.setForeground(new Color(51, 153, 0));
		btnPerfil.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelRight.add(btnPerfil);

		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(20, 40, 20, 40));
		panelCentro.setBackground(new Color(240, 240, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new java.awt.GridLayout(0, 2, 10, 0));

		JPanel panelIzq = new JPanel();
		panelIzq.setOpaque(false);
		panelCentro.add(panelIzq);
		panelIzq.setLayout(new BorderLayout(0, 0));

		JLabel lblEpisodios = new JLabel("Lista de episodios");
		lblEpisodios.setFont(new Font("Arial", Font.BOLD, 15));
		lblEpisodios.setForeground(new Color(0, 100, 0));
		lblEpisodios.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
		panelIzq.add(lblEpisodios, BorderLayout.NORTH);

		modeloEpisodios = new DefaultListModel<String>();
		cargarEpisodios();

		listEpisodios = new JList<String>(modeloEpisodios);
		listEpisodios.setFont(new Font("Arial", Font.BOLD, 14));
		listEpisodios.setForeground(new Color(46, 100, 46));
		listEpisodios.setFixedCellHeight(35);
		listEpisodios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		listEpisodios.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		listEpisodios.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				if (e.getClickCount() == 2) {
					abrirPodcastSeleccionado();
				}
			}
		});

		JScrollPane scrollEpisodios = new JScrollPane(listEpisodios);
		scrollEpisodios.setBorder(new LineBorder(new Color(0, 100, 0)));
		panelIzq.add(scrollEpisodios, BorderLayout.CENTER);

		JPanel panelDer = new JPanel();
		panelDer.setOpaque(false);
		panelCentro.add(panelDer);
		panelDer.setLayout(new BorderLayout(0, 0));

		JLabel lblInfo = new JLabel("Información del podcaster");
		lblInfo.setFont(new Font("Arial", Font.BOLD, 15));
		lblInfo.setForeground(new Color(0, 100, 0));
		lblInfo.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
		panelDer.add(lblInfo, BorderLayout.NORTH);

		JPanel panelInfo = new JPanel();
		panelInfo.setOpaque(false);
		panelInfo.setLayout(new BorderLayout(0, 10));
		panelDer.add(panelInfo, BorderLayout.CENTER);

		txtInfoPodcaster = new JTextArea();
		txtInfoPodcaster.setFont(new Font("Arial", Font.PLAIN, 13));
		txtInfoPodcaster.setEditable(false);
		txtInfoPodcaster.setLineWrap(true);
		txtInfoPodcaster.setWrapStyleWord(true);
		txtInfoPodcaster.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		cargarInformacionPodcaster();

		JScrollPane scrollInfo = new JScrollPane(txtInfoPodcaster);
		scrollInfo.setBorder(new LineBorder(new Color(0, 100, 0)));
		scrollInfo.setPreferredSize(new Dimension(250, 140));
		panelInfo.add(scrollInfo, BorderLayout.NORTH);

		JPanel panelFoto = new JPanel();
		panelFoto.setBackground(new Color(240, 240, 240));
		panelFoto.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelInfo.add(panelFoto, BorderLayout.CENTER);
		panelFoto.setLayout(new BorderLayout(0, 0));

		JLabel lblFoto = new JLabel("Foto del Podcaster");
		lblFoto.setForeground(new Color(0, 100, 0));
		lblFoto.setFont(new Font("Arial", Font.BOLD, 15));
		panelFoto.add(lblFoto, BorderLayout.NORTH);

		JLabel lblImage = new JLabel("");
		lblImage.setHorizontalAlignment(SwingConstants.CENTER);
		panelFoto.add(lblImage, BorderLayout.CENTER);

		cargarImagenPodcaster(lblImage);
	}

	private void cargarEpisodios() {

		if (podcasts == null || podcasts.isEmpty()) {

			modeloEpisodios.addElement("No hay episodios disponibles");

		} else {

			for (Podcast p : podcasts) {

				int duracion = p.getDuracion();

				String tiempo = (duracion / 60) + ":" + String.format("%02d", duracion % 60);

				modeloEpisodios.addElement(p.getTitulo() + " - " + tiempo);
			}
		}
	}

	private void cargarInformacionPodcaster() {

		if (podcaster != null) {

			String descripcion = "-";

			if (podcaster.getDescripcion() != null) {
				descripcion = podcaster.getDescripcion();
			}

			txtInfoPodcaster.setText("Nombre: " + podcaster.getNombre()
					+ "\nGenero: " + podcaster.getGenero()
					+ "\nDescripcion: " + descripcion);

		} else {

			txtInfoPodcaster.setText("Sin podcaster seleccionado");
		}
	}

	private void cargarImagenPodcaster(JLabel lblImage) {

	    if (podcaster != null) {

	        String ruta = "/images/podcasters/" + podcaster.getImagen();

	        if (VentanaPodcast.class.getResource(ruta) != null) {

	            ImageIcon icon = new ImageIcon(VentanaPodcast.class.getResource(ruta));
	            Image img = icon.getImage();
	            Image imgEscalada = img.getScaledInstance(220, 220, Image.SCALE_SMOOTH);

	            lblImage.setIcon(new ImageIcon(imgEscalada));
	            lblImage.setText("");

	        } else {

	            lblImage.setIcon(null);
	            lblImage.setText("Imagen no disponible");
	        }
	    }
	}

	private void abrirPodcastSeleccionado() {

		int index = listEpisodios.getSelectedIndex();

		if (index >= 0 && index < podcasts.size()) {

			new VentanaReproduccionPodcast(controlador, new ArrayList<Podcast>(podcasts), index, podcaster).setVisible(true);
			dispose();
		}
	}
}
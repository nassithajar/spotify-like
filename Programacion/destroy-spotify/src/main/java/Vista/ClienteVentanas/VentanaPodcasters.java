package Vista.ClienteVentanas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.List;
import java.awt.ScrollPane;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import Controlador.Controlador;
import Modelo.POO.Podcast;
import Modelo.POO.Podcaster;

public class VentanaPodcasters extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Controlador controlador;
	private ArrayList<Podcaster> podcasters;
	private List list;

	public VentanaPodcasters(Controlador controlador) {

		this.setControlador(controlador);
		this.podcasters = controlador.getPodcasters();

		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Descubrir Podcast");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 801, 748);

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
			new VentanaMenu(controlador).setVisible(true);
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
		panelCentro.setBorder(new EmptyBorder(30, 40, 30, 40));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new java.awt.GridLayout(0, 2, 0, 0));

		JPanel panelLeftCenter = new JPanel();
		panelLeftCenter.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelCentro.add(panelLeftCenter);
		panelLeftCenter.setLayout(new BorderLayout(0, 0));

		JPanel panelHeaderLeftCenter = new JPanel();
		panelHeaderLeftCenter.setBorder(new EmptyBorder(15, 15, 15, 15));
		panelLeftCenter.add(panelHeaderLeftCenter, BorderLayout.NORTH);
		panelHeaderLeftCenter.setLayout(new BoxLayout(panelHeaderLeftCenter, BoxLayout.X_AXIS));

		JLabel lblLista = new JLabel("Lista de podcasters");
		lblLista.setAlignmentY(Component.TOP_ALIGNMENT);
		lblLista.setAlignmentX(Component.RIGHT_ALIGNMENT);
		lblLista.setForeground(new Color(0, 100, 0));
		lblLista.setFont(new Font("Arial", Font.BOLD, 15));
		panelHeaderLeftCenter.add(lblLista);

		ScrollPane scrollPane = new ScrollPane();
		panelLeftCenter.add(scrollPane, BorderLayout.CENTER);

		list = new List();

		if (podcasters == null || podcasters.isEmpty()) {

			list.add("No hay podcasters");

		} else {

			for (Podcaster p : podcasters) {

				int reproducciones = 0;

				ArrayList<Podcast> listaPodcasts = controlador.getPodcastsDePodcaster(p.getIdArtista());

				for (Podcast pod : listaPodcasts) {

					reproducciones = reproducciones + controlador.getReproduccionesDe(pod.getIdAudio());
				}

				list.add(p.getNombre() + " (" + reproducciones + " reproducciones)");
			}
		}

		list.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				if (e.getClickCount() == 2) {

					int index = list.getSelectedIndex();

					if (index != -1 && podcasters != null && !podcasters.isEmpty()) {

						Podcaster podcasterSeleccionado = podcasters.get(index);

						new VentanaPodcast(controlador, podcasterSeleccionado).setVisible(true);
						dispose();
					}
				}
			}
		});

		scrollPane.add(list);

		JPanel panelRightCenter = new JPanel();
		panelRightCenter.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelCentro.add(panelRightCenter);
		panelRightCenter.setLayout(new BorderLayout(0, 0));

		JPanel panelInfoCenter = new JPanel();
		panelInfoCenter.setBorder(new EmptyBorder(20, 25, 20, 25));
		panelRightCenter.add(panelInfoCenter, BorderLayout.CENTER);
		panelInfoCenter.setLayout(null);

		JLabel lblInformacion = new JLabel("Información del podcaster");
		lblInformacion.setBounds(0, 21, 200, 18);
		lblInformacion.setForeground(new Color(0, 100, 0));
		lblInformacion.setFont(new Font("Arial", Font.BOLD, 15));
		panelInfoCenter.add(lblInformacion);

		JLabel lblNombre = new JLabel("Nombre :");
		lblNombre.setBounds(10, 60, 80, 14);
		lblNombre.setForeground(new Color(0, 100, 0));
		lblNombre.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblNombre);

		JLabel lblNombreValor = new JLabel("");
		lblNombreValor.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNombreValor.setBounds(110, 58, 200, 16);
		panelInfoCenter.add(lblNombreValor);

		JLabel lblGenero = new JLabel("Género :");
		lblGenero.setBounds(10, 93, 80, 14);
		lblGenero.setForeground(new Color(0, 100, 0));
		lblGenero.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblGenero);

		JLabel lblGeneroValor = new JLabel("");
		lblGeneroValor.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblGeneroValor.setBounds(110, 92, 200, 16);
		panelInfoCenter.add(lblGeneroValor);

		JLabel lblDescripcion = new JLabel("Descripción :");
		lblDescripcion.setBounds(10, 128, 88, 14);
		lblDescripcion.setForeground(new Color(0, 100, 0));
		lblDescripcion.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblDescripcion);

		JLabel lblDescripcionValor = new JLabel("");
		lblDescripcionValor.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblDescripcionValor.setBounds(110, 119, 200, 35);
		panelInfoCenter.add(lblDescripcionValor);

		JPanel panelFoto = new JPanel();
		panelFoto.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelFoto.setBounds(0, 215, 300, 239);
		panelFoto.setLayout(new BorderLayout(0, 0));
		panelInfoCenter.add(panelFoto);

		JPanel panelHeaderFoto = new JPanel();
		panelHeaderFoto.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelFoto.add(panelHeaderFoto, BorderLayout.NORTH);
		panelHeaderFoto.setLayout(new BoxLayout(panelHeaderFoto, BoxLayout.X_AXIS));

		JLabel lblFoto = new JLabel("Foto del Podcaster");
		lblFoto.setForeground(new Color(0, 100, 0));
		lblFoto.setFont(new Font("Arial", Font.BOLD, 15));
		panelHeaderFoto.add(lblFoto);

		JLabel lblImage = new JLabel("");
		lblImage.setHorizontalAlignment(SwingConstants.CENTER);
		panelFoto.add(lblImage, BorderLayout.CENTER);

		list.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				int index = list.getSelectedIndex();

				if (index != -1 && podcasters != null && !podcasters.isEmpty()) {

					Podcaster p = podcasters.get(index);

					lblNombreValor.setText(p.getNombre());
					lblGeneroValor.setText(p.getGenero());

					String descripcion = "";

					if (p.getDescripcion() != null) {
						descripcion = p.getDescripcion();
					}

					lblDescripcionValor.setText("<html>" + descripcion + "</html>");

					String ruta = "/images/podcasters/" + p.getImagen();

					if (VentanaPodcasters.class.getResource(ruta) != null) {

						ImageIcon icon = new ImageIcon(VentanaPodcasters.class.getResource(ruta));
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
		});

		if (podcasters != null && !podcasters.isEmpty()) {

			Podcaster p = podcasters.get(0);

			lblNombreValor.setText(p.getNombre());
			lblGeneroValor.setText(p.getGenero());

			String descripcion = "";

			if (p.getDescripcion() != null) {
				descripcion = p.getDescripcion();
			}

			lblDescripcionValor.setText("<html>" + descripcion + "</html>");

			String ruta = "/images/podcasters/" + p.getImagen();

			if (VentanaPodcasters.class.getResource(ruta) != null) {

				ImageIcon icon = new ImageIcon(VentanaPodcasters.class.getResource(ruta));
				Image img = icon.getImage();
				Image imgEscalada = img.getScaledInstance(220, 220, Image.SCALE_SMOOTH);

				lblImage.setIcon(new ImageIcon(imgEscalada));

			} else {

				lblImage.setText("Imagen no disponible");
			}
		}
	}

	public Controlador getControlador() {
		return controlador;
	}

	public void setControlador(Controlador controlador) {
		this.controlador = controlador;
	}
}
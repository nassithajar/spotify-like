package Vista.ClienteVentanas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import Controlador.Controlador;
import Modelo.POO.Cancion;
import Modelo.POO.Playlist;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

/**
 * Ventana de una playlist.
 * Muestra canciones, permite abrir reproduccion, compartir y borrar.
 */
public class VentanaPlaylist extends JFrame {

	private static final long serialVersionUID = 1L;

	private JPanel contentPane;
	private Controlador controlador;
	private Playlist playlist;
	private ArrayList<Cancion> canciones;
	private JPanel panelCanciones;

	/**
	 * Crea la ventana de playlist.
	 *
	 * @param controlador controlador principal
	 * @param playlist playlist seleccionada
	 *
	 */
	
	public VentanaPlaylist(Controlador controlador, ArrayList<Cancion> cancionesFavoritas) {

		this(controlador, (Playlist) null);

		this.canciones = cancionesFavoritas;

		setTitle("Favoritos");
	}
	public VentanaPlaylist(Controlador controlador, Playlist playlist) {

		this.controlador = controlador;
		this.playlist = playlist;
		this.canciones = new ArrayList<Cancion>();

		if (playlist != null) {
			this.canciones = controlador.getCancionesPlaylist(playlist.getIdPlaylist());
		}

		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit()
				.getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));

		String tituloVentana = "Playlist";

		if (playlist != null) {
			tituloVentana = playlist.getTitulo();
		}

		setTitle(tituloVentana);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 760, 579);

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

		String tituloPantalla = "FAVORITOS";

		if (playlist != null) {
			tituloPantalla = playlist.getTitulo().toUpperCase();
		}

		JLabel LabelTitulo = new JLabel(tituloPantalla);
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
		btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
		btnPerfil.setForeground(new Color(51, 153, 0));
		btnPerfil.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelRight.add(btnPerfil);

		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(20, 30, 20, 30));
		panelCentro.setBackground(new Color(240, 240, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

		panelCanciones = new JPanel();
		panelCanciones.setLayout(new BoxLayout(panelCanciones, BoxLayout.Y_AXIS));
		panelCanciones.setBackground(Color.WHITE);

		if (canciones == null || canciones.isEmpty()) {

			JLabel lblVacio = new JLabel("No hay canciones en esta playlist");
			lblVacio.setFont(new Font("Arial", Font.BOLD, 14));
			lblVacio.setForeground(new Color(0, 100, 0));
			lblVacio.setBorder(new EmptyBorder(20, 20, 20, 20));
			panelCanciones.add(lblVacio);

		} else {

			for (Cancion cancion : canciones) {

				JPanel fila = new JPanel();
				fila.setBackground(Color.WHITE);
				fila.setBorder(BorderFactory.createCompoundBorder(
						new LineBorder(new Color(220, 220, 220)),
						new EmptyBorder(8, 12, 8, 12)));
				fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
				fila.setLayout(new BorderLayout(10, 0));

				String musico = "-";

				if (cancion.getAlbum() != null && cancion.getAlbum().getArtista() != null) {
					musico = cancion.getAlbum().getArtista().getNombre();
				}

				int reproducciones = controlador.getReproduccionesDe(cancion.getIdAudio());
				int duracion = cancion.getDuracion();
				String tiempo = (duracion / 60) + ":" + String.format("%02d", duracion % 60);

				String texto = cancion.getTitulo() + " - " + musico + " - "
						+ reproducciones + " repr. - " + tiempo;

				JLabel lblCancion = new JLabel(texto);
				lblCancion.setFont(new Font("Arial", Font.BOLD, 14));
				lblCancion.setForeground(new Color(46, 100, 46));
				lblCancion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
				fila.add(lblCancion, BorderLayout.CENTER);

				JPanel panelBotones = new JPanel();
				panelBotones.setOpaque(false);
				panelBotones.setLayout(new FlowLayout(FlowLayout.RIGHT, 5, 0));

				JButton btnCompartir = new JButton("Compartir");
				btnCompartir.setFont(new Font("Arial", Font.BOLD, 11));
				btnCompartir.setForeground(Color.WHITE);
				btnCompartir.setBackground(new Color(46, 139, 87));
				btnCompartir.setFocusPainted(false);
				btnCompartir.setPreferredSize(new Dimension(95, 30));
				panelBotones.add(btnCompartir);

				JButton btnBorrar = new JButton("Borrar");
				btnBorrar.setFont(new Font("Arial", Font.BOLD, 11));
				btnBorrar.setForeground(Color.WHITE);
				btnBorrar.setBackground(Color.RED);
				btnBorrar.setFocusPainted(false);
				btnBorrar.setPreferredSize(new Dimension(90, 30));
				panelBotones.add(btnBorrar);

				fila.add(panelBotones, BorderLayout.EAST);

				lblCancion.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {

						int index = canciones.indexOf(cancion);

						if (index >= 0) {
							new VentanaReproduccion(controlador, canciones, index).setVisible(true);
							dispose();
						}
					}
				});

				btnCompartir.addActionListener(e -> {

					String enlace = "spotify://cancion/" + cancion.getIdAudio();

					java.awt.datatransfer.StringSelection seleccion =
							new java.awt.datatransfer.StringSelection(enlace);

					Toolkit.getDefaultToolkit().getSystemClipboard().setContents(seleccion, null);

					JOptionPane.showMessageDialog(null,
							"Enlace copiado al portapapeles:\n" + enlace,
							"Compartir",
							JOptionPane.INFORMATION_MESSAGE);
				});

				btnBorrar.addActionListener(e -> {

					if (playlist != null) {

						int respuesta = JOptionPane.showConfirmDialog(null,
								"¿Borrar \"" + cancion.getTitulo() + "\" de la playlist?",
								"Confirmar",
								JOptionPane.YES_NO_OPTION);

						if (respuesta == JOptionPane.YES_OPTION) {

							boolean ok = controlador.quitarCancionPlaylist(
									playlist.getIdPlaylist(),
									cancion.getIdAudio());

							if (ok) {

								canciones.remove(cancion);
								new VentanaPlaylist(controlador, playlist).setVisible(true);
								dispose();

							} else {

								JOptionPane.showMessageDialog(null,
										"No se pudo borrar",
										"Error",
										JOptionPane.ERROR_MESSAGE);
							}
						}

					} else {

						JOptionPane.showMessageDialog(null,
								"No hay playlist seleccionada",
								"Error",
								JOptionPane.ERROR_MESSAGE);
					}
				});

				panelCanciones.add(fila);
				panelCanciones.add(Box.createVerticalStrut(2));
			}
		}

		JScrollPane scrollPane = new JScrollPane(panelCanciones);
		scrollPane.setBorder(new LineBorder(new Color(0, 100, 0)));
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPane.getVerticalScrollBar().setUnitIncrement(16);
		panelCentro.add(scrollPane, BorderLayout.CENTER);

		btnAtras.addActionListener(e -> {
			new VentanaGestionPlaylist(controlador).setVisible(true);
			dispose();
		});

		btnPerfil.addActionListener(e -> {
			new VentanaPerfil(controlador).setVisible(true);
			dispose();
		});
	}

	public Controlador getControlador() {
		return controlador;
	}

	public void setControlador(Controlador controlador) {
		this.controlador = controlador;
	}

	public Playlist getPlaylist() {
		return playlist;
	}

	public void setPlaylist(Playlist playlist) {
		this.playlist = playlist;
	}

	public ArrayList<Cancion> getCanciones() {
		return canciones;
	}

	public void setCanciones(ArrayList<Cancion> canciones) {
		this.canciones = canciones;
	}
}
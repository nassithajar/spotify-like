package Vista.ClienteVentanas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import Controlador.Controlador;
import Modelo.POO.Anuncio;
import Modelo.POO.Playlist;
import Modelo.POO.Podcast;
import Modelo.POO.Podcaster;
import Modelo.POO.enums.TipoUsuario;
import javazoom.jl.player.Player;

import java.awt.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.FileWriter;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Random;

public class VentanaReproduccionPodcast extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private double segundosActuales = 0;
	private int duracionTotal = 234;
	private Timer timer;
	private JLabel lblContador;
	private JProgressBar progressBar;
	private boolean isPlaying = false;
	private JLabel lblPlay;
	private JComboBox<String> comboVelocidad;
	private Controlador controlador;
	private Podcast podcastSeleccionado;
	private Podcaster podcaster;
	private ArrayList<Podcast> podcasts;
	private int posicionActual;
	private Player player;
	private Thread hiloAudio;
	private boolean reproduccionRegistrada = false;
	private int contadorSalto = 0;
	private static final int TIEMPO_ENTRE_SALTOS_FREE = 10; // 600 segundos = 10 minutos

	public VentanaReproduccionPodcast(Controlador controlador, ArrayList<Podcast> podcasts, int posicionActual,
			Podcaster podcaster) {
		this.setControlador(controlador);
		this.setPodcasts(podcasts);
		this.setPosicionActual(posicionActual);
		this.setPodcaster(podcaster);
		this.podcastSeleccionado = podcasts.get(posicionActual);

		if (controlador.getUsuarioActivo().getTipo() == TipoUsuario.FREE) {

			Random random = new Random();

			this.posicionActual = random.nextInt(podcasts.size());

			podcastSeleccionado = podcasts.get(this.posicionActual);
		}

		if (podcastSeleccionado != null && podcastSeleccionado.getDuracion() > 0) {
			this.duracionTotal = 10;
		}
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Ventana Reproduccion Podcast");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 842, 807);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel LabelTitulo = new JLabel("REPRODUCCIÓN PODCAST");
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
		panelLeft.setOpaque(false);
		panelLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
		panelFooter.add(panelLeft, BorderLayout.WEST);

		JButton btnAtras = new JButton("Atras");
		btnAtras.addActionListener(e -> {
			volverAtras();
		});

		btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
		btnAtras.setForeground(new Color(51, 153, 0));
		btnAtras.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/iconAtras (1).png")));
		btnAtras.setPreferredSize(new Dimension(135, 35));
		panelLeft.add(btnAtras);

		JPanel panelRight = new JPanel();
		panelRight.setOpaque(false);
		panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));
		panelFooter.add(panelRight, BorderLayout.EAST);

		JButton btnPerfil = new JButton("Perfil");
		btnPerfil.addActionListener(e -> {
			abrirPerfil();
		});
		btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
		btnPerfil.setForeground(new Color(51, 153, 0));
		btnPerfil.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelRight.add(btnPerfil);

		JPanel panelCentro = new JPanel();
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

		JPanel panelHeaderCenter = new JPanel();
		panelHeaderCenter.setLayout(new GridLayout(1, 3, 5, 5));
		panelHeaderCenter.setBorder(new EmptyBorder(10, 20, 10, 20));
		panelCentro.add(panelHeaderCenter, BorderLayout.NORTH);

		JLabel lblFichero = new JLabel("Exportar a Fichero");
		lblFichero.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				exportarPodcastAFichero();
			}
		});
		lblFichero.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblFichero.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/exportar.png")));
		lblFichero.setHorizontalAlignment(SwingConstants.LEFT);
		lblFichero.setFont(new Font("Arial", Font.BOLD, 15));
		lblFichero.setForeground(new Color(0, 100, 0));
		panelHeaderCenter.add(lblFichero);

		JLabel lblFavorito = new JLabel("Favorito");
		lblFavorito.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				añadirPodcastAFavoritos();
			}

		});
		lblFavorito.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblFavorito.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/favorito.png")));
		lblFavorito.setHorizontalAlignment(SwingConstants.CENTER);
		lblFavorito.setFont(new Font("Arial", Font.BOLD, 15));
		lblFavorito.setForeground(new Color(0, 100, 0));
		panelHeaderCenter.add(lblFavorito);

		JLabel lblAñadir = new JLabel("Añadir a playlist");
		lblAñadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				añadirPodcastAPlaylist();
			}
		});
		lblAñadir.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblAñadir.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/añadir.png")));
		lblAñadir.setFont(new Font("Arial", Font.BOLD, 15));
		lblAñadir.setForeground(new Color(0, 100, 0));
		lblAñadir.setHorizontalAlignment(SwingConstants.RIGHT);
		panelHeaderCenter.add(lblAñadir);

		JPanel panelCardsCenter = new JPanel();
		panelCardsCenter.setBorder(new EmptyBorder(20, 20, 20, 20));
		panelCentro.add(panelCardsCenter, BorderLayout.CENTER);
		panelCardsCenter.setLayout(new BoxLayout(panelCardsCenter, BoxLayout.Y_AXIS));

		JPanel panelImage = new JPanel();
		panelImage.setBackground(new Color(240, 240, 240));
		panelImage.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelImage.setPreferredSize(new Dimension(220, 220));
		panelImage.setMaximumSize(new Dimension(220, 220));
		panelImage.setMinimumSize(new Dimension(220, 220));
		panelImage.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelCardsCenter.add(panelImage);

		JLabel lblImage = new JLabel("");
		lblImage.setHorizontalAlignment(SwingConstants.CENTER);
		lblImage.setPreferredSize(new Dimension(220, 220));
		lblImage.setMaximumSize(new Dimension(220, 220));
		lblImage.setMinimumSize(new Dimension(220, 220));

		if (podcaster != null) {

			String rutaImagen = "/images/podcasters/" + podcaster.getImagen();

			if (VentanaReproduccionPodcast.class.getResource(rutaImagen) != null) {

				ImageIcon icon = new ImageIcon(VentanaReproduccionPodcast.class.getResource(rutaImagen));

				Image img = icon.getImage();

				Image imgEscalada = img.getScaledInstance(220, 220, Image.SCALE_SMOOTH);

				lblImage.setIcon(new ImageIcon(imgEscalada));
				lblImage.setText("");

			} else {

				lblImage.setIcon(null);
				lblImage.setText("Imagen no disponible");
			}

		} else {

			lblImage.setText("Sin podcaster");
		}

		panelImage.add(lblImage);

		panelCardsCenter.add(Box.createVerticalStrut(20));

		JPanel panelPlay = new JPanel();
		panelPlay.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelPlay.setBackground(new Color(240, 240, 240));
		panelPlay.setPreferredSize(new Dimension(800, 70));
		panelPlay.setMaximumSize(new Dimension(2147483647, 70));
		panelPlay.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelCardsCenter.add(panelPlay);
		panelPlay.setLayout(new BoxLayout(panelPlay, BoxLayout.X_AXIS));

		JPanel panelAnterior = new JPanel();
		panelAnterior.setBorder(new LineBorder(new Color(0, 128, 0)));
		panelAnterior.setBackground(new Color(240, 240, 240));
		panelAnterior.setPreferredSize(new Dimension(200, 40));
		panelAnterior.setMaximumSize(new Dimension(200, 40));
		panelAnterior.setLayout(new BorderLayout(0, 0));
		panelPlay.add(panelAnterior);

		JLabel lblAnterior = new JLabel("            Anterior");
		lblAnterior.setHorizontalAlignment(SwingConstants.CENTER);
		lblAnterior.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblAnterior.setOpaque(true);
		lblAnterior.setBackground(new Color(240, 240, 240));
		lblAnterior.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/anterior.png")));
		lblAnterior.setFont(new Font("Arial", Font.BOLD, 15));
		lblAnterior.setForeground(new Color(0, 100, 0));
		lblAnterior.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				lblAnterior.setBackground(new Color(153, 204, 153));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				lblAnterior.setBackground(new Color(240, 240, 240));
			}

			@Override
			public void mouseClicked(MouseEvent e) {
				irPodcastAnterior();
			}
		});
		panelAnterior.add(lblAnterior, BorderLayout.CENTER);

		panelPlay.add(Box.createHorizontalGlue());

		JPanel panelPlayCenter = new JPanel();
		panelPlayCenter.setBorder(new LineBorder(new Color(0, 128, 0)));
		panelPlayCenter.setBackground(new Color(240, 240, 240));
		panelPlayCenter.setPreferredSize(new Dimension(200, 40));
		panelPlayCenter.setMaximumSize(new Dimension(200, 40));
		panelPlayCenter.setLayout(new GridLayout(1, 1));
		panelPlay.add(panelPlayCenter);

		lblPlay = new JLabel("Play");
		lblPlay.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblPlay.setOpaque(true);
		lblPlay.setBackground(new Color(240, 240, 240));
		lblPlay.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/play.png")));
		lblPlay.setHorizontalAlignment(SwingConstants.CENTER);
		lblPlay.setFont(new Font("Arial", Font.BOLD, 15));
		lblPlay.setForeground(new Color(0, 100, 0));
		panelPlayCenter.add(lblPlay);

		panelPlay.add(Box.createHorizontalGlue());
		JPanel panelSiguiente = new JPanel();
		panelSiguiente.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				panelSiguiente.setBackground(new Color(153, 204, 153));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				panelSiguiente.setBackground(new Color(240, 240, 240));
			}

			@Override
			public void mouseClicked(MouseEvent e) {
				irPodcastSiguiente();
			}

		});

		panelSiguiente.setCursor(new Cursor(Cursor.HAND_CURSOR));
		panelSiguiente.setOpaque(true);
		panelSiguiente.setBorder(new LineBorder(new Color(0, 100, 0)));
		panelSiguiente.setBackground(new Color(240, 240, 240));
		panelSiguiente.setPreferredSize(new Dimension(200, 40));
		panelSiguiente.setMaximumSize(new Dimension(200, 40));
		panelPlay.add(panelSiguiente);
		panelSiguiente.setLayout(new GridLayout(0, 2, 0, 0));

		JLabel lblSiguiente = new JLabel("Siguiente");
		lblSiguiente.setHorizontalAlignment(SwingConstants.RIGHT);
		lblSiguiente.setFont(new Font("Arial", Font.BOLD, 15));
		lblSiguiente.setForeground(new Color(0, 100, 0));
		panelSiguiente.add(lblSiguiente);

		JLabel lblSimbolo = new JLabel("");
		lblSimbolo.setHorizontalAlignment(SwingConstants.RIGHT);
		lblSimbolo.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/siguiente.png")));
		panelSiguiente.add(lblSimbolo);

		panelCardsCenter.add(Box.createVerticalStrut(20));

		JPanel panelInformacion = new JPanel();
		panelInformacion.setBorder(new LineBorder(new Color(0, 128, 0)));
		panelInformacion.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelInformacion.setLayout(new GridLayout(0, 1, 0, 0));
		panelCardsCenter.add(panelInformacion);

		JTextArea textAreaInformacion = new JTextArea();
		textAreaInformacion.setRows(5);
		textAreaInformacion.setEditable(false);
		textAreaInformacion.setText("INFORMACION" + "\nPodcast: " + podcastSeleccionado.getTitulo() + "\nPodcaster: "
				+ podcaster.getNombre() + "\nDescripcion: " + podcastSeleccionado.getColaboradores() + "\nDuracion: "
				+ formatearTiempo(duracionTotal));
		panelInformacion.add(textAreaInformacion);

		panelCardsCenter.add(Box.createVerticalStrut(10));

		lblContador = new JLabel("0:00 / " + formatearTiempo(duracionTotal));
		lblContador.setHorizontalAlignment(SwingConstants.CENTER);
		lblContador.setFont(new Font("Arial", Font.BOLD, 14));
		lblContador.setForeground(new Color(0, 100, 0));
		lblContador.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelCardsCenter.add(lblContador);

		panelCardsCenter.add(Box.createVerticalStrut(8));

		progressBar = new JProgressBar(0, duracionTotal);
		progressBar.setValue(0);
		progressBar.setStringPainted(false);
		progressBar.setPreferredSize(new Dimension(500, 12));
		progressBar.setMaximumSize(new Dimension(500, 12));

		comboVelocidad = new JComboBox<>(new String[] { "0.5x", "1x", "1.5x" });
		comboVelocidad.setSelectedItem("1x");
		comboVelocidad.setFont(new Font("Arial", Font.BOLD, 14));
		comboVelocidad.setForeground(new Color(0, 100, 0));
		comboVelocidad.setMaximumSize(new Dimension(90, 30));

		JPanel panelBarra = new JPanel();
		panelBarra.setLayout(new BoxLayout(panelBarra, BoxLayout.X_AXIS));
		panelBarra.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelBarra.setMaximumSize(new Dimension(620, 35));
		panelBarra.add(progressBar);
		panelBarra.add(Box.createHorizontalStrut(10));
		panelBarra.add(comboVelocidad);

		panelCardsCenter.add(panelBarra);

		timer = new Timer(1000, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				actualizarTiempoPodcast();
			}
		});

		lblPlay.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				controlarPlayPause();
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				lblPlay.setBackground(new Color(153, 204, 153));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				lblPlay.setBackground(new Color(240, 240, 240));
			}
		});
	}

	/**
	 * Vuelve a la ventana de podcasts y detiene el audio actual.
	 */
	private void volverAtras() {

		pararMP3();

		new VentanaPodcast(controlador, podcaster).setVisible(true);

		dispose();
	}

	/**
	 * Abre la ventana de perfil y detiene el audio actual.
	 */
	private void abrirPerfil() {

		pararMP3();

		new VentanaPerfil(controlador).setVisible(true);

		dispose();
	}

	/**
	 * Exporta la información del podcast seleccionado a un fichero de texto.
	 */
	private void exportarPodcastAFichero() {

		try {

			FileWriter fw = new FileWriter("Fichero/" + podcastSeleccionado.getTitulo() + ".txt");

			fw.write("PODCAST\n");
			fw.write("-------------------\n");
			fw.write("Titulo: " + podcastSeleccionado.getTitulo() + "\n");
			fw.write("Podcaster: " + podcaster.getNombre() + "\n");
			fw.write("Descripcion: " + podcastSeleccionado.getColaboradores() + "\n");
			fw.write("Duracion: " + formatearTiempo(duracionTotal));

			fw.close();

			JOptionPane.showMessageDialog(null, "Fichero exportado correctamente");

		} catch (Exception ex) {

			JOptionPane.showMessageDialog(null, "Error exportando fichero");
		}
	}

	/**
	 * Añade el podcast seleccionado a favoritos del usuario activo.
	 */
	private void añadirPodcastAFavoritos() {

		if (controlador.getUsuarioActivo() != null && podcastSeleccionado != null) {

			int idUsuario = controlador.getUsuarioActivo().getIdUsuario();
			int idPodcast = podcastSeleccionado.getIdAudio();

			boolean ok = controlador.marcarFavorito(idUsuario, idPodcast);

			if (ok) {

				JOptionPane.showMessageDialog(null, "Podcast añadido a favoritos");

			} else {

				JOptionPane.showMessageDialog(null, "No se pudo añadir a favoritos");
			}

		} else {

			JOptionPane.showMessageDialog(null, "No hay usuario o podcast seleccionado");
		}
	}

	/**
	 * Muestra las playlists del usuario activo en un JComboBox y añade el podcast
	 * seleccionado a la playlist elegida.
	 */
	private void añadirPodcastAPlaylist() {

		if (controlador.getUsuarioActivo() != null && podcastSeleccionado != null) {

			ArrayList<Playlist> playlists = controlador.getPlaylistsUsuario();

			if (playlists == null || playlists.isEmpty()) {

				JOptionPane.showMessageDialog(null, "No tienes playlists creadas", "Playlist",
						JOptionPane.WARNING_MESSAGE);

			} else {

				JComboBox<String> comboPlaylists = new JComboBox<String>();

				for (Playlist playlist : playlists) {
					comboPlaylists.addItem(playlist.getTitulo());
				}

				int respuesta = JOptionPane.showConfirmDialog(null, comboPlaylists, "Selecciona una playlist",
						JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

				if (respuesta == JOptionPane.OK_OPTION) {

					String nombrePlaylist = (String) comboPlaylists.getSelectedItem();

					if (nombrePlaylist != null && !nombrePlaylist.isEmpty()) {

						int idUsuario = controlador.getUsuarioActivo().getIdUsuario();
						int idPodcast = podcastSeleccionado.getIdAudio();

						boolean ok = controlador.añadirCancionPlaylist(idUsuario, nombrePlaylist, idPodcast);

						if (ok) {

							JOptionPane.showMessageDialog(null, "Podcast añadido a playlist");

						} else {

							JOptionPane.showMessageDialog(null, "Este podcast ya está añadido en esta playlist",
									"Playlist", JOptionPane.WARNING_MESSAGE);
						}
					}
				}
			}

		} else {

			JOptionPane.showMessageDialog(null, "No hay usuario o podcast seleccionado");
		}
	}

	/**
	 * Abre el podcast anterior si existe.
	 */
	private void irPodcastAnterior() {

		if (posicionActual > 0) {

			pararMP3();

			new VentanaReproduccionPodcast(controlador, podcasts, posicionActual - 1, podcaster).setVisible(true);

			dispose();
		}
	}

	/**
	 * Abre el podcast siguiente si existe. Si el usuario es FREE, debe esperar 10
	 * minutos de reproducción antes de poder saltar al siguiente podcast.
	 */
	private void irPodcastSiguiente() {

		boolean puedeSaltar = true;

		if (controlador.getUsuarioActivo().getTipo() == TipoUsuario.FREE) {

			if (contadorSalto < TIEMPO_ENTRE_SALTOS_FREE) {

				puedeSaltar = false;

				JOptionPane.showMessageDialog(null,
						"Usuario FREE: tienes que esperar 10 minutos para saltar otro podcast");
			}
		}

		if (puedeSaltar && posicionActual < podcasts.size() - 1) {

			contadorSalto = 0;

			pararMP3();

			new VentanaReproduccionPodcast(controlador, podcasts, posicionActual + 1, podcaster).setVisible(true);

			dispose();
		}
	}

	/**
	 * Controla la reproducción y pausa del podcast. También registra la
	 * reproducción una sola vez.
	 */
	private void controlarPlayPause() {

		if (!isPlaying) {

			isPlaying = true;

			lblPlay.setText("Pause");

			lblPlay.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/pause.png")));

			if (!reproduccionRegistrada) {

				controlador.registrarReproduccion(podcastSeleccionado.getIdAudio());

				reproduccionRegistrada = true;
			}

			reproducirMP3();

			timer.start();

		} else {

			isPlaying = false;

			lblPlay.setText("Play");

			lblPlay.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/play.png")));

			pararMP3();

			timer.stop();
		}
	}

	/**
	 * Reproduce el archivo mp3 del podcast seleccionado.
	 */
	private void reproducirMP3() {

		try {
			System.out.println("Play podcast clicked");
			System.out.println("Podcast: " + podcastSeleccionado.getTitulo());
			System.out.println("Archivo: " + podcastSeleccionado.getArchivoAudio());
			
			if (podcastSeleccionado != null && podcastSeleccionado.getArchivoAudio() != null) {

				String ruta = "/audios/podcasts/" + podcastSeleccionado.getArchivoAudio();

				InputStream inputStream = VentanaReproduccionPodcast.class.getResourceAsStream(ruta);
				if (inputStream != null) {
					System.out.println("MP3 encontrado");
				} else {
					System.out.println("MP3 NO encontrado");
				}
				if (inputStream != null) {

					player = new Player(inputStream);

					hiloAudio = new Thread(new Runnable() {
						@Override
						public void run() {
							try {
								player.play();
							} catch (Exception e) {
								System.out.println("Error reproduciendo podcast: " + e.getMessage());
							}
						}
					});

					hiloAudio.start();

				} else {

					System.out.println("Podcast no encontrado: " + ruta);
				}
			}

		} catch (Exception e) {

			System.out.println("Error MP3 podcast: " + e.getMessage());
		}
	}

	/**
	 * Para la reproducción del mp3 actual.
	 */
	private void pararMP3() {

		try {

			if (player != null) {
				player.close();
			}

		} catch (Exception e) {

			System.out.println("Error parando podcast: " + e.getMessage());
		}
	}

	/**
	 * Actualiza el contador y la barra de progreso según la velocidad seleccionada.
	 */
	private void actualizarTiempoPodcast() {

		String velocidad = comboVelocidad.getSelectedItem().toString();

		contadorSalto++;

		if (velocidad.equals("0.5x")) {
			segundosActuales += 0.5;
		} else if (velocidad.equals("1x")) {
			segundosActuales += 1;
		} else if (velocidad.equals("1.5x")) {
			segundosActuales += 1.5;
		}

		lblContador.setText(formatearTiempo((int) segundosActuales) + " / " + formatearTiempo(duracionTotal));
		progressBar.setValue((int) segundosActuales);

		if (segundosActuales >= duracionTotal) {

			timer.stop();

			pararMP3();

			isPlaying = false;

			mostrarAnuncioFree();

			lblPlay.setText("Play");

			lblPlay.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/play.png")));
		}
	}

	/**
	 * Muestra un anuncio aleatorio para usuarios FREE cuando termina el podcast.
	 */
	private void mostrarAnuncioFree() {

		if (controlador.getUsuarioActivo().getTipo() == TipoUsuario.FREE) {

			Anuncio anuncio = controlador.getAnuncioAleatorio();

			if (anuncio != null) {

				VentanaAnuncio ventana = new VentanaAnuncio(anuncio);

				ventana.setVisible(true);
			}
		}
	}

	/**
	 * Convierte segundos a formato minutos:segundos.
	 *
	 * @param segundos cantidad total de segundos
	 * @return texto con formato m:ss
	 */
	private String formatearTiempo(int segundos) {
		int minutos = segundos / 60;
		int seg = segundos % 60;
		return minutos + ":" + String.format("%02d", seg);
	}

	public ArrayList<Podcast> getPodcasts() {
		return podcasts;
	}

	public void setPodcasts(ArrayList<Podcast> podcasts) {
		this.podcasts = podcasts;
	}

	public int getPosicionActual() {
		return posicionActual;
	}

	public void setPosicionActual(int posicionActual) {
		this.posicionActual = posicionActual;
	}

	public Podcaster getPodcaster() {
		return podcaster;
	}

	public void setPodcaster(Podcaster podcaster) {
		this.podcaster = podcaster;
	}

	public Controlador getControlador() {
		return controlador;
	}

	public void setControlador(Controlador controlador) {
		this.controlador = controlador;
	}
}
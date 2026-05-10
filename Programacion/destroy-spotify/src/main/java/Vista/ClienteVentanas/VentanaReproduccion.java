package Vista.ClienteVentanas;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import Controlador.Controlador;
import Modelo.POO.Anuncio;
import Modelo.POO.Cancion;
import Modelo.POO.Playlist;
import Modelo.POO.enums.TipoUsuario;
import javazoom.jl.player.Player;

import javax.swing.JTextArea;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.FileWriter;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.Timer;

public class VentanaReproduccion extends JFrame {
	private Controlador controlador;
	private Cancion cancionSeleccionada;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private int segundosActuales = 0;
	private int duracionTotal = 234; // 3:54
	private int contadorSalto = 0;
	private static final int TIEMPO_ENTRE_SALTOS_FREE = 600; // 10 munutos
	private Timer timer;
	private JLabel lblContador;
	private JProgressBar progressBar;
	private boolean isPlaying = false;
	private JLabel lblPlay;
	private ArrayList<Cancion> canciones;
	private int posicionActual;
	private Player player;
	private Thread hiloAudio;
	private boolean reproduccionRegistrada = false;

	/**
	 * Launch the application.
	 */
	public VentanaReproduccion(Controlador controlador, ArrayList<Cancion> canciones, int posicionActual) {
		this.controlador = controlador;
		this.setCanciones(canciones);
		this.setPosicionActual(posicionActual);
		this.cancionSeleccionada = canciones.get(posicionActual);

		if (controlador.getUsuarioActivo().getTipo() == TipoUsuario.FREE) {

			Random random = new Random();

			this.posicionActual = random.nextInt(canciones.size());

			cancionSeleccionada = canciones.get(this.posicionActual);
		}
		if (cancionSeleccionada != null && cancionSeleccionada.getDuracion() > 0) {
			this.duracionTotal = cancionSeleccionada.getDuracion();
		}
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Ventana Reproduccion");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 842, 807);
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

		JLabel LabelTitulo = new JLabel("REPRODUCCIÓN MUSICAL");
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

		// LEFT PANEL
		JPanel panelLeft = new JPanel();
		panelLeft.setBorder(new EmptyBorder(0, 0, 0, 0));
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
			abrirPerfil();
		});
		btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
		btnPerfil.setForeground(new Color(51, 153, 0));
		btnPerfil.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelRight.add(btnPerfil);

		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(0, 0, 0, 0));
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
				exportarCancionAFichero();
			}
		});
		lblFichero.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblFichero.setIcon(new ImageIcon(VentanaReproduccion.class.getResource("/images/icones/exportar.png")));
		lblFichero.setHorizontalAlignment(SwingConstants.LEFT);
		lblFichero.setFont(new Font("Arial", Font.BOLD, 15));
		lblFichero.setForeground(new Color(0, 100, 0));
		panelHeaderCenter.add(lblFichero);

		JLabel lblFavorito = new JLabel("Favorito");
		lblFavorito.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				añadirCancionAFavoritos();
			}
		});
		lblFavorito.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblFavorito.setIcon(new ImageIcon(VentanaReproduccion.class.getResource("/images/icones/favorito.png")));
		lblFavorito.setHorizontalAlignment(SwingConstants.CENTER);
		lblFavorito.setFont(new Font("Arial", Font.BOLD, 15));
		lblFavorito.setForeground(new Color(0, 100, 0));
		panelHeaderCenter.add(lblFavorito);

		JLabel lblAñadir = new JLabel("Añadir a playlist");
		lblAñadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				añadirCancionAPlaylist();
			}
		});
		lblAñadir.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblAñadir.setIcon(new ImageIcon(VentanaReproduccion.class.getResource("/images/icones/añadir.png")));
		lblAñadir.setVerticalAlignment(SwingConstants.TOP);
		lblAñadir.setFont(new Font("Arial", Font.BOLD, 15));
		lblAñadir.setForeground(new Color(0, 100, 0));
		lblAñadir.setHorizontalAlignment(SwingConstants.RIGHT);
		panelHeaderCenter.add(lblAñadir);

		JPanel panelCardsCenter = new JPanel();
		panelCardsCenter.setBorder(new EmptyBorder(20, 20, 20, 20));
		panelCentro.add(panelCardsCenter, BorderLayout.CENTER);
		panelCardsCenter.setLayout(new BoxLayout(panelCardsCenter, BoxLayout.Y_AXIS));

		JPanel panelImage = new JPanel();
		panelImage.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelImage.setBackground(new Color(240, 240, 240));
		panelImage.setPreferredSize(new Dimension(220, 220));
		panelImage.setMaximumSize(new Dimension(220, 220));
		panelImage.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelCardsCenter.add(panelImage);

		JLabel lblImage = new JLabel("");
		if (cancionSeleccionada != null && cancionSeleccionada.getAlbum() != null) {

			String rutaImagen = "/images/albumes/" + cancionSeleccionada.getAlbum().getImagenPortada();

			if (VentanaReproduccion.class.getResource(rutaImagen) != null) {

				ImageIcon icon = new ImageIcon(VentanaReproduccion.class.getResource(rutaImagen));

				Image img = icon.getImage();

				Image imgEscalada = img.getScaledInstance(220, 220, Image.SCALE_SMOOTH);

				lblImage.setIcon(new ImageIcon(imgEscalada));

			} else {

				lblImage.setText("Imagen no disponible");
			}
		}
		lblImage.setPreferredSize(new Dimension(220, 220));
		lblImage.setMaximumSize(new Dimension(220, 220));
		panelImage.add(lblImage);

		// SPACE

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
		panelAnterior.setAlignmentX(Component.LEFT_ALIGNMENT);
		panelAnterior.setPreferredSize(new Dimension(200, 40));
		panelAnterior.setMaximumSize(new Dimension(200, 40));
		panelAnterior.setLayout(new BorderLayout(0, 0));
		panelPlay.add(panelAnterior);

		JLabel lblAnterior = new JLabel("            Anterior");
		lblAnterior.setHorizontalAlignment(SwingConstants.CENTER);
		lblAnterior.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblAnterior.setOpaque(true);
		lblAnterior.setBackground(new Color(240, 240, 240));
		lblAnterior.setIcon(new ImageIcon(VentanaReproduccion.class.getResource("/images/icones/anterior.png")));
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
				irCancionAnterior();
			}
		});
		panelAnterior.add(lblAnterior, BorderLayout.CENTER);

		panelPlay.add(Box.createHorizontalGlue());

		JPanel panelPlayCenter = new JPanel();
		panelPlayCenter.setBorder(new LineBorder(new Color(0, 128, 0)));
		panelPlayCenter.setBackground(new Color(240, 240, 240));
		panelPlayCenter.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelPlayCenter.setPreferredSize(new Dimension(200, 40));
		panelPlayCenter.setMaximumSize(new Dimension(200, 40));
		panelPlay.add(panelPlayCenter);
		panelPlayCenter.setLayout(new GridLayout(0, 1, 0, 0));

		lblPlay = new JLabel("Play");
		lblPlay.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblPlay.setOpaque(true);
		lblPlay.setBackground(new Color(240, 240, 240));
		lblPlay.setIcon(new ImageIcon(VentanaReproduccion.class.getResource("/images/icones/play.png")));
		lblPlay.setHorizontalAlignment(SwingConstants.CENTER);
		lblPlay.setFont(new Font("Arial", Font.BOLD, 15));
		lblPlay.setForeground(new Color(0, 100, 0));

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
				irCancionSiguiente();
			}

		});
		panelSiguiente.setCursor(new Cursor(Cursor.HAND_CURSOR));
		panelSiguiente.setOpaque(true);
		panelSiguiente.setBorder(new LineBorder(new Color(0, 100, 0)));
		panelSiguiente.setBackground(new Color(240, 240, 240));
		panelSiguiente.setAlignmentX(Component.RIGHT_ALIGNMENT);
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
		lblSimbolo.setIcon(new ImageIcon(VentanaReproduccion.class.getResource("/images/icones/siguiente.png")));
		panelSiguiente.add(lblSimbolo);

		panelCardsCenter.add(Box.createVerticalStrut(20));

		JPanel panelInformacion = new JPanel();
		panelInformacion.setBorder(new LineBorder(new Color(0, 128, 0)));
		panelInformacion.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelInformacion.setLayout(new GridLayout(0, 1, 0, 0));
		panelCardsCenter.add(panelInformacion);

		cargarInformacionCancion(panelInformacion);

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
		progressBar.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelCardsCenter.add(progressBar);

		timer = new Timer(1000, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				actualizarTiempoCancion();
			}
		});
	}

	/**
	 * Carga la información de la canción seleccionada También controla posibles
	 * valores null para evitar errores de ejecución.
	 *
	 * @param panelInformacion panel donde se añadirá el JTextArea.
	 */
	private void cargarInformacionCancion(JPanel panelInformacion) {

		JTextArea textAreaInformacion = new JTextArea();
		textAreaInformacion.setRows(5);
		textAreaInformacion.setEditable(false);

		String tituloCancion = "";
		String tituloAlbum = "";
		String artista = "";

		if (cancionSeleccionada != null) {

			tituloCancion = cancionSeleccionada.getTitulo();

			if (cancionSeleccionada.getAlbum() != null) {

				tituloAlbum = cancionSeleccionada.getAlbum().getTitulo();

				if (cancionSeleccionada.getAlbum().getArtista() != null) {

					artista = cancionSeleccionada.getAlbum().getArtista().getNombre();
				}
			}
		}

		textAreaInformacion.setText("INFORMACION" + "\nCancion: " + tituloCancion + "\nAlbum: " + tituloAlbum
				+ "\nArtista: " + artista + "\nDuracion: " + formatearTiempo(duracionTotal));

		panelInformacion.add(textAreaInformacion);
	}

	/**
	 * Reproduce el archivo mp3 de la canción seleccionada.
	 */
	private void reproducirMP3() {

		try {

			if (cancionSeleccionada != null && cancionSeleccionada.getArchivoAudio() != null) {

				String ruta = "/audios/canciones/" + cancionSeleccionada.getArchivoAudio();

				InputStream inputStream = VentanaReproduccion.class.getResourceAsStream(ruta);

				if (inputStream != null) {

					player = new Player(inputStream);

					hiloAudio = new Thread(new Runnable() {
						@Override
						public void run() {
							try {
								player.play();
							} catch (Exception e) {
								System.out.println("Error reproduciendo audio: " + e.getMessage());
							}
						}
					});

					hiloAudio.start();

				} else {

					System.out.println("Audio no encontrado: " + ruta);
				}
			}

		} catch (Exception e) {

			System.out.println("Error MP3: " + e.getMessage());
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

			System.out.println("Error parando audio: " + e.getMessage());
		}
	}

	/**
	 * Vuelve a la ventana anterior de la canción. Si la canción pertenece a un
	 * álbum, abre la ventana del álbum. Si no tiene álbum, vuelve al menú
	 * principal.
	 */
	private void volverAtras() {

		if (cancionSeleccionada != null && cancionSeleccionada.getAlbum() != null) {

			new VentanaAlbum(controlador, cancionSeleccionada.getAlbum()).setVisible(true);

		} else {

			new VentanaMenu(controlador).setVisible(true);
		}

		pararMP3();

		dispose();
	}

	/**
	 * Abre la ventana de perfil del usuario activo.
	 */
	private void abrirPerfil() {

		new VentanaPerfil(controlador).setVisible(true);

		pararMP3();

		dispose();
	}

	/**
	 * Exporta la información de la canción seleccionada a un fichero de texto.
	 */
	private void exportarCancionAFichero() {

		try {

			FileWriter fw = new FileWriter("Fichero/" + cancionSeleccionada.getTitulo() + ".txt");

			fw.write("CANCION\n");
			fw.write("-------------------\n");
			fw.write("Titulo: " + cancionSeleccionada.getTitulo() + "\n");

			if (cancionSeleccionada.getAlbum() != null) {

				fw.write("Album: " + cancionSeleccionada.getAlbum().getTitulo() + "\n");

				if (cancionSeleccionada.getAlbum().getArtista() != null) {

					fw.write("Artista: " + cancionSeleccionada.getAlbum().getArtista().getNombre() + "\n");
				}
			}

			fw.write("Duracion: " + formatearTiempo(duracionTotal));

			fw.close();

			JOptionPane.showMessageDialog(null, "Fichero exportado correctamente");

		} catch (Exception ex) {

			JOptionPane.showMessageDialog(null, "Error exportando fichero");
		}
	}

	/**
	 * Añade la canción seleccionada a favoritos del usuario activo.
	 */
	private void añadirCancionAFavoritos() {

		if (controlador.getUsuarioActivo() != null && cancionSeleccionada != null) {

			int idUsuario = controlador.getUsuarioActivo().getIdUsuario();
			int idCancion = cancionSeleccionada.getIdAudio();

			boolean ok = controlador.marcarFavorito(idUsuario, idCancion);

			if (ok) {

				JOptionPane.showMessageDialog(null, "Canción añadida a favoritos");

			} else {

				JOptionPane.showMessageDialog(null, "No se pudo añadir a favoritos");
			}

		} else {

			JOptionPane.showMessageDialog(null, "No hay usuario o canción seleccionada");
		}
	}

	/**
	 * Muestra las playlists del usuario activo en un JComboBox y añade la canción
	 * seleccionada a la playlist elegida.
	 */
	private void añadirCancionAPlaylist() {

		if (controlador.getUsuarioActivo() != null && cancionSeleccionada != null) {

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
						int idCancion = cancionSeleccionada.getIdAudio();

						boolean ok = controlador.añadirCancionPlaylist(idUsuario, nombrePlaylist, idCancion);

						if (ok) {

							JOptionPane.showMessageDialog(null, "Canción añadida a playlist");

						} else {

							JOptionPane.showMessageDialog(null, "Esta canción ya está añadida en esta playlist",
									"Playlist", JOptionPane.WARNING_MESSAGE);
						}
					}
				}
			}

		} else {

			JOptionPane.showMessageDialog(null, "No hay usuario o canción seleccionada");
		}
	}

	/**
	 * Abre la canción anterior si existe.
	 */
	private void irCancionAnterior() {

		if (posicionActual > 0) {

			pararMP3();

			new VentanaReproduccion(controlador, canciones, posicionActual - 1).setVisible(true);

			dispose();
		}
	}

	/**
	 * Abre la canción siguiente si existe. Si el usuario es FREE, solo puede saltar
	 * cada 10 minutos.
	 */
	private void irCancionSiguiente() {

		boolean puedeSaltar = true;

		if (controlador.getUsuarioActivo().getTipo() == TipoUsuario.FREE) {

			if (contadorSalto < TIEMPO_ENTRE_SALTOS_FREE) {

				puedeSaltar = false;

				JOptionPane.showMessageDialog(null,
						"Usuario FREE: tienes que esperar 10 minutos para saltar otra canción");
			}
		}

		if (puedeSaltar && posicionActual < canciones.size() - 1) {
			
			contadorSalto = 0;
			
			pararMP3();

			new VentanaReproduccion(controlador, canciones, posicionActual + 1).setVisible(true);

			dispose();
		}
	}

	/**
	 * Controla el Play y Pause de la canción. También registra la reproducción una
	 * sola vez.
	 */
	private void controlarPlayPause() {

		if (!isPlaying) {

			isPlaying = true;

			lblPlay.setText("Pause");

			lblPlay.setIcon(new ImageIcon(VentanaReproduccion.class.getResource("/images/icones/pause.png")));

			if (!reproduccionRegistrada) {

				controlador.registrarReproduccion(cancionSeleccionada.getIdAudio());

				reproduccionRegistrada = true;
			}

			reproducirMP3();

			timer.start();

		} else {

			isPlaying = false;

			lblPlay.setText("Play");

			lblPlay.setIcon(new ImageIcon(VentanaReproduccion.class.getResource("/images/icones/play.png")));

			pararMP3();

			timer.stop();
		}
	}

	/**
	 * Actualiza el contador y la barra de progreso de la canción.
	 */
	private void actualizarTiempoCancion() {

		segundosActuales++;
		contadorSalto++;

		lblContador.setText(formatearTiempo(segundosActuales) + " / " + formatearTiempo(duracionTotal));

		progressBar.setValue(segundosActuales);

		if (segundosActuales >= duracionTotal) {

			timer.stop();

			pararMP3();

			isPlaying = false;

			mostrarAnuncioFree();

			lblPlay.setText("Play");

			lblPlay.setIcon(new ImageIcon(VentanaReproduccion.class.getResource("/images/icones/play.png")));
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

	/**
	 * Muestra un anuncio aleatorio para usuarios FREE.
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

	public Controlador getControlador() {
		return controlador;
	}

	public void setControlador(Controlador controlador) {
		this.controlador = controlador;
	}

	public Cancion getCancionSeleccionada() {
		return cancionSeleccionada;
	}

	public void setCancionSeleccionada(Cancion cancionSeleccionada) {
		this.cancionSeleccionada = cancionSeleccionada;
	}

	public ArrayList<Cancion> getCanciones() {
		return canciones;
	}

	public void setCanciones(ArrayList<Cancion> canciones) {
		this.canciones = canciones;
	}

	public int getPosicionActual() {
		return posicionActual;
	}

	public void setPosicionActual(int posicionActual) {
		this.posicionActual = posicionActual;
	}

}

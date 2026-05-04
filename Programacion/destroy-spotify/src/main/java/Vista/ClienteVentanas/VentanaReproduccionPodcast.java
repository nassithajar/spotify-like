package Vista.ClienteVentanas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.JTextArea;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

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

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaReproduccionPodcast frame = new VentanaReproduccionPodcast();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public VentanaReproduccionPodcast() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(
				VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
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

		JPanel panelLeft = new JPanel();
		panelLeft.setOpaque(false);
		panelLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
		panelFooter.add(panelLeft, BorderLayout.WEST);

		JButton btnAtras = new JButton("Atras");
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
		lblFichero.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblFichero.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/exportar.png")));
		lblFichero.setHorizontalAlignment(SwingConstants.LEFT);
		lblFichero.setFont(new Font("Arial", Font.BOLD, 15));
		lblFichero.setForeground(new Color(0, 100, 0));
		panelHeaderCenter.add(lblFichero);

		JLabel lblFavorito = new JLabel("Favorito");
		lblFavorito.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblFavorito.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/favorito.png")));
		lblFavorito.setHorizontalAlignment(SwingConstants.CENTER);
		lblFavorito.setFont(new Font("Arial", Font.BOLD, 15));
		lblFavorito.setForeground(new Color(0, 100, 0));
		panelHeaderCenter.add(lblFavorito);

		JLabel lblAñadir = new JLabel("Añadir a playlist");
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
		panelImage.setBorder(new LineBorder(new Color(0, 128, 0)));
		panelImage.setBackground(new Color(240, 240, 240));
		panelImage.setPreferredSize(new Dimension(500, 300));
		panelImage.setMaximumSize(new Dimension(500, 300));
		panelImage.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelCardsCenter.add(panelImage);

		JLabel lblImage = new JLabel("");
		lblImage.setPreferredSize(new Dimension(500, 300));
		lblImage.setMaximumSize(new Dimension(500, 300));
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

		JLabel lblAnterior = new JLabel("Anterior");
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
		textAreaInformacion.setText("INFORMACION"
				+ " \nPodcast:"
				+ " \nPodcaster:"
				+ " \nDescripcion:"
				+ " \nDuracion: 3:54");
		panelInformacion.add(textAreaInformacion);

		panelCardsCenter.add(Box.createVerticalStrut(10));

		lblContador = new JLabel("0:00 / 3:54");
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
				String velocidad = comboVelocidad.getSelectedItem().toString();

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
					isPlaying = false;
					lblPlay.setText("Play");
					lblPlay.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/play.png")));
				}
			}
		});

		lblPlay.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (!isPlaying) {
					isPlaying = true;
					lblPlay.setText("Pause");
					lblPlay.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/pause.png")));
					timer.start();
				} else {
					isPlaying = false;
					lblPlay.setText("Play");
					lblPlay.setIcon(new ImageIcon(VentanaReproduccionPodcast.class.getResource("/images/icones/play.png")));
					timer.stop();
				}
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

	private String formatearTiempo(int segundos) {
		int minutos = segundos / 60;
		int seg = segundos % 60;
		return minutos + ":" + String.format("%02d", seg);
	}
}
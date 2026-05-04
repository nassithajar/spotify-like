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
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.BoxLayout;
import java.awt.GridLayout;
import javax.swing.border.LineBorder;
import javax.swing.JTextArea;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.Timer;

public class VentanaReproducción extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private int segundosActuales = 0;
	private int duracionTotal = 234; // 3:54
	private Timer timer;
	private JLabel lblContador;
	private JProgressBar progressBar;
	private boolean isPlaying = false;
	private JLabel lblPlay;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaReproducción frame = new VentanaReproducción();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public VentanaReproducción() {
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

		// LEFT PANEL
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

		// RIGHT PANEL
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
		panelCentro.setBorder(new EmptyBorder(0, 0, 0, 0));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

		JPanel panelHeaderCenter = new JPanel();
		panelHeaderCenter.setLayout(new GridLayout(1, 3, 5, 5));
		panelHeaderCenter.setBorder(new EmptyBorder(10, 20, 10, 20));

		panelCentro.add(panelHeaderCenter, BorderLayout.NORTH);

		JLabel lblFichero = new JLabel("Exportar a Fichero");
		lblFichero.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblFichero.setIcon(new ImageIcon(VentanaReproducción.class.getResource("/images/icones/exportar.png")));
		lblFichero.setHorizontalAlignment(SwingConstants.LEFT);
		lblFichero.setFont(new Font("Arial", Font.BOLD, 15));
		lblFichero.setForeground(new Color(0, 100, 0));
		panelHeaderCenter.add(lblFichero);

		JLabel lblFavorito = new JLabel("Favorito");
		lblFavorito.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblFavorito.setIcon(new ImageIcon(VentanaReproducción.class.getResource("/images/icones/favorito.png")));
		lblFavorito.setHorizontalAlignment(SwingConstants.CENTER);
		lblFavorito.setFont(new Font("Arial", Font.BOLD, 15));
		lblFavorito.setForeground(new Color(0, 100, 0));
		panelHeaderCenter.add(lblFavorito);

		JLabel lblAñadir = new JLabel("Añadir a playlist");
		lblAñadir.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblAñadir.setIcon(new ImageIcon(VentanaReproducción.class.getResource("/images/icones/añadir.png")));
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
		lblAnterior.setIcon(new ImageIcon(VentanaReproducción.class.getResource("/images/icones/anterior.png")));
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
		panelPlayCenter.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelPlayCenter.setPreferredSize(new Dimension(200, 40));
		panelPlayCenter.setMaximumSize(new Dimension(200, 40));
		panelPlay.add(panelPlayCenter);
		panelPlayCenter.setLayout(new GridLayout(0, 1, 0, 0));

		 lblPlay = new JLabel("Play");
		lblPlay.setCursor(new Cursor(Cursor.HAND_CURSOR));
		lblPlay.setOpaque(true);
		lblPlay.setBackground(new Color(240, 240, 240));
		lblPlay.setIcon(new ImageIcon(VentanaReproducción.class.getResource("/images/icones/play.png")));
		lblPlay.setHorizontalAlignment(SwingConstants.CENTER);
		lblPlay.setFont(new Font("Arial", Font.BOLD, 15));
		lblPlay.setForeground(new Color(0, 100, 0));

		lblPlay.addMouseListener(new MouseAdapter() {

		    @Override
		    public void mouseClicked(MouseEvent e) {
		        if (!isPlaying) {
		            isPlaying = true;
		            lblPlay.setText("Pause");
		            lblPlay.setIcon(new ImageIcon(VentanaReproducción.class.getResource("/images/icones/pause.png")));
		            timer.start();
		        } else {
		            isPlaying = false;
		            lblPlay.setText("Play");
		            lblPlay.setIcon(new ImageIcon(VentanaReproducción.class.getResource("/images/icones/play.png")));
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
		lblSimbolo.setIcon(new ImageIcon(VentanaReproducción.class.getResource("/images/icones/siguiente.png")));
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
		textAreaInformacion.setText("INFORMACION" + " \nCancion:" + " \nAlbum:" + " \nArtista:" + " \nDuracion:");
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
		progressBar.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelCardsCenter.add(progressBar);

		timer = new Timer(1000, new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        segundosActuales++;

		        lblContador.setText(formatearTiempo(segundosActuales) + " / " + formatearTiempo(duracionTotal));
		        progressBar.setValue(segundosActuales);

		        if (segundosActuales >= duracionTotal) {
		            timer.stop();
		            isPlaying = false;
		            lblPlay.setText("Play");
		            lblPlay.setIcon(new ImageIcon(VentanaReproducción.class.getResource("/images/icones/play.png")));
		        }
		    }
		});
		
	}
	private String formatearTiempo(int segundos) {
	    int minutos = segundos / 60;
	    int seg = segundos % 60;
	    return minutos + ":" + String.format("%02d", seg);
	}

}

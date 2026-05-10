package Vista.ClienteVentanas;

import java.awt.EventQueue;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.ImageIcon;
import java.awt.GridLayout;
import javax.swing.JButton;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class VentanaMenuEstadisticas extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaMenuEstadisticas frame = new VentanaMenuEstadisticas();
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
	public VentanaMenuEstadisticas() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaMenuEstadisticas.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Menu Principal");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 612, 581);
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

		JLabel LabelTitulo = new JLabel("MENU ESTADISTICAS");
		LabelTitulo.setForeground(new Color(240, 248, 255));
		LabelTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		LabelTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		LabelTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(LabelTitulo);

		JLabel LabeliconMusic = new JLabel("");
		LabeliconMusic.setIcon(new ImageIcon(VentanaMenuEstadisticas.class.getResource("/images/icones/music.png")));
		LabeliconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		LabeliconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(LabeliconMusic, BorderLayout.WEST);

		JLabel LabeliconUser = new JLabel("Hajar");
		LabeliconUser.setIcon(new ImageIcon(VentanaMenuEstadisticas.class.getResource("/images/icones/profil.png")));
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
		btnAtras.setIcon(new ImageIcon(VentanaMenuEstadisticas.class.getResource("/images/icones/iconAtras (1).png")));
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
		btnPerfil.setIcon(new ImageIcon(VentanaMenuEstadisticas.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelRight.add(btnPerfil);
		
		
		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

		JPanel panelCards = new JPanel();
		panelCards.setBackground(new Color(240, 240, 240));
		panelCentro.add(panelCards, BorderLayout.CENTER);
		panelCards.setLayout(new GridLayout(4, 1, 20, 20));
		panelCards.setBorder(BorderFactory.createEmptyBorder(40, 120, 40, 120));

		// Gestores
		JPanel panelMusica = new JPanel();
		panelMusica.setCursor(new Cursor(Cursor.HAND_CURSOR));
		panelMusica.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				new VentanaEstadísticas("Top Gestores").setVisible(true);
				dispose();
			}
		});
		panelMusica.setBackground(new Color(245, 255, 250));
		panelCards.add(panelMusica);
		panelMusica.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelMusica.setLayout(new BorderLayout(0, 0));

		JLabel lbliconMusic = new JLabel("");
		lbliconMusic.setIcon(new ImageIcon(VentanaMenuEstadisticas.class.getResource("/images/icones/iconoMusic.png")));
		panelMusica.add(lbliconMusic, BorderLayout.WEST);

		JLabel lblTextMusic = new JLabel("Top Gestores");
		lblTextMusic.setBackground(new Color(240, 255, 240));
		lblTextMusic.setForeground(new Color(51, 153, 102));
		lblTextMusic.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextMusic.setHorizontalAlignment(SwingConstants.CENTER);
		panelMusica.add(lblTextMusic, BorderLayout.CENTER);

		JLabel lblarrow1 = new JLabel(">");
		lblarrow1.setForeground(new Color(51, 153, 51));
		lblarrow1.setFont(new Font("Arial", Font.BOLD, 18));
		panelMusica.add(lblarrow1, BorderLayout.EAST);

		// Podcast
		JPanel panelPodcast = new JPanel();
		panelPodcast.setCursor(new Cursor(Cursor.HAND_CURSOR));
		panelPodcast.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				new VentanaEstadísticas("Top Podcast").setVisible(true);
				dispose();
			}
		});
		panelPodcast.setBackground(new Color(245, 255, 250));
		panelPodcast.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelCards.add(panelPodcast);
		panelPodcast.setLayout(new BorderLayout(0, 0));

		JLabel lblIconPodcast = new JLabel("");
		lblIconPodcast.setIcon(new ImageIcon(VentanaMenuEstadisticas.class.getResource("/images/icones/iconoPodcast.png")));
		panelPodcast.add(lblIconPodcast, BorderLayout.WEST);

		JLabel lblTextPoscast = new JLabel("Top Podcast");
		lblTextPoscast.setForeground(new Color(51, 153, 102));
		lblTextPoscast.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextPoscast.setHorizontalAlignment(SwingConstants.CENTER);
		panelPodcast.add(lblTextPoscast, BorderLayout.CENTER);

		JLabel lblarrow2 = new JLabel(">");
		lblarrow2.setForeground(new Color(51, 153, 51));
		lblarrow2.setFont(new Font("Arial", Font.BOLD, 18));
		panelPodcast.add(lblarrow2, BorderLayout.EAST);

		// Escuchados
		JPanel panelEscuchado= new JPanel();
		panelEscuchado.setCursor(new Cursor(Cursor.HAND_CURSOR));
		panelEscuchado.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				new VentanaEstadísticas("Top Escuchados").setVisible(true);
				dispose();
			}
		});
		panelEscuchado.setBackground(new Color(245, 255, 250));
		panelEscuchado.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelEscuchado.setLayout(new BorderLayout(0, 0));
		panelCards.add(panelEscuchado);

		JLabel lblTopEscuchado = new JLabel();
		lblTopEscuchado.setIcon(new ImageIcon(VentanaMenuEstadisticas.class.getResource("/images/icones/TopPodcast.png")));
		panelEscuchado.add(lblTopEscuchado, BorderLayout.WEST);

		JLabel lblEscuchados = new JLabel("Top Escuchados");
		lblEscuchados.setForeground(new Color(51, 153, 102));
		lblEscuchados.setFont(new Font("Arial", Font.BOLD, 16));
		lblEscuchados.setHorizontalAlignment(SwingConstants.CENTER);
		panelEscuchado.add(lblEscuchados, BorderLayout.CENTER);
		
		JLabel lblarrow3 = new JLabel(">");
		lblarrow3.setForeground(new Color(51, 153, 51));
		lblarrow3.setFont(new Font("Arial", Font.BOLD, 18));
		panelEscuchado.add(lblarrow3, BorderLayout.EAST);
		
		//Playlist
		JPanel panelPlaylist = new JPanel();
		panelPlaylist.setCursor(new Cursor(Cursor.HAND_CURSOR));
		panelPlaylist.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				new VentanaEstadísticas("Top Playlist").setVisible(true);
				dispose();
			}
		});
		panelPlaylist.setBackground(new Color(245, 255, 250));
		panelPlaylist.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelCards.add(panelPlaylist);
		panelPlaylist.setLayout(new BorderLayout(0, 0));

		JLabel lblIconePlaylist = new JLabel();
		lblIconePlaylist.setIcon(new ImageIcon(VentanaMenuEstadisticas.class.getResource("/images/icones/iconoPlaylist.png")));
		panelPlaylist.add(lblIconePlaylist, BorderLayout.WEST);

		JLabel lblTextPlaylist = new JLabel("Top Playlist");
		lblTextPlaylist.setForeground(new Color(51, 153, 102));
		lblTextPlaylist.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextPlaylist.setHorizontalAlignment(SwingConstants.CENTER);
		panelPlaylist.add(lblTextPlaylist, BorderLayout.CENTER);

		JLabel lblarrow4 = new JLabel(">");
		lblarrow4.setForeground(new Color(51, 153, 51));
		lblarrow4.setFont(new Font("Arial", Font.BOLD, 18));
		panelPlaylist.add(lblarrow4, BorderLayout.EAST);

		
	}

}

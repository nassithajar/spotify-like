package Vista.AdminVentanas;

import java.awt.EventQueue;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import Vista.ClienteVentanas.VentanaMenu;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.ImageIcon;
import java.awt.GridLayout;
import javax.swing.JButton;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaGestionMusica extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaGestionMusica frame = new VentanaGestionMusica();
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
	public VentanaGestionMusica() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaGestionMusica.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Gestion de Musica");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 612, 505);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

// CABESERA --------------------------------------------------------
		JPanel panelHeader = new JPanel();
		panelHeader.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel LabelTitulo = new JLabel("GESTION DE MUSICA");
		LabelTitulo.setForeground(new Color(240, 248, 255));
		LabelTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		LabelTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		LabelTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(LabelTitulo);

		JLabel LabeliconMusic = new JLabel("");
		LabeliconMusic.setIcon(new ImageIcon(VentanaGestionMusica.class.getResource("/images/icones/music.png")));
		LabeliconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		LabeliconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(LabeliconMusic, BorderLayout.WEST);

		JLabel LabeliconUser = new JLabel("Admin");
		LabeliconUser.setIcon(new ImageIcon(VentanaGestionMusica.class.getResource("/images/icones/profil.png")));
		LabeliconUser.setHorizontalAlignment(SwingConstants.CENTER);
		LabeliconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(LabeliconUser, BorderLayout.EAST);

// FOOTER ------------------------------------------------------------------------------------------
		JPanel panelFooter = new JPanel();
		panelFooter.setBackground(new Color(153, 204, 153));
		panelFooter.setPreferredSize(new Dimension(0, 70));
		panelFooter.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
		panelFooter.setLayout(new BorderLayout(0, 0));
		contentPane.add(panelFooter, BorderLayout.SOUTH);

		// Atras
		JPanel panelLeft = new JPanel();
		panelLeft.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelLeft.setOpaque(false);
		panelLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
		panelFooter.add(panelLeft, BorderLayout.WEST);

		JButton btnAtras = new JButton("Atras");
		btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
		btnAtras.setForeground(new Color(51, 153, 0));
		btnAtras.setIcon(new ImageIcon(VentanaGestionMusica.class.getResource("/images/icones/iconAtras (1).png")));
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelLeft.add(btnAtras);

		// Perfil
		JPanel panelFooterRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
		panelFooterRight.setOpaque(false);
		panelFooter.add(panelFooterRight, BorderLayout.EAST);

		JButton btnPerfil = new JButton("Perfil");
		btnPerfil.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {}
		});
		btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
		btnPerfil.setForeground(new Color(51, 153, 0));
		btnPerfil.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelFooterRight.add(btnPerfil);

// CENTER -----------------------------------------------------------------------
		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

		JPanel panelCards = new JPanel();
		panelCards.setBackground(new Color(240, 240, 240));
		panelCentro.add(panelCards, BorderLayout.CENTER);
		panelCards.setLayout(new GridLayout(3, 1, 20, 20));
		panelCards.setBorder(BorderFactory.createEmptyBorder(40, 120, 40, 120));

		// CRUD Musico
		JPanel panelMusico = new JPanel();
		panelMusico.setBackground(new Color(245, 255, 250));
		panelCards.add(panelMusico);
		panelMusico.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelMusico.setLayout(new BorderLayout(0, 0));

		JLabel lbliconMusico = new JLabel("");
		lbliconMusico.setIcon(new ImageIcon(VentanaGestionMusica.class.getResource("/images/icones/iconoMusic.png")));
		panelMusico.add(lbliconMusico, BorderLayout.WEST);

		JLabel lblTextMusico = new JLabel("Gestionar musicos");
		lblTextMusico.setBackground(new Color(240, 255, 240));
		lblTextMusico.setForeground(new Color(51, 153, 102));
		lblTextMusico.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextMusico.setHorizontalAlignment(SwingConstants.CENTER);
		panelMusico.add(lblTextMusico, BorderLayout.CENTER);

		JLabel lblarrow1 = new JLabel(">");
		lblarrow1.setForeground(new Color(51, 153, 51));
		lblarrow1.setFont(new Font("Arial", Font.BOLD, 18));
		panelMusico.add(lblarrow1, BorderLayout.EAST);

		// CRUD Album
		JPanel panelAlbum = new JPanel();
		panelAlbum.setBackground(new Color(245, 255, 250));
		panelAlbum.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelCards.add(panelAlbum);
		panelAlbum.setLayout(new BorderLayout(0, 0));

		JLabel lblIconAlbum = new JLabel("");
		lblIconAlbum.setIcon(new ImageIcon(VentanaGestionMusica.class.getResource("/images/icones/iconoPlaylist.png")));
		panelAlbum.add(lblIconAlbum, BorderLayout.WEST);

		JLabel lblTextAlbum = new JLabel("Gestionar albumes");
		lblTextAlbum.setForeground(new Color(51, 153, 102));
		lblTextAlbum.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextAlbum.setHorizontalAlignment(SwingConstants.CENTER);
		panelAlbum.add(lblTextAlbum, BorderLayout.CENTER);

		JLabel lblarrow2 = new JLabel(">");
		lblarrow2.setForeground(new Color(51, 153, 51));
		lblarrow2.setFont(new Font("Arial", Font.BOLD, 18));
		panelAlbum.add(lblarrow2, BorderLayout.EAST);

		// CRUD Cancion
		JPanel panelCancion = new JPanel();
		panelCancion.setBackground(new Color(245, 255, 250));
		panelCancion.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelCards.add(panelCancion);
		panelCancion.setLayout(new BorderLayout(0, 0));

		JLabel lblIconeCancion = new JLabel();
		lblIconeCancion.setIcon(new ImageIcon(VentanaGestionMusica.class.getResource("/images/icones/music.png")));
		panelCancion.add(lblIconeCancion, BorderLayout.WEST);

		JLabel lblTextCancion = new JLabel("Gestionar canciones");
		lblTextCancion.setForeground(new Color(51, 153, 102));
		lblTextCancion.setFont(new Font("Arial", Font.BOLD, 16));
		lblTextCancion.setHorizontalAlignment(SwingConstants.CENTER);
		panelCancion.add(lblTextCancion, BorderLayout.CENTER);

		JLabel lblarrow3 = new JLabel(">");
		lblarrow3.setForeground(new Color(51, 153, 51));
		lblarrow3.setFont(new Font("Arial", Font.BOLD, 18));
		panelCancion.add(lblarrow3, BorderLayout.EAST);

	}

}

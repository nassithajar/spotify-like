package Vista.AdminVentanas;

import java.awt.EventQueue;
import java.awt.Cursor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import Vista.ClienteVentanas.VentanaMenu;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Toolkit;

/**
 * Ventana de gestion de Podcast del Area de administracion.
 * Permite navegar al CRUD de Podcasters y al CRUD de Podcasts.
 */
public class VentanaGestionPodcast extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaGestionPodcast frame = new VentanaGestionPodcast();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public VentanaGestionPodcast() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));

		try {
			setIconImage(Toolkit.getDefaultToolkit().getImage(
				VentanaGestionPodcast.class.getResource("/images/icones/iconoMusic.png")));
		} catch (Exception e) {}

		setTitle("Gestion de Podcast");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 612, 505);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

// CABESERA ---------------------------------------------------------------------
		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel lblTitulo = new JLabel("GESTION DE PODCAST");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo, BorderLayout.CENTER);

		JLabel lblIconMusic = new JLabel("");
		try {
			lblIconMusic.setIcon(new ImageIcon(
				VentanaGestionPodcast.class.getResource("/images/icones/music.png")));
		} catch (Exception e) {}
		lblIconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		JLabel lblIconUser = new JLabel("Admin");
		try {
			lblIconUser.setIcon(new ImageIcon(
				VentanaGestionPodcast.class.getResource("/images/icones/profil.png")));
		} catch (Exception e) {}
		lblIconUser.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconUser, BorderLayout.EAST);

//  FOOTER--------------------------------------------------------------------------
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
		try {
			btnAtras.setIcon(new ImageIcon(
				VentanaGestionPodcast.class.getResource("/images/icones/iconAtras (1).png")));
		} catch (Exception e) {}
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelLeft.add(btnAtras);

		JPanel panelRight = new JPanel();
		panelRight.setOpaque(false);
		panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));
		panelFooter.add(panelRight, BorderLayout.EAST);
		try {
		} catch (Exception e) {}
		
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

// CENTRO ------------------------------------------------------------------------------------
		JPanel panelCentro = new JPanel();
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

		JPanel panelCards = new JPanel();
		panelCards.setBackground(new Color(240, 240, 240));
		panelCentro.add(panelCards, BorderLayout.CENTER);
		panelCards.setLayout(new GridLayout(2, 1, 20, 20));
		panelCards.setBorder(BorderFactory.createEmptyBorder(60, 120, 60, 120));

		JPanel panelPodcasters = crearTarjeta(
			"/images/icones/iconoPodcast.png", "Gestionar podcasters");
		panelCards.add(panelPodcasters);

		JPanel panelPodcasts = crearTarjeta(
			"/images/icones/music.png", "Gestionar podcasts");
		panelCards.add(panelPodcasts);

// EVENTOS ------------------------------------------------------------------------------
		btnAtras.addActionListener(e -> dispose());

		panelPodcasters.addMouseListener(new MouseAdapter() {
			@Override public void mouseClicked(MouseEvent e) {
				new VentanaCRUDPodcaster().setVisible(true);
			}
			@Override public void mouseEntered(MouseEvent e) {
				panelPodcasters.setBackground(new Color(220, 245, 220));
			}
			@Override public void mouseExited(MouseEvent e) {
				panelPodcasters.setBackground(new Color(245, 255, 250));
			}
		});

		panelPodcasts.addMouseListener(new MouseAdapter() {
			@Override public void mouseClicked(MouseEvent e) {
				new VentanaCRUDPodcast().setVisible(true);
			}
			@Override public void mouseEntered(MouseEvent e) {
				panelPodcasts.setBackground(new Color(220, 245, 220));
			}
			@Override public void mouseExited(MouseEvent e) {
				panelPodcasts.setBackground(new Color(245, 255, 250));
			}
		});
	}

	/**
	 * Crea una tarjeta clickable con icono, texto y flecha.
	 * @param rutaIcono ruta al recurso de imagen
	 * @param texto     texto descriptivo de la tarjeta
	 * @return JPanel configurado como tarjeta de navegación
	 */
	private JPanel crearTarjeta(String rutaIcono, String texto) {
		JPanel panel = new JPanel(new BorderLayout(0, 0));
		panel.setBackground(new Color(245, 255, 250));
		panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panel.setCursor(new Cursor(Cursor.HAND_CURSOR));

		JLabel lblIcono = new JLabel("");
		try {
			lblIcono.setIcon(new ImageIcon(
				VentanaGestionPodcast.class.getResource(rutaIcono)));
		} catch (Exception e) {}
		panel.add(lblIcono, BorderLayout.WEST);

		JLabel lblTexto = new JLabel(texto);
		lblTexto.setForeground(new Color(51, 153, 102));
		lblTexto.setFont(new Font("Arial", Font.BOLD, 16));
		lblTexto.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(lblTexto, BorderLayout.CENTER);

		JLabel lblFlecha = new JLabel(">");
		lblFlecha.setForeground(new Color(51, 153, 51));
		lblFlecha.setFont(new Font("Arial", Font.BOLD, 18));
		panel.add(lblFlecha, BorderLayout.EAST);

		return panel;
	}
}

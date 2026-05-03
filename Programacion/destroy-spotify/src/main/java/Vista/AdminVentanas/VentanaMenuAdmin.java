package Vista.AdminVentanas;

import java.awt.EventQueue;
import java.awt.Cursor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import Controlador.Controlador;
import Vista.ClienteVentanas.VentanaMenu;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Toolkit;

public class VentanaMenuAdmin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaMenuAdmin frame = new VentanaMenuAdmin();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/** Constructor con Controlador (usado desde VentanaLogin). */
	public VentanaMenuAdmin(Controlador controlador) {
		this();
		// TODO: usar el controlador para cargar datos del admin y conectar botones
	}

	public VentanaMenuAdmin() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));

		try {
			setIconImage(Toolkit.getDefaultToolkit().getImage(
				VentanaMenuAdmin.class.getResource("/images/icones/iconoMusic.png")));
		} catch (Exception e) {
			System.out.println("Icono no encontrado");
		}

		setTitle("Menu Administrador");
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 612, 505);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

// CABESERA -----------------------------------------------------------------
		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel lblTitulo = new JLabel("MENU ADMINISTRADOR");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		
		panelHeader.add(lblTitulo, BorderLayout.CENTER);

		JLabel lblIconMusic = new JLabel("");
		try {
			lblIconMusic.setIcon(new ImageIcon(
				VentanaMenuAdmin.class.getResource("/images/icones/music.png")));
		} catch (Exception e) {}
		lblIconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		JLabel lblIconUser = new JLabel("Admin");
		try {
			lblIconUser.setIcon(new ImageIcon(
				VentanaMenuAdmin.class.getResource("/images/icones/profil.png")));
		} catch (Exception e) {}
		lblIconUser.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconUser, BorderLayout.EAST);

//  FOOTER -------------------------------------------------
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
				VentanaMenuAdmin.class.getResource("/images/icones/iconAtras (1).png")));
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

//  CENTRO ---------------------------------------------------------------------------------------------------------
		JPanel panelCentro = new JPanel();
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

		JPanel panelCards = new JPanel();
		panelCards.setBackground(new Color(240, 240, 240));
		panelCentro.add(panelCards, BorderLayout.CENTER);
		panelCards.setLayout(new GridLayout(3, 1, 20, 20));
		panelCards.setBorder(BorderFactory.createEmptyBorder(40, 120, 40, 120));

		JPanel panelMusica      = crearTarjeta("/images/icones/iconoMusic.png",    "Gestionar musica");
		JPanel panelPodcast     = crearTarjeta("/images/icones/iconoPodcast.png",  "Gestionar podcast");
		JPanel panelEstadisticas= crearTarjeta("/images/icones/iconoPlaylist.png", "Estadisticas");

		panelCards.add(panelMusica);
		panelCards.add(panelPodcast);
		panelCards.add(panelEstadisticas);

//  EVENTOS -------------------------------------------------------------------------------------------------
		btnAtras.addActionListener(e -> dispose());

		
		panelMusica.addMouseListener(new MouseAdapter() {
			@Override public void mouseClicked(MouseEvent e) {
				new VentanaGestionMusica().setVisible(true);
			}
			@Override public void mouseEntered(MouseEvent e) {
				panelMusica.setBackground(new Color(220, 245, 220));
			}
			@Override public void mouseExited(MouseEvent e) {
				panelMusica.setBackground(new Color(245, 255, 250));
			}
		});

		panelPodcast.addMouseListener(new MouseAdapter() {
			@Override public void mouseClicked(MouseEvent e) {
				new VentanaGestionPodcast().setVisible(true);
			}
			@Override public void mouseEntered(MouseEvent e) {
				panelPodcast.setBackground(new Color(220, 245, 220));
			}
			@Override public void mouseExited(MouseEvent e) {
				panelPodcast.setBackground(new Color(245, 255, 250));
			}
		});

		panelEstadisticas.addMouseListener(new MouseAdapter() {
			@Override public void mouseClicked(MouseEvent e) {
				
				System.out.println("Estadisticas - pendiente");
			}
			@Override public void mouseEntered(MouseEvent e) {
				panelEstadisticas.setBackground(new Color(220, 245, 220));
			}
			@Override public void mouseExited(MouseEvent e) {
				panelEstadisticas.setBackground(new Color(245, 255, 250));
			}
		});
	}


	private JPanel crearTarjeta(String rutaIcono, String texto) {
		JPanel panel = new JPanel(new BorderLayout(0, 0));
		panel.setBackground(new Color(245, 255, 250));
		panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panel.setCursor(new Cursor(Cursor.HAND_CURSOR));

		JLabel lblIcono = new JLabel("");
		try {
			lblIcono.setIcon(new ImageIcon(
				VentanaMenuAdmin.class.getResource(rutaIcono)));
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

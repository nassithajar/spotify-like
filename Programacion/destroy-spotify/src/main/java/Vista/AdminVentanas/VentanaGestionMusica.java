package Vista.AdminVentanas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import Vista.ClienteVentanas.VentanaMenu;

import java.awt.*;
import java.awt.event.*;
import Controlador.Controlador;
import Modelo.POO.Usuario;

public class VentanaGestionMusica extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Controlador controlador;

	/**
	 * Constructor con Controlador. Se usa desde VentanaMenuAdmin para que las
	 * ventanas de CRUD compartan el mismo controlador.
	 *
	 * @param controlador compartido
	 */
	public VentanaGestionMusica(Controlador controlador) {
		this();
		this.controlador = controlador;
	}

	/**
	 * Ventana Gestion Musica
	 */
	public VentanaGestionMusica() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit()
				.getImage(VentanaGestionMusica.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Gestion de Musica");

		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		setBounds(100, 100, 612, 505);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

//CABESERA --------------------------------------------------------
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
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
		btnPerfil.setForeground(new Color(51, 153, 0));
		btnPerfil.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelFooterRight.add(btnPerfil);

// CENTERO -----------------------------------------------------------------------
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

//Eventos --------------------------------------------------------------------------------------
		btnAtras.addActionListener(e -> {
			new VentanaMenuAdmin(controlador).setVisible(true);
			dispose();
		});

		btnPerfil.addActionListener(e -> mostrarPerfil());

		/*
		 * Click en cada tarjeta abre el CRUD correspondiente y cierra esta ventana.
		 */
		panelMusico.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent ev) {
				new VentanaCRUDMusico(controlador).setVisible(true);
				dispose();
			}

			@Override
			public void mouseEntered(MouseEvent ev) {
				panelMusico.setBackground(new Color(220, 245, 220));
			}

			@Override
			public void mouseExited(MouseEvent ev) {
				panelMusico.setBackground(new Color(245, 255, 250));
			}
		});

		panelAlbum.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent ev) {
				new VentanaCRUDAlbum(controlador).setVisible(true);
				dispose();
			}

			@Override
			public void mouseEntered(MouseEvent ev) {
				panelAlbum.setBackground(new Color(220, 245, 220));
			}

			@Override
			public void mouseExited(MouseEvent ev) {
				panelAlbum.setBackground(new Color(245, 255, 250));
			}
		});

		panelCancion.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent ev) {
				new VentanaCRUDCancion(controlador).setVisible(true);
				dispose();
			}

			@Override
			public void mouseEntered(MouseEvent ev) {
				panelCancion.setBackground(new Color(220, 245, 220));
			}

			@Override
			public void mouseExited(MouseEvent ev) {
				panelCancion.setBackground(new Color(245, 255, 250));
			}
		});
	}

	/*
	 * mostrar Perfil activo
	 */
	private void mostrarPerfil() {
		String mensaje;
		String titulo = "Perfil de Administrador";
		int tipo = JOptionPane.INFORMATION_MESSAGE;

		if (controlador == null || controlador.getUsuarioActivo() == null) {
			mensaje = "No hay sesion activa";
			titulo = "Error";
			tipo = JOptionPane.ERROR_MESSAGE;
		} else {
			Usuario admin = controlador.getUsuarioActivo();
			mensaje = "Usuario: " + admin.getUsername() + "\n" + "Nombre: " + admin.getNombre() + " "
					+ admin.getApellido() + "\n" + "Idioma: " + admin.getIdioma() + "\n" + "Tipo: ADMINISTRADOR";
		}

		JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
		return;
	}
}

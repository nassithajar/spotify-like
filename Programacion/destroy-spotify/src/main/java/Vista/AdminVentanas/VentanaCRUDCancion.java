package Vista.AdminVentanas;


import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;


public class VentanaCRUDCancion extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JTextField txtId;
	private JTextField txtTitulo;
	private JTextField txtDuracion;
	private JTextField txtImagen;
	private JComboBox<String> cmbAlbum;


	// artistasInvitados es ArrayList<Artista> en el modelo
	private JList<String>            listaArtistasInvitados;
	private DefaultListModel<String> modeloArtistasInvitados;

	private JList<String>            listaCanciones;
	private DefaultListModel<String> modeloCanciones;

	private JButton btnNuevo;
	private JButton btnGuardar;
	private JButton btnEliminar;
	private JButton btnLimpiar;
	private JButton btnAtras;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaCRUDCancion frame = new VentanaCRUDCancion();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public VentanaCRUDCancion() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));

		try {
			setIconImage(Toolkit.getDefaultToolkit().getImage(
				VentanaCRUDCancion.class.getResource("/images/icones/iconoMusic.png")));
		} catch (Exception e) {
			System.out.println("Icono no encontrado");
		}

		setTitle("CRUD Canciones");
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 950, 600);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

// CABESERA --------------------------------------------------------
		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel lblTitulo = new JLabel("GESTION DE CANCIONES");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblTitulo, BorderLayout.CENTER);

		JLabel lblIconMusic = new JLabel("");
		try {
			lblIconMusic.setIcon(new ImageIcon(
				VentanaCRUDCancion.class.getResource("/images/icones/music.png")));
		} catch (Exception e) {}
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		JLabel lblIconUser = new JLabel("Admin");
		try {
			lblIconUser.setIcon(new ImageIcon(
				VentanaCRUDCancion.class.getResource("/images/icones/profil.png")));
		} catch (Exception e) {}
		lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconUser, BorderLayout.EAST);

		JPanel panelSur = new JPanel(new BorderLayout(0, 0));

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
		panelBotones.setBackground(new Color(204, 229, 204));
		panelBotones.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(51, 153, 102)));
		panelBotones.setPreferredSize(new Dimension(0, 55));

		btnNuevo = new JButton("Nuevo");
		estiloBoton(btnNuevo);
		panelBotones.add(btnNuevo);

		btnGuardar = new JButton("Guardar");
		estiloBoton(btnGuardar);
		panelBotones.add(btnGuardar);

		btnEliminar = new JButton("Eliminar");
		estiloBoton(btnEliminar);
		panelBotones.add(btnEliminar);

		btnLimpiar = new JButton("Limpiar");
		estiloBoton(btnLimpiar);
		panelBotones.add(btnLimpiar);

// FOOTER -----------------------------------------------------------------------------
		JPanel panelFooter = new JPanel();
		panelFooter.setBackground(new Color(153, 204, 153));
		panelFooter.setPreferredSize(new Dimension(0, 70));
		panelFooter.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
		panelFooter.setLayout(new BorderLayout(0, 0));

		//  Atras
		JPanel panelFooterLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
		panelFooterLeft.setOpaque(false);
		panelFooter.add(panelFooterLeft, BorderLayout.WEST);

		btnAtras = new JButton("Atras");
		btnAtras.setFont(new Font("Arial", Font.BOLD, 12));
		btnAtras.setForeground(new Color(51, 153, 0));
		try {
			btnAtras.setIcon(new ImageIcon(
				VentanaCRUDCancion.class.getResource("/images/icones/iconAtras (1).png")));
		} catch (Exception e) {}
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelFooterLeft.add(btnAtras);

		//  Perfil 
		JPanel panelFooterRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
		panelFooterRight.setOpaque(false);
		panelFooter.add(panelFooterRight, BorderLayout.EAST);

		JButton btnPerfil = new JButton("Perfil");
		btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
		btnPerfil.setForeground(new Color(51, 153, 0));
		try {
			btnPerfil.setIcon(new ImageIcon(
				VentanaCRUDCancion.class.getResource("/images/icones/profil.png")));
		} catch (Exception e) {}
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelFooterRight.add(btnPerfil);

		panelSur.add(panelBotones, BorderLayout.NORTH);
		panelSur.add(panelFooter,  BorderLayout.SOUTH);
		contentPane.add(panelSur, BorderLayout.SOUTH);

// CENTRO -----------------------------------------------------------------
		JPanel panelCentro = new JPanel(new BorderLayout(0, 0));
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);

		// Formulario 
		JPanel panelForm = new JPanel();
		panelForm.setBackground(new Color(240, 240, 240));
		panelForm.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
		panelForm.setLayout(new GridLayout(6, 1, 8, 8));
		panelCentro.add(panelForm, BorderLayout.CENTER);

		Dimension labelDim = new Dimension(150, 0);
		Dimension campoDim = new Dimension(220, 30);

		panelForm.add(crearFila("ID:",            txtId       = nuevoCampo(true),  labelDim, campoDim));
		panelForm.add(crearFila("Titulo:",         txtTitulo   = nuevoCampo(false), labelDim, campoDim));
		panelForm.add(crearFila("Duracion (seg):", txtDuracion = nuevoCampo(false), labelDim, campoDim));
		panelForm.add(crearFila("Imagen:",         txtImagen   = nuevoCampo(false), labelDim, campoDim));

		// Album
		JPanel panelAlbum = new JPanel(new BorderLayout(0, 0));
		panelAlbum.setOpaque(false);
		JLabel lblAlb = new JLabel("Album:");
		lblAlb.setForeground(new Color(51, 153, 102));
		lblAlb.setFont(new Font("Arial", Font.BOLD, 14));
		lblAlb.setPreferredSize(labelDim);
		panelAlbum.add(lblAlb, BorderLayout.WEST);
		cmbAlbum = new JComboBox<>(new String[]{"-- Seleccionar album --"});
		cmbAlbum.setFont(new Font("Arial", Font.BOLD, 13));
		cmbAlbum.setForeground(new Color(51, 153, 102));
		cmbAlbum.setPreferredSize(campoDim);
		cmbAlbum.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(51, 153, 102)),
			BorderFactory.createEmptyBorder(2, 5, 2, 5)
		));
		panelAlbum.add(cmbAlbum, BorderLayout.CENTER);
		panelForm.add(panelAlbum);

		
		JPanel panelInv = new JPanel(new BorderLayout(0, 0));
		panelInv.setOpaque(false);
		JLabel lblInv = new JLabel("Artistas invitados:");
		lblInv.setForeground(new Color(51, 153, 102));
		lblInv.setFont(new Font("Arial", Font.BOLD, 14));
		lblInv.setPreferredSize(labelDim);
		panelInv.add(lblInv, BorderLayout.WEST);

		modeloArtistasInvitados = new DefaultListModel<>();
		modeloArtistasInvitados.addElement("-- Ninguno --");
		listaArtistasInvitados = new JList<>(modeloArtistasInvitados);
		listaArtistasInvitados.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		listaArtistasInvitados.setFont(new Font("Arial", Font.PLAIN, 13));
		listaArtistasInvitados.setBackground(Color.WHITE);
		listaArtistasInvitados.setForeground(new Color(51, 153, 102));
		listaArtistasInvitados.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(51, 153, 102)),
			BorderFactory.createEmptyBorder(2, 4, 2, 4)
		));
		JScrollPane scrollInv = new JScrollPane(listaArtistasInvitados);
		scrollInv.setPreferredSize(campoDim);
		panelInv.add(scrollInv, BorderLayout.CENTER);
		panelForm.add(panelInv);

		// Lista canciones 
		JPanel panelListaWrap = new JPanel(new BorderLayout(0, 0));
		panelListaWrap.setBackground(new Color(245, 255, 250));
		panelListaWrap.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 25));
		panelListaWrap.setPreferredSize(new Dimension(280, 0));
		panelCentro.add(panelListaWrap, BorderLayout.EAST);

		JLabel lblListaTitulo = new JLabel("Canciones");
		lblListaTitulo.setForeground(new Color(51, 153, 102));
		lblListaTitulo.setFont(new Font("Arial", Font.BOLD, 15));
		lblListaTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblListaTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
		panelListaWrap.add(lblListaTitulo, BorderLayout.NORTH);

		modeloCanciones = new DefaultListModel<>();
		listaCanciones = new JList<>(modeloCanciones);
		listaCanciones.setFont(new Font("Arial", Font.PLAIN, 13));
		listaCanciones.setBackground(new Color(240, 255, 240));
		listaCanciones.setForeground(new Color(0, 102, 0));
		listaCanciones.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		panelListaWrap.add(new JScrollPane(listaCanciones), BorderLayout.CENTER);

// EVENTOS --------------------------------------------------------------------------------------------
		configurarEventos();
	}

	private void configurarEventos() {
		btnAtras.addActionListener(e -> dispose());
		btnNuevo.addActionListener(e -> limpiarFormulario());
		btnLimpiar.addActionListener(e -> limpiarFormulario());
		btnGuardar.addActionListener(e -> {
			System.out.println("Guardar cancion - pendiente BD");
		});
		btnEliminar.addActionListener(e -> {
			System.out.println("Eliminar cancion - pendiente BD");
		});
	}

	private void limpiarFormulario() {
		txtId.setText("");
		txtTitulo.setText("");
		txtDuracion.setText("");
		txtImagen.setText("");
		cmbAlbum.setSelectedIndex(0);
		listaArtistasInvitados.clearSelection();
	}

	private JTextField nuevoCampo(boolean readOnly) {
		JTextField t = new JTextField();
		t.setFont(new Font("Arial", Font.PLAIN, 13));
		t.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(51, 153, 102)),
			BorderFactory.createEmptyBorder(2, 5, 2, 5)
		));
		if (readOnly) {
			t.setEditable(false);
			t.setBackground(new Color(220, 220, 220));
			t.setForeground(Color.GRAY);
		}
		return t;
	}

	private JPanel crearFila(String etiqueta, JTextField campo,
			Dimension labelDim, Dimension campoDim) {
		JPanel fila = new JPanel(new BorderLayout(0, 0));
		fila.setOpaque(false);
		JLabel lbl = new JLabel(etiqueta);
		lbl.setForeground(new Color(51, 153, 102));
		lbl.setFont(new Font("Arial", Font.BOLD, 14));
		lbl.setPreferredSize(labelDim);
		fila.add(lbl, BorderLayout.WEST);
		campo.setPreferredSize(campoDim);
		fila.add(campo, BorderLayout.CENTER);
		return fila;
	}

	private void estiloBoton(JButton b) {
		b.setFont(new Font("Arial", Font.BOLD, 12));
		b.setForeground(new Color(51, 153, 0));
		b.setPreferredSize(new Dimension(105, 35));
	}
}

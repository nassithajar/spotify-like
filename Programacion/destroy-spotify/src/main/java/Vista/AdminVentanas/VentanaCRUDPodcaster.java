package Vista.AdminVentanas;

import java.awt.EventQueue;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Toolkit;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * CRUD de Podcasters — Area de administracion.
 */
public class VentanaCRUDPodcaster extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JTextField txtId;
	private JTextField txtNombre;
	private JTextField txtGenero;
	private JTextField txtImagen;
	private JTextArea  txtDescripcion;

	private JList<String>            listaPodcasters;
	private DefaultListModel<String> modeloLista;

	private JButton btnNuevo;
	private JButton btnModificar;
	private JButton btnEliminar;
	private JButton btnLimpiar;
	private JButton btnAtras;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaCRUDPodcaster frame = new VentanaCRUDPodcaster();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public VentanaCRUDPodcaster() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));

		try {
			setIconImage(Toolkit.getDefaultToolkit().getImage(
				VentanaCRUDPodcaster.class.getResource("/images/icones/iconoMusic.png")));
		} catch (Exception e) {}

		setTitle("CRUD Podcasters");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 850, 580);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

// cabesera ----------------------------------------------------------------------
		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel lblTitulo = new JLabel("GESTION DE PODCASTERS");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo, BorderLayout.CENTER);

		JLabel lblIconMusic = new JLabel("");
		try {
			lblIconMusic.setIcon(new ImageIcon(
				VentanaCRUDPodcaster.class.getResource("/images/icones/music.png")));
		} catch (Exception e) {}
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		JLabel lblIconUser = new JLabel("Admin");
		try {
			lblIconUser.setIcon(new ImageIcon(
				VentanaCRUDPodcaster.class.getResource("/images/icones/profil.png")));
		} catch (Exception e) {}
		lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconUser, BorderLayout.EAST);

		// botones ---------------------------------------------------------------------------------
		JPanel panelSur = new JPanel(new BorderLayout(0, 0));

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
		panelBotones.setBackground(new Color(204, 229, 204));
		panelBotones.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(51, 153, 102)));
		panelBotones.setPreferredSize(new Dimension(0, 55));

		btnNuevo = new JButton("Nuevo");
		estiloBoton(btnNuevo);
		panelBotones.add(btnNuevo);

		btnModificar = new JButton("Modificar");
		estiloBoton(btnModificar);
		panelBotones.add(btnModificar);

		btnEliminar = new JButton("Eliminar");
		estiloBoton(btnEliminar);
		panelBotones.add(btnEliminar);

		btnLimpiar = new JButton("Limpiar");
		estiloBoton(btnLimpiar);
		panelBotones.add(btnLimpiar);

		JPanel panelFooter = new JPanel();
		panelFooter.setBackground(new Color(153, 204, 153));
		panelFooter.setPreferredSize(new Dimension(0, 70));
		panelFooter.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
		panelFooter.setLayout(new BorderLayout(0, 0));

		JPanel panelFooterLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
		panelFooterLeft.setOpaque(false);
		panelFooter.add(panelFooterLeft, BorderLayout.WEST);

		btnAtras = new JButton("Atras");
		btnAtras.setFont(new Font("Arial", Font.BOLD, 12));
		btnAtras.setForeground(new Color(51, 153, 0));
		try {
			btnAtras.setIcon(new ImageIcon(
				VentanaCRUDPodcaster.class.getResource("/images/icones/iconAtras (1).png")));
		} catch (Exception e) {}
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelFooterLeft.add(btnAtras);

		JPanel panelFooterRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
		panelFooterRight.setOpaque(false);
		panelFooter.add(panelFooterRight, BorderLayout.EAST);

		JButton btnPerfil = new JButton("Perfil");
		btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
		btnPerfil.setForeground(new Color(51, 153, 0));
		try {
			btnPerfil.setIcon(new ImageIcon(
				VentanaCRUDPodcaster.class.getResource("/images/icones/profil.png")));
		} catch (Exception e) {}
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelFooterRight.add(btnPerfil);

		panelSur.add(panelBotones, BorderLayout.NORTH);
		panelSur.add(panelFooter,  BorderLayout.SOUTH);
		contentPane.add(panelSur, BorderLayout.SOUTH);

// CENTRO -------------------------------------------------------------------------------
		JPanel panelCentro = new JPanel(new BorderLayout(0, 0));
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);

		// Formulario 
		JPanel panelFormulario = new JPanel();
		panelFormulario.setBackground(new Color(240, 240, 240));
		panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
		panelFormulario.setPreferredSize(new Dimension(500, 0));
		panelFormulario.setLayout(new GridLayout(5, 1, 8, 8));
		panelCentro.add(panelFormulario, BorderLayout.CENTER);

		Dimension labelDim = new Dimension(110, 0);
		Dimension campoDim = new Dimension(200, 30);

		panelFormulario.add(crearFila("ID:",      txtId     = nuevoCampo(true),  labelDim, campoDim));
		panelFormulario.add(crearFila("Nombre:",  txtNombre = nuevoCampo(false), labelDim, campoDim));
		panelFormulario.add(crearFila("Genero:",  txtGenero = nuevoCampo(false), labelDim, campoDim));
		panelFormulario.add(crearFila("Imagen:",  txtImagen = nuevoCampo(false), labelDim, campoDim));

		// Descripcion 
		JPanel panelDesc = new JPanel(new BorderLayout(0, 0));
		panelDesc.setOpaque(false);
		JLabel lblDesc = new JLabel("Descripcion:");
		lblDesc.setForeground(new Color(51, 153, 102));
		lblDesc.setFont(new Font("Arial", Font.BOLD, 14));
		lblDesc.setPreferredSize(labelDim);
		panelDesc.add(lblDesc, BorderLayout.WEST);
		txtDescripcion = new JTextArea(3, 20);
		txtDescripcion.setFont(new Font("Arial", Font.PLAIN, 13));
		txtDescripcion.setLineWrap(true);
		txtDescripcion.setWrapStyleWord(true);
		txtDescripcion.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(51, 153, 102)),
			BorderFactory.createEmptyBorder(2, 5, 2, 5)
		));
		panelDesc.add(new JScrollPane(txtDescripcion), BorderLayout.CENTER);
		panelFormulario.add(panelDesc);

		// Lista de podcasters 
		JPanel panelListaWrap = new JPanel(new BorderLayout(0, 0));
		panelListaWrap.setBackground(new Color(245, 255, 250));
		panelListaWrap.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 25));
		panelListaWrap.setPreferredSize(new Dimension(280, 0));
		panelCentro.add(panelListaWrap, BorderLayout.EAST);

		JLabel lblListaTitulo = new JLabel("Podcasters");
		lblListaTitulo.setForeground(new Color(51, 153, 102));
		lblListaTitulo.setFont(new Font("Arial", Font.BOLD, 15));
		lblListaTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblListaTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
		panelListaWrap.add(lblListaTitulo, BorderLayout.NORTH);

		modeloLista = new DefaultListModel<>();
		listaPodcasters = new JList<>(modeloLista);
		listaPodcasters.setFont(new Font("Arial", Font.PLAIN, 13));
		listaPodcasters.setBackground(new Color(240, 255, 240));
		listaPodcasters.setForeground(new Color(0, 102, 0));
		listaPodcasters.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		panelListaWrap.add(new JScrollPane(listaPodcasters), BorderLayout.CENTER);

// EVENTOS --------------------------------------------------------------------------------------
		configurarEventos();
	}

	private void configurarEventos() {
		btnAtras.addActionListener(e -> dispose());
		btnNuevo.addActionListener(e -> limpiarFormulario());
		btnLimpiar.addActionListener(e -> limpiarFormulario());
		btnModificar.addActionListener(e -> {
			System.out.println("Modificar podcaster - pendiente BD");
		});
		btnEliminar.addActionListener(e -> {
			System.out.println("Eliminar podcaster - pendiente BD");
		});
	}

	private void limpiarFormulario() {
		txtId.setText("");
		txtNombre.setText("");
		txtGenero.setText("");
		txtImagen.setText("");
		txtDescripcion.setText("");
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

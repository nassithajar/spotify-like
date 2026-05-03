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
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * CRUD de Podcasts Area de administracion
 */
public class VentanaCRUDPodcast extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JTextField txtId;          
	private JTextField txtTitulo;      
	private JTextField txtDuracion;   
	private JTextField txtImagen;     


	private JComboBox<String> cmbPodcaster;   
	private JTextArea         txtColaboradores; 

	private JList<String>            listaPodcasts;
	private DefaultListModel<String> modeloPodcasts;

	private JButton btnNuevo;
	private JButton btnGuardar;
	private JButton btnEliminar;
	private JButton btnLimpiar;
	private JButton btnAtras;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaCRUDPodcast frame = new VentanaCRUDPodcast();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public VentanaCRUDPodcast() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));

		try {
			setIconImage(Toolkit.getDefaultToolkit().getImage(
				VentanaCRUDPodcast.class.getResource("/images/icones/iconoMusic.png")));
		} catch (Exception e) {}

		setTitle("CRUD Podcasts");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 950, 600);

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

		JLabel lblTitulo = new JLabel("GESTION DE PODCASTS");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo, BorderLayout.CENTER);

		JLabel lblIconMusic = new JLabel("");
		try {
			lblIconMusic.setIcon(new ImageIcon(
				VentanaCRUDPodcast.class.getResource("/images/icones/music.png")));
		} catch (Exception e) {}
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		JLabel lblIconUser = new JLabel("Admin");
		try {
			lblIconUser.setIcon(new ImageIcon(
				VentanaCRUDPodcast.class.getResource("/images/icones/profil.png")));
		} catch (Exception e) {}
		lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconUser, BorderLayout.EAST);

		//  botones --------------------------------------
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
				VentanaCRUDPodcast.class.getResource("/images/icones/iconAtras (1).png")));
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
				VentanaCRUDPodcast.class.getResource("/images/icones/profil.png")));
		} catch (Exception e) {}
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelFooterRight.add(btnPerfil);

		panelSur.add(panelBotones, BorderLayout.NORTH);
		panelSur.add(panelFooter,  BorderLayout.SOUTH);
		contentPane.add(panelSur, BorderLayout.SOUTH);

// CENTRO --------------------------------------------------------------------------------------
		JPanel panelCentro = new JPanel(new BorderLayout(0, 0));
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);

		// Formulario 
		JPanel panelForm = new JPanel();
		panelForm.setBackground(new Color(240, 240, 240));
		panelForm.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
		panelForm.setLayout(new GridLayout(6, 1, 8, 8));
		panelCentro.add(panelForm, BorderLayout.CENTER);

		Dimension labelDim = new Dimension(130, 0);
		Dimension campoDim = new Dimension(220, 30);

		// Campos de tabla audio
		panelForm.add(crearFila("ID:",            txtId       = nuevoCampo(true),  labelDim, campoDim));
		panelForm.add(crearFila("Titulo:",         txtTitulo   = nuevoCampo(false), labelDim, campoDim));
		panelForm.add(crearFila("Duracion (seg):", txtDuracion = nuevoCampo(false), labelDim, campoDim));
		panelForm.add(crearFila("Imagen:",         txtImagen   = nuevoCampo(false), labelDim, campoDim));

		// Combo Podcaster 
		JPanel panelPodcaster = new JPanel(new BorderLayout(0, 0));
		panelPodcaster.setOpaque(false);
		JLabel lblPod = new JLabel("Podcaster:");
		lblPod.setForeground(new Color(51, 153, 102));
		lblPod.setFont(new Font("Arial", Font.BOLD, 14));
		lblPod.setPreferredSize(labelDim);
		panelPodcaster.add(lblPod, BorderLayout.WEST);
		cmbPodcaster = new JComboBox<>(new String[]{"-- Seleccionar podcaster --"});
		cmbPodcaster.setFont(new Font("Arial", Font.BOLD, 13));
		cmbPodcaster.setForeground(new Color(51, 153, 102));
		cmbPodcaster.setPreferredSize(campoDim);
		cmbPodcaster.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(51, 153, 102)),
			BorderFactory.createEmptyBorder(2, 5, 2, 5)
		));
		panelPodcaster.add(cmbPodcaster, BorderLayout.CENTER);
		panelForm.add(panelPodcaster);

		// Colaboradores 
		JPanel panelColab = new JPanel(new BorderLayout(0, 0));
		panelColab.setOpaque(false);
		JLabel lblColab = new JLabel("Colaboradores:");
		lblColab.setForeground(new Color(51, 153, 102));
		lblColab.setFont(new Font("Arial", Font.BOLD, 14));
		lblColab.setPreferredSize(labelDim);
		panelColab.add(lblColab, BorderLayout.WEST);
		txtColaboradores = new JTextArea(3, 20);
		txtColaboradores.setFont(new Font("Arial", Font.PLAIN, 13));
		txtColaboradores.setLineWrap(true);
		txtColaboradores.setWrapStyleWord(true);
		txtColaboradores.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(51, 153, 102)),
			BorderFactory.createEmptyBorder(2, 5, 2, 5)
		));
		panelColab.add(new JScrollPane(txtColaboradores), BorderLayout.CENTER);
		panelForm.add(panelColab);

		// Lista de podcasts 
		JPanel panelListaWrap = new JPanel(new BorderLayout(0, 0));
		panelListaWrap.setBackground(new Color(245, 255, 250));
		panelListaWrap.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 25));
		panelListaWrap.setPreferredSize(new Dimension(280, 0));
		panelCentro.add(panelListaWrap, BorderLayout.EAST);

		JLabel lblListaTitulo = new JLabel("Podcasts");
		lblListaTitulo.setForeground(new Color(51, 153, 102));
		lblListaTitulo.setFont(new Font("Arial", Font.BOLD, 15));
		lblListaTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblListaTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
		panelListaWrap.add(lblListaTitulo, BorderLayout.NORTH);

		modeloPodcasts = new DefaultListModel<>();
		listaPodcasts = new JList<>(modeloPodcasts);
		listaPodcasts.setFont(new Font("Arial", Font.PLAIN, 13));
		listaPodcasts.setBackground(new Color(240, 255, 240));
		listaPodcasts.setForeground(new Color(0, 102, 0));
		listaPodcasts.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		panelListaWrap.add(new JScrollPane(listaPodcasts), BorderLayout.CENTER);

// EVENTOS -------------------------------------------------------------------------------
		configurarEventos();
	}

	private void configurarEventos() {
		btnAtras.addActionListener(e -> dispose());
		btnNuevo.addActionListener(e -> limpiarFormulario());
		btnLimpiar.addActionListener(e -> limpiarFormulario());
		btnGuardar.addActionListener(e -> {
			System.out.println("Guardar podcast - pendiente BD");
		});
		btnEliminar.addActionListener(e -> {
			System.out.println("Eliminar podcast - pendiente BD");
		});
	}

	private void limpiarFormulario() {
		txtId.setText("");
		txtTitulo.setText("");
		txtDuracion.setText("");
		txtImagen.setText("");
		cmbPodcaster.setSelectedIndex(0);
		txtColaboradores.setText("");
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

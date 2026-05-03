package Vista.AdminVentanas;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import Vista.ClienteVentanas.VentanaMenu;


public class VentanaCRUDMusico extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JTextField txtId;
	private JTextField txtNombre;
	private JTextField txtGenero;
	private JTextField txtImagen;
	private JTextArea  txtDescripcion;
	private JComboBox<String> cmbTipoMusico;

	private JList<String> listaMusicos;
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
					VentanaCRUDMusico frame = new VentanaCRUDMusico();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public VentanaCRUDMusico() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaCRUDMusico.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("CRUD Musicos");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 850, 580);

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

		JLabel lblTitulo = new JLabel("GESTION DE MUSICOS");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo, BorderLayout.CENTER);

		JLabel lblIconMusic = new JLabel("");
		lblIconMusic.setIcon(new ImageIcon(VentanaCRUDMusico.class.getResource("/images/icones/music.png")));
		lblIconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		JLabel lblIconUser = new JLabel("Admin");
		lblIconUser.setIcon(new ImageIcon(VentanaCRUDMusico.class.getResource("/images/icones/profil.png")));
		lblIconUser.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconUser, BorderLayout.EAST);

// FOOTER --------------------------------------------------------------------------------------------------
		JPanel panelFooter = new JPanel();
		panelFooter.setBackground(new Color(153, 204, 153));
		panelFooter.setPreferredSize(new Dimension(0, 70));
		panelFooter.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
		panelFooter.setLayout(new BorderLayout(0, 0));
		contentPane.add(panelFooter, BorderLayout.SOUTH);

		// Atras
		JPanel panelFooterLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
		panelFooterLeft.setOpaque(false);
		panelFooter.add(panelFooterLeft, BorderLayout.WEST);

		btnAtras = new JButton("Atras");
		btnAtras.setFont(new Font("Arial", Font.BOLD, 12));
		btnAtras.setForeground(new Color(51, 153, 0));
		btnAtras.setIcon(new ImageIcon(VentanaCRUDMusico.class.getResource("/images/icones/iconAtras (1).png")));
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelFooterLeft.add(btnAtras);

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

		//  BOTONES 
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

		
		JPanel panelSur = new JPanel(new BorderLayout(0, 0));
		panelSur.add(panelBotones, BorderLayout.NORTH);  
		panelSur.add(panelFooter, BorderLayout.SOUTH);
		contentPane.add(panelSur, BorderLayout.SOUTH);   

		//  CENTRO -------------------------------------------------------
		JPanel panelCentro = new JPanel(new BorderLayout(0, 0));
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);

		// Formulario 
		JPanel panelFormulario = new JPanel();
		panelFormulario.setBackground(new Color(240, 240, 240));
		panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
		panelFormulario.setPreferredSize(new Dimension(500, 0));
		panelFormulario.setLayout(new GridLayout(6, 1, 8, 8)); // ← 6 filas
		panelCentro.add(panelFormulario, BorderLayout.CENTER);

		Dimension labelDim = new Dimension(110, 0);
		Dimension campoDim = new Dimension(200, 30);

		panelFormulario.add(crearFila("ID:", txtId = nuevoCampo(false), labelDim, campoDim));

		panelFormulario.add(crearFila("Nombre:", txtNombre = nuevoCampo(false), labelDim, campoDim));

		panelFormulario.add(crearFila("Genero:", txtGenero = nuevoCampo(false), labelDim, campoDim));

		// Tipo Musico
		JPanel panelTipo = new JPanel(new BorderLayout(0, 0));
		panelTipo.setOpaque(false);
		JLabel lblTipo = new JLabel("Tipo:");
		lblTipo.setForeground(new Color(51, 153, 102));
		lblTipo.setFont(new Font("Arial", Font.BOLD, 14));
		lblTipo.setPreferredSize(labelDim);
		panelTipo.add(lblTipo, BorderLayout.WEST);
		cmbTipoMusico = new JComboBox<>(new String[]{"SOLISTA", "GRUPO"});
		cmbTipoMusico.setFont(new Font("Arial", Font.BOLD, 13));
		cmbTipoMusico.setForeground(new Color(51, 153, 102));
		cmbTipoMusico.setPreferredSize(campoDim);
		cmbTipoMusico.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(51, 153, 102)),
			BorderFactory.createEmptyBorder(2, 5, 2, 5)
		));
		panelTipo.add(cmbTipoMusico, BorderLayout.CENTER);
		panelFormulario.add(panelTipo);

		// Imagen
		panelFormulario.add(crearFila("Imagen:", txtImagen = nuevoCampo(false), labelDim, campoDim));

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

		// Vista previa imagen 
		JPanel panelImagenPrev = new JPanel(new BorderLayout(0, 0));
		panelImagenPrev.setOpaque(false);
		JLabel lblImg = new JLabel("Vista:");
		lblImg.setForeground(new Color(51, 153, 102));
		lblImg.setFont(new Font("Arial", Font.BOLD, 14));
		lblImg.setPreferredSize(labelDim);
		panelImagenPrev.add(lblImg, BorderLayout.WEST);
		JLabel lblImagenArtista = new JLabel();
		lblImagenArtista.setHorizontalAlignment(SwingConstants.CENTER);
		lblImagenArtista.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		lblImagenArtista.setPreferredSize(new Dimension(100, 100));
		panelImagenPrev.add(lblImagenArtista, BorderLayout.CENTER);
		panelFormulario.add(panelImagenPrev);

		// Lista de musicos (derecha)-----------------------------------------------
		JPanel panelListaWrap = new JPanel(new BorderLayout(0, 0));
		panelListaWrap.setBackground(new Color(245, 255, 250));
		panelListaWrap.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 25));
		panelListaWrap.setPreferredSize(new Dimension(280, 0));
		panelCentro.add(panelListaWrap, BorderLayout.EAST);

		JLabel lblListaTitulo = new JLabel("Musicos");
		lblListaTitulo.setForeground(new Color(51, 153, 102));
		lblListaTitulo.setFont(new Font("Arial", Font.BOLD, 15));
		lblListaTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblListaTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
		panelListaWrap.add(lblListaTitulo, BorderLayout.NORTH);

		modeloLista = new DefaultListModel<>();
		listaMusicos = new JList<>(modeloLista);
		listaMusicos.setFont(new Font("Arial", Font.PLAIN, 13));
		listaMusicos.setBackground(new Color(240, 255, 240));
		listaMusicos.setForeground(new Color(0, 102, 0));
		listaMusicos.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		panelListaWrap.add(new JScrollPane(listaMusicos), BorderLayout.CENTER);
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

	private JPanel crearFila(String etiqueta, JTextField campo, Dimension labelDim, Dimension campoDim) {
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
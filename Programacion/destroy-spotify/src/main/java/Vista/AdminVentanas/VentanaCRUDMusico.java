package Vista.AdminVentanas;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import Vista.ClienteVentanas.VentanaMenu;
import java.util.ArrayList;
import Controlador.Controlador;
import Modelo.POO.Musico;
import Modelo.POO.Usuario;
import Modelo.POO.enums.TipoMusico;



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

	private Controlador controlador;
	private ArrayList<Musico> musicosCargados = new ArrayList<>();
	private JLabel lblImagenArtista;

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

	/**
	 * Constructor __con__ __Controlador__. __Carga__ __los__ __musicos__ __al__ __abrir__ __la__ __ventana__
	 * y __enlaza__ __los__ __eventos__ __del__ CRUD.
	 *
	 * @param controlador  __compartido__
	 */
	public VentanaCRUDMusico(Controlador controlador) {
		this();
		this.controlador = controlador;
		cargarMusicos();
		configurarEventos();
	}


	public VentanaCRUDMusico() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaCRUDMusico.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("CRUD Musicos");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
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

		// __Atras__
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

		// __Perfil__
		JPanel panelFooterRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
		panelFooterRight.setOpaque(false);
		panelFooter.add(panelFooterRight, BorderLayout.EAST);

		JButton btnPerfil = new JButton("Perfil");
		btnPerfil.addActionListener(e -> mostrarPerfil());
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

		// __Formulario__
		JPanel panelFormulario = new JPanel();
		panelFormulario.setBackground(new Color(240, 240, 240));
		panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
		panelFormulario.setPreferredSize(new Dimension(500, 0));
		panelFormulario.setLayout(new GridLayout(6, 1, 8, 8)); // ← 6 __filas__
		panelCentro.add(panelFormulario, BorderLayout.CENTER);

		Dimension labelDim = new Dimension(110, 0);
		Dimension campoDim = new Dimension(200, 30);


		panelFormulario.add(crearFila("ID:", txtId = nuevoCampo(true), labelDim, campoDim));
		panelFormulario.add(crearFila("Nombre:", txtNombre = nuevoCampo(false), labelDim, campoDim));
		panelFormulario.add(crearFila("Genero:", txtGenero = nuevoCampo(false), labelDim, campoDim));

		// __Tipo__ __Musico__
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

		// __Imagen__
		panelFormulario.add(crearFila("Imagen:", txtImagen = nuevoCampo(false), labelDim, campoDim));

		// __Descripcion__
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

		// Vista __previa__ __imagen__
		JPanel panelImagenPrev = new JPanel(new BorderLayout(0, 0));
		panelImagenPrev.setOpaque(false);
		JLabel lblImg = new JLabel("Vista:");
		lblImg.setForeground(new Color(51, 153, 102));
		lblImg.setFont(new Font("Arial", Font.BOLD, 14));
		lblImg.setPreferredSize(labelDim);
		panelImagenPrev.add(lblImg, BorderLayout.WEST);

		lblImagenArtista = new JLabel();
		lblImagenArtista.setHorizontalAlignment(SwingConstants.CENTER);
		lblImagenArtista.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		lblImagenArtista.setPreferredSize(new Dimension(180, 180));
		lblImagenArtista.setMinimumSize(new Dimension(150, 150));
		panelImagenPrev.add(lblImagenArtista, BorderLayout.CENTER);
		panelFormulario.add(panelImagenPrev);

		// __Lista__ __de__ __musicos__ -----------------------------------------------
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


	/**
	 * __Carga__ __la__ __lista__ __de__ __musicos__ __desde__ __la__ BD y __la__ __muestra__ __en__ __la__ JList.
	 */
	private void cargarMusicos() {
		modeloLista.clear();
		musicosCargados.clear();
		if (controlador == null) return;

		ArrayList<Musico> lista = controlador.getMusicos();
		if (lista != null) {
			for (Musico m : lista) {
				musicosCargados.add(m);
				modeloLista.addElement(m.getIdArtista() + " - " + m.getNombre());
			}
		}
	}
	


	/**
	 * __Conecta__ __los__ listeners (__boton__ __atras__, __lista__, __nuevo__, __modificar__, __eliminar__,
	 * __limpiar__).
	 */
	private void configurarEventos() {

		btnAtras.addActionListener(e -> {
			new VentanaGestionMusica(controlador).setVisible(true);
			dispose();
		});

		// __Al__ __seleccionar__ __un__ __musico__ __de__ __la__ __lista__ __se__ __rellena__ el __formulario__
		listaMusicos.addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting()) {
				int idx = listaMusicos.getSelectedIndex();
				if (idx >= 0 && idx < musicosCargados.size()) {
					Musico m = musicosCargados.get(idx);
					txtId.setText(String.valueOf(m.getIdArtista()));
					txtNombre.setText(m.getNombre() != null ? m.getNombre() : "");
					txtGenero.setText(m.getGenero() != null ? m.getGenero() : "");
					txtImagen.setText(m.getImagen() != null ? m.getImagen() : "");
					txtDescripcion.setText(m.getDescripcion() != null ? m.getDescripcion() : "");
					cmbTipoMusico.setSelectedItem(
							m.getTipomusic() != null ? m.getTipomusic().name() : "SOLISTA");
					// Vista __previa__ __de__ __la__ __imagen__ __del__ __artista__
					cargarImagenMusico(m.getImagen());
				}
			}
		});

		btnLimpiar.addActionListener(e -> limpiarFormulario());

		// NUEVO o MODIFICAR __segun__ __haya__ o no ID
		btnNuevo.addActionListener(e -> {
			if (!validarFormulario()) return;
			Musico m = new Musico();
			rellenarMusico(m);

			if (controlador.crearMusico(m)) {
				JOptionPane.showMessageDialog(this, "Musico creado correctamente.");
				cargarMusicos();
				limpiarFormulario();
			} else {
				JOptionPane.showMessageDialog(this, "No se ha podido crear el musico.",
						"Error", JOptionPane.ERROR_MESSAGE);
			}
		});

		btnModificar.addActionListener(e -> {
			if (txtId.getText().trim().isEmpty()) {
				JOptionPane.showMessageDialog(this, "Selecciona un musico de la lista.",
						"Aviso", JOptionPane.WARNING_MESSAGE);
				return;
			}
			if (!validarFormulario()) return;

			try {
				Musico m = new Musico();
				m.setIdArtista(Integer.parseInt(txtId.getText().trim()));
				rellenarMusico(m);

				if (controlador.modificarMusico(m)) {
					JOptionPane.showMessageDialog(this, "Musico modificado correctamente.");
					cargarMusicos();
					limpiarFormulario();
				} else {
					JOptionPane.showMessageDialog(this, "No se ha podido modificar.",
							"Error", JOptionPane.ERROR_MESSAGE);
				}
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "ID invalido.", "Error",
						JOptionPane.ERROR_MESSAGE);
			}
		});

		btnEliminar.addActionListener(e -> {
			if (txtId.getText().trim().isEmpty()) {
				JOptionPane.showMessageDialog(this, "Selecciona un musico de la lista.",
						"Aviso", JOptionPane.WARNING_MESSAGE);
				return;
			}

			int op = JOptionPane.showConfirmDialog(this,
					"¿Seguro que quieres borrar este musico?\n"
					+ "Tambien se borraran sus albumes y canciones.",
					"Confirmar", JOptionPane.YES_NO_OPTION);
			if (op != JOptionPane.YES_OPTION) return;

			try {
				int id = Integer.parseInt(txtId.getText().trim());
				if (controlador.borrarMusico(id)) {
					JOptionPane.showMessageDialog(this, "Musico borrado.");
					cargarMusicos();
					limpiarFormulario();
				} else {
					JOptionPane.showMessageDialog(this, "No se ha podido borrar.",
							"Error", JOptionPane.ERROR_MESSAGE);
				}
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "ID invalido.", "Error",
						JOptionPane.ERROR_MESSAGE);
			}
		});
	}

	/**
	 * __Pasa__ __los__ __datos__ __del__ __formulario__ __al__ __objeto__ __Musico__.
	 *
	 * @param m __musico__ a __rellenar__ (__puede__ __ser__ __nuevo__ o __existente__)
	 */
	private void rellenarMusico(Musico m) {
		m.setNombre(txtNombre.getText().trim());
		m.setGenero(txtGenero.getText().trim());
		m.setImagen(txtImagen.getText().trim());
		m.setDescripcion(txtDescripcion.getText().trim());
		String tipo = (String) cmbTipoMusico.getSelectedItem();
		m.setTipomusic(TipoMusico.valueOf(tipo));
	}

	/**
	 * __Valida__ __los__ __campos__ __obligatorios__ __del__ __formulario__.
	 *
	 * @return true __si__ el __formulario__ __es__ __valido__
	 */
	private boolean validarFormulario() {
		if (txtNombre.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "El nombre es obligatorio.",
					"Validacion", JOptionPane.WARNING_MESSAGE);
			return false;
		}
		return true;
	}

	/** __Vacia__ el __formulario__ y __deselecciona__ __la__ __lista__. */
	private void limpiarFormulario() {
		txtId.setText("");
		txtNombre.setText("");
		txtGenero.setText("");
		txtImagen.setText("");
		txtDescripcion.setText("");
		cmbTipoMusico.setSelectedIndex(0);
		listaMusicos.clearSelection();

		// __Limpiar__ vista __previa__
		if (lblImagenArtista != null) {
			lblImagenArtista.setIcon(null);
			lblImagenArtista.setText("");
		}
	}

	/**
	 * __Carga__ __la__ __imagen__ __del__ __musico__ __en__ lblImagenArtista __escalada__ a 100x100.
	 * __Prueba__ __varias__ __rutas__ __posibles__ __para__ __ser__ __robusto__ __frente__ a __como__ __este__
	 * __almacenado__ el __nombre__ __de__ __imagen__ __en__ __la__ BD.
	 *
	 * @param nombreImagen __nombre__ __de__ __fichero__ o __ruta__ __del__ __recurso__
	 */
	private void cargarImagenMusico(String nombreImagen) {
		if (lblImagenArtista == null) return;
		if (nombreImagen == null || nombreImagen.trim().isEmpty()) {
			lblImagenArtista.setIcon(null);
			lblImagenArtista.setText("");
			return;
		}

		// __Limpiar__ el __nombre__ __por__ __si__ __viene__ __con__ __ruta__ __completa__
		String soloNombre = nombreImagen.trim();
		int barra = Math.max(soloNombre.lastIndexOf('/'), soloNombre.lastIndexOf('\\'));
		if (barra >= 0) {
			soloNombre = soloNombre.substring(barra + 1);
		}

		// __Probar__ __varias__ __rutas__ __posibles__
		String[] rutas = {
				"/images/artistas/" + soloNombre,
				"/images/artistas/" + nombreImagen,
				"/" + nombreImagen,
				nombreImagen
		};

		java.net.URL url = null;
		for (String r : rutas) {
			url = VentanaCRUDMusico.class.getResource(r);
			if (url != null) {
				System.out.println("[CRUDMusico] Imagen encontrada en: " + r);
				break;
			}
		}

		if (url == null) {
			System.out.println("[CRUDMusico] Imagen NO encontrada para: " + nombreImagen);
			lblImagenArtista.setIcon(null);
			lblImagenArtista.setText("Sin imagen");
			return;
		}

		try {
			ImageIcon icon = new ImageIcon(url);
			// __Tamaño__ real __del__ __componente__ __para__ __que__ __se__ __vea__ __bien__
			int w = lblImagenArtista.getWidth()  > 0 ? lblImagenArtista.getWidth()  : 100;
			int h = lblImagenArtista.getHeight() > 0 ? lblImagenArtista.getHeight() : 100;
			java.awt.Image scaled = icon.getImage()
					.getScaledInstance(w, h, java.awt.Image.SCALE_SMOOTH);
			lblImagenArtista.setIcon(new ImageIcon(scaled));
			lblImagenArtista.setText("");
			lblImagenArtista.revalidate();
			lblImagenArtista.repaint();
		} catch (Exception ex) {
			System.out.println("[CRUDMusico] Error escalando imagen: " + ex.getMessage());
			lblImagenArtista.setIcon(null);
			lblImagenArtista.setText("Sin imagen");
		}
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
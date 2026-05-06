package Vista.ClienteVentanas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import Controlador.Controlador;
import Modelo.POO.Cancion;
import Modelo.POO.Cliente;
import Modelo.POO.Playlist;
import Modelo.POO.enums.TipoUsuario;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Ventana de una Playlist concreta.
 * Muestra la lista de canciones (nombre - musico - reproducciones - duracion).
 * Click en cancion -> VentanaReproduccion.
 * Boton Borrar de cada fila -> elimina la cancion de la playlist.
 */
public class VentanaPlaylist extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel panelCanciones;

	private Controlador controlador;
	private Playlist playlist;
	private List<Cancion> canciones;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				VentanaPlaylist frame = new VentanaPlaylist(new Controlador(), null);
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public VentanaPlaylist(Controlador controlador, Playlist playlist) {
		this.controlador = controlador;
		this.playlist = playlist;
		this.canciones = new ArrayList<>();
		if (playlist != null) {
			this.canciones = controlador.getCancionesPlaylist(playlist.getIdPlaylist());
		}

		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(
				VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle(playlist != null ? playlist.getTitulo() : "Playlist");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 612, 579);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		// HEADER
		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		String tituloPantalla = (playlist != null ? playlist.getTitulo() : "PLAYLIST").toUpperCase();
		JLabel LabelTitulo = new JLabel(tituloPantalla);
		LabelTitulo.setForeground(new Color(240, 248, 255));
		LabelTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		LabelTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		LabelTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(LabelTitulo);

		JLabel LabeliconMusic = new JLabel("");
		LabeliconMusic.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/music.png")));
		LabeliconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(LabeliconMusic, BorderLayout.WEST);

		String nombreUsuario = (controlador.getUsuarioActivo() != null)
				? controlador.getUsuarioActivo().getNombre() : "Usuario";
		JLabel LabeliconUser = new JLabel(nombreUsuario);
		LabeliconUser.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		LabeliconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(LabeliconUser, BorderLayout.EAST);

		// FOOTER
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
		btnAtras.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/iconAtras (1).png")));
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelLeft.add(btnAtras);

		JPanel panelRight = new JPanel();
		panelRight.setOpaque(false);
		panelFooter.add(panelRight, BorderLayout.EAST);
		panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));

		JButton btnPerfil = new JButton("Perfil");
		btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
		btnPerfil.setForeground(new Color(51, 153, 0));
		btnPerfil.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelRight.add(btnPerfil);

		// CENTRO
		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(0, 50, 0, 50));
		panelCentro.setBackground(new Color(240, 240, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

		panelCanciones = new JPanel();
		panelCanciones.setLayout(new BoxLayout(panelCanciones, BoxLayout.Y_AXIS));
		panelCanciones.setBackground(Color.WHITE);

		recargarFilas();

		JScrollPane scrollPane = new JScrollPane(panelCanciones);
		scrollPane.setBorder(new LineBorder(new Color(0, 100, 0)));
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPane.getVerticalScrollBar().setUnitIncrement(16);

		panelCentro.add(scrollPane, BorderLayout.CENTER);

		// =====================================================
		// LISTENERS GENERALES
		// =====================================================

		btnAtras.addActionListener(e -> {
			new VentanaGestionPlaylist(controlador).setVisible(true);
			dispose();
		});

		btnPerfil.addActionListener(e -> mostrarPerfil());
	}

	private void mostrarPerfil() {
        Cliente c = controlador.getClienteActivo();
        if (c == null) {
            JOptionPane.showMessageDialog(this, 
                "Perfil de Administrador\nUsuario: " + controlador.getUsuarioActivo().getUsername(),
                "Perfil", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String tipo = (c.getTipo() == TipoUsuario.PREMIUM) ? "PREMIUM" : "FREE";
        JOptionPane.showMessageDialog(this,
            "Nombre: " + c.getNombre() + " " + c.getApellido() + "\n"
            + "Usuario: " + c.getUsername() + "\n"
            + "Idioma: " + c.getIdioma() + "\n"
            + "Tipo: " + tipo,
            "Perfil", JOptionPane.INFORMATION_MESSAGE);
    }

	/** Vuelve a pintar todas las filas (despues de borrar una cancion). */
	private void recargarFilas() {
		panelCanciones.removeAll();
		for (Cancion c : canciones) {
			panelCanciones.add(crearFilaCancion(c));
			panelCanciones.add(Box.createVerticalStrut(2));
		}
		panelCanciones.revalidate();
		panelCanciones.repaint();
	}

	/**
	 * Crea una fila con la informacion de la cancion + boton Borrar.
	 * Muestra: nombre - musico - reproducciones - duracion (segun rubrika).
	 */
	private JPanel crearFilaCancion(Cancion cancion) {
		JPanel fila = new JPanel(new BorderLayout(10, 0));
		fila.setBackground(Color.WHITE);
		fila.setBorder(BorderFactory.createCompoundBorder(
				new LineBorder(new Color(220, 220, 220)),
				new EmptyBorder(8, 12, 8, 12)));
		fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

		String musico = (cancion.getAlbum() != null && cancion.getAlbum().getArtista() != null)
				? cancion.getAlbum().getArtista().getNombre() : "-";
		int repros = controlador.getReproduccionesDe(cancion.getIdAudio());
		int dur = cancion.getDuracion();
		String tiempo = (dur / 60) + ":" + String.format("%02d", dur % 60);

		String texto = cancion.getTitulo()
				+ " - " + musico
				+ " - " + repros + " repr."
				+ " - " + tiempo;

		JLabel lblCancion = new JLabel(texto);
		lblCancion.setFont(new Font("Arial", Font.BOLD, 14));
		lblCancion.setForeground(new Color(46, 100, 46));
		lblCancion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		fila.add(lblCancion, BorderLayout.CENTER);

		// Panel derecho con dos botones: Compartir + Borrar (rubrika)
		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
		panelBotones.setOpaque(false);

		JButton btnCompartir = new JButton("Compartir");
		btnCompartir.setFont(new Font("Arial", Font.BOLD, 11));
		btnCompartir.setForeground(Color.WHITE);
		btnCompartir.setBackground(new Color(46, 139, 87));
		btnCompartir.setFocusPainted(false);
		btnCompartir.setPreferredSize(new Dimension(95, 30));
		panelBotones.add(btnCompartir);

		JButton btnBorrar = new JButton("Borrar");
		btnBorrar.setFont(new Font("Arial", Font.BOLD, 11));
		btnBorrar.setForeground(Color.WHITE);
		btnBorrar.setBackground(Color.RED);
		btnBorrar.setFocusPainted(false);
		btnBorrar.setPreferredSize(new Dimension(90, 30));
		panelBotones.add(btnBorrar);

		fila.add(panelBotones, BorderLayout.EAST);

		// Click en Compartir -> copia un link al portapapeles (simulacion)
		btnCompartir.addActionListener(e -> {
			String enlace = "spotify://cancion/" + cancion.getIdAudio();
			java.awt.datatransfer.StringSelection sel =
					new java.awt.datatransfer.StringSelection(enlace);
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(sel, null);
			JOptionPane.showMessageDialog(this,
					"Enlace copiado al portapapeles:\n" + enlace,
					"Compartir", JOptionPane.INFORMATION_MESSAGE);
		});

		// Click en el nombre -> VentanaReproduccion con la lista de la playlist
		lblCancion.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int idx = canciones.indexOf(cancion);
				new VentanaReproducción(controlador, canciones, idx, cancion.getAlbum())
						.setVisible(true);
				dispose();
			}
		});

		// Boton Borrar -> quitar de la playlist
		btnBorrar.addActionListener(e -> {
			if (playlist == null) return;
			int res = JOptionPane.showConfirmDialog(this,
					"¿Borrar \"" + cancion.getTitulo() + "\" de la playlist?",
					"Confirmar", JOptionPane.YES_NO_OPTION);
			if (res != JOptionPane.YES_OPTION) return;

			boolean ok = controlador.quitarCancionPlaylist(
					playlist.getIdPlaylist(), cancion.getIdAudio());
			if (ok) {
				canciones.remove(cancion);
				recargarFilas();
			} else {
				JOptionPane.showMessageDialog(this, "No se pudo borrar",
						"Error", JOptionPane.ERROR_MESSAGE);
			}
		});

		return fila;
	}
}

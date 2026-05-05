package Vista.ClienteVentanas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import Controlador.Controlador;

import java.awt.*;

/**
 * Ventana de una Playlist concreta.
 * Muestra las canciones. Click en cancion nos lleva a VentanaReproduccion.
 * Se puede borrar la cancion con el boton Borrar de cada fila.
 */
public class VentanaPlaylist extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Controlador controlador= new Controlador();
				VentanaPlaylist frame = new VentanaPlaylist(controlador);
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public VentanaPlaylist(Controlador controlador) {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(
				VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("VentanaPlaylist");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 612, 579);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

// CABESERA -------------------------------------
		JPanel panelHeader = new JPanel();
		panelHeader.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel LabelTitulo = new JLabel("MUSICA EUSKERA");
		LabelTitulo.setForeground(new Color(240, 248, 255));
		LabelTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		LabelTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		LabelTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(LabelTitulo);

		JLabel LabeliconMusic = new JLabel("");
		LabeliconMusic.setIcon(new ImageIcon(
				VentanaMenu.class.getResource("/images/icones/music.png")));
		LabeliconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		LabeliconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(LabeliconMusic, BorderLayout.WEST);

		JLabel LabeliconUser = new JLabel("Hajar");
		LabeliconUser.setIcon(new ImageIcon(
				VentanaMenu.class.getResource("/images/icones/profil.png")));
		LabeliconUser.setHorizontalAlignment(SwingConstants.CENTER);
		LabeliconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(LabeliconUser, BorderLayout.EAST);

//  FOOTER ----------------------------------------------------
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
		btnAtras.setIcon(new ImageIcon(
				VentanaMenu.class.getResource("/images/icones/iconAtras (1).png")));
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelLeft.add(btnAtras);

		// Perfil
		JPanel panelRight = new JPanel();
		panelRight.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelRight.setOpaque(false);
		panelFooter.add(panelRight, BorderLayout.EAST);
		panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));

		JButton btnPerfil = new JButton("Perfil");
		btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
		btnPerfil.setForeground(new Color(51, 153, 0));
		btnPerfil.setIcon(new ImageIcon(
				VentanaMenu.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelRight.add(btnPerfil);

//  CENTRO ---------------------------------------------
		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(0, 50, 0, 50));
		panelCentro.setBackground(new Color(240, 240, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

	
		JPanel panelCanciones = new JPanel();
		panelCanciones.setLayout(new BoxLayout(panelCanciones, BoxLayout.Y_AXIS));
		panelCanciones.setBackground(Color.WHITE);

		
		String[] cancionesEjemplo = {
				"Cancion 1",
				"Cancion 2",
				"Cancion 3",
				"Cancion 4",
				"Cancion 5",
				"Cancion 6",
				"Cancion 7",
				"Cancion 8",
				"Cancion 9",
				"Cancion 10"
		};

		for (String nombre : cancionesEjemplo) {
			panelCanciones.add(crearFilaCancion(nombre));
			panelCanciones.add(Box.createVerticalStrut(2));
		}

		JScrollPane scrollPane = new JScrollPane(panelCanciones);
		scrollPane.setBorder(new LineBorder(new Color(0, 100, 0)));
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPane.getVerticalScrollBar().setUnitIncrement(16);

		panelCentro.add(scrollPane, BorderLayout.CENTER);
	}

	/**
	 * Crea una fila con: nombre de la cancion + boton Borrar.
	 */
	private JPanel crearFilaCancion(String nombreCancion) {
		JPanel fila = new JPanel(new BorderLayout(10, 0));
		fila.setBackground(Color.WHITE);
		fila.setBorder(BorderFactory.createCompoundBorder(
				new LineBorder(new Color(220, 220, 220)),
				new EmptyBorder(8, 12, 8, 12)));
		fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

		JLabel lblCancion = new JLabel(nombreCancion);
		lblCancion.setFont(new Font("Arial", Font.BOLD, 14));
		lblCancion.setForeground(new Color(46, 100, 46));
		lblCancion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		fila.add(lblCancion, BorderLayout.CENTER);

		JButton btnBorrar = new JButton("Borrar");
		btnBorrar.setFont(new Font("Arial", Font.BOLD, 11));
		btnBorrar.setForeground(Color.WHITE);
		btnBorrar.setBackground(Color.RED);
		btnBorrar.setFocusPainted(false);
		btnBorrar.setPreferredSize(new Dimension(90, 30));
		fila.add(btnBorrar, BorderLayout.EAST);

		return fila;
	}
}
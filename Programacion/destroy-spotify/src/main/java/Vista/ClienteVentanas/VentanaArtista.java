package Vista.ClienteVentanas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import Controlador.Controlador;
import Modelo.POO.Album;
import Modelo.POO.Musico;

import java.awt.GridLayout;
import java.awt.Image;
import java.awt.ScrollPane;
import java.awt.List;
import javax.swing.BoxLayout;
import java.awt.Component;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class VentanaArtista extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Controlador controlador;
	private Musico musicoSeleccionado;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Controlador controlador = new Controlador();
					Musico m = new Musico();
					VentanaArtista frame = new VentanaArtista(controlador, m);
					frame.setVisible(true);

				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 * 
	 * @param musicoSeleccionado
	 * @param controlador
	 */
	public VentanaArtista(Controlador controlador, Musico musicoSeleccionado) {
		this.setControlador(controlador);
		this.setMusicoSeleccionado(musicoSeleccionado);
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Ventana Artista");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 801, 748);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panelHeader = new JPanel();
		panelHeader.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel LabelTitulo = new JLabel("EXPLORAR ARTISTA");
		LabelTitulo.setForeground(new Color(240, 248, 255));
		LabelTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		LabelTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		LabelTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(LabelTitulo);

		JLabel LabeliconMusic = new JLabel("");
		LabeliconMusic.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/music.png")));
		LabeliconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		LabeliconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(LabeliconMusic, BorderLayout.WEST);

		String nombreUsuario = "Usuario";
		if (controlador.getUsuarioActivo() != null) {
			nombreUsuario = controlador.getUsuarioActivo().getNombre();
		}

		JLabel LabeliconUser = new JLabel(nombreUsuario);
		LabeliconUser.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		LabeliconUser.setHorizontalAlignment(SwingConstants.CENTER);
		LabeliconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(LabeliconUser, BorderLayout.EAST);

		JPanel panelFooter = new JPanel();
		panelFooter.setBackground(new Color(153, 204, 153));
		panelFooter.setPreferredSize(new Dimension(0, 70));
		panelFooter.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
		panelFooter.setLayout(new BorderLayout(0, 0));
		contentPane.add(panelFooter, BorderLayout.SOUTH);

		// LEFT PANEL
		JPanel panelLeft = new JPanel();
		panelLeft.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelLeft.setOpaque(false);
		panelLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
		panelFooter.add(panelLeft, BorderLayout.WEST);

		JButton btnAtras = new JButton("Atras");
		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new VentanaArtistas(controlador).setVisible(true);
				dispose();
			}
		});
		btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
		btnAtras.setForeground(new Color(51, 153, 0));
		btnAtras.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/iconAtras (1).png")));
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelLeft.add(btnAtras);

		// RIGHT PANEL
		JPanel panelRight = new JPanel();
		panelRight.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelRight.setOpaque(false);
		panelFooter.add(panelRight, BorderLayout.EAST);
		panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));

		JButton btnPerfil = new JButton("Perfil");
		btnPerfil.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new VentanaPerfil(controlador).setVisible(true);
				dispose();
			}
		});
		btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
		btnPerfil.setForeground(new Color(51, 153, 0));
		btnPerfil.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelRight.add(btnPerfil);

		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(30, 40, 30, 40));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new GridLayout(0, 2, 0, 0));

		JPanel panelLeftCenter = new JPanel();
		panelLeftCenter.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelCentro.add(panelLeftCenter);
		panelLeftCenter.setLayout(new BorderLayout(0, 0));

		JPanel panelHeaderLeftCenter = new JPanel();
		panelHeaderLeftCenter.setBorder(new EmptyBorder(15, 15, 15, 15));
		panelLeftCenter.add(panelHeaderLeftCenter, BorderLayout.NORTH);
		panelHeaderLeftCenter.setLayout(new BoxLayout(panelHeaderLeftCenter, BoxLayout.X_AXIS));

		JLabel lblDiscografía = new JLabel("Discografía");
		lblDiscografía.setAlignmentY(Component.TOP_ALIGNMENT);
		lblDiscografía.setAlignmentX(Component.RIGHT_ALIGNMENT);
		lblDiscografía.setForeground(new Color(0, 100, 0));
		lblDiscografía.setFont(new Font("Arial", Font.BOLD, 15));
		panelHeaderLeftCenter.add(lblDiscografía);

		ScrollPane scrollPane = new ScrollPane();
		panelLeftCenter.add(scrollPane, BorderLayout.CENTER);

		

		ArrayList<Album> albums = controlador.getAlbumesArtista(musicoSeleccionado.getIdArtista());

		List list = new List();

		 
		if (albums.isEmpty()) {
		    list.add("No hay álbumes");
		} else {
		    for (Album album : albums) {
		        list.add(album.getTitulo());
		    }
		}
		
		// DOUBLE CLICK
		list.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		        if (e.getClickCount() == 2) {

		            int index = list.getSelectedIndex();

		            if (index != -1 && !albums.isEmpty()) {

		                Album albumSeleccionado = albums.get(index);

		                new VentanaAlbum(controlador, albumSeleccionado).setVisible(true);
		                dispose();
		            }
		        }
		    }
		});
		scrollPane.add(list, BorderLayout.CENTER);
		JPanel panelRightCenter = new JPanel();
		panelRightCenter.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelCentro.add(panelRightCenter);
		panelRightCenter.setLayout(new BorderLayout(0, 0));

		JPanel panelHeaderRight = new JPanel();
		panelHeaderRight.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelRightCenter.add(panelHeaderRight, BorderLayout.NORTH);
		panelHeaderRight.setLayout(new BoxLayout(panelHeaderRight, BoxLayout.X_AXIS));

		JPanel panelInfoCenter = new JPanel();
		panelInfoCenter.setBorder(new EmptyBorder(20, 25, 20, 25));
		panelRightCenter.add(panelInfoCenter, BorderLayout.CENTER);
		panelInfoCenter.setLayout(null);

		JLabel lblNombre = new JLabel("Nombre :");
		lblNombre.setBounds(10, 60, 58, 14);
		lblNombre.setAlignmentY(0.0f);
		lblNombre.setForeground(new Color(0, 100, 0));
		lblNombre.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblNombre);

		JLabel lblNombreValor = new JLabel(musicoSeleccionado.getNombre());
		lblNombreValor.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNombreValor.setBounds(110, 58, 200, 16);
		lblNombre.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblNombreValor);

		JLabel lblGénero = new JLabel("Género :");
		lblGénero.setBounds(10, 93, 58, 14);
		lblGénero.setAlignmentY(0.0f);
		lblGénero.setForeground(new Color(0, 100, 0));
		lblGénero.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblGénero);

		JLabel lblGeneroValor = new JLabel(musicoSeleccionado.getGenero());
		lblGeneroValor.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblGeneroValor.setBounds(110, 92, 200, 16);
		panelInfoCenter.add(lblGeneroValor);

		JLabel lblDescripción = new JLabel("Descripción :");
		lblDescripción.setBounds(10, 128, 88, 10);
		lblDescripción.setAlignmentY(0.0f);
		lblDescripción.setForeground(new Color(0, 100, 0));
		lblDescripción.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblDescripción);

		JLabel lblDescripcionValor = new JLabel(musicoSeleccionado.getDescripcion());
		lblDescripcionValor.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblGeneroValor.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblDescripcionValor.setBounds(110, 118, 200, 30);
		panelInfoCenter.add(lblDescripcionValor);

		JLabel lblInformaciónArtista = new JLabel("Información del artista");
		lblInformaciónArtista.setBounds(0, 21, 157, 18);
		lblInformaciónArtista.setForeground(new Color(0, 100, 0));
		lblInformaciónArtista.setFont(new Font("Arial", Font.BOLD, 15));
		panelInfoCenter.add(lblInformaciónArtista);

		JPanel panelFoto = new JPanel();
		panelFoto.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelFoto.setBounds(0, 215, 300, 239);
		panelFoto.setLayout(new BorderLayout(0, 0));
		panelInfoCenter.add(panelFoto);

		JPanel panelHeaderFoto = new JPanel();
		panelHeaderFoto.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelFoto.add(panelHeaderFoto, BorderLayout.NORTH);
		panelHeaderFoto.setLayout(new BoxLayout(panelHeaderFoto, BoxLayout.X_AXIS));

		JLabel lblFoto = new JLabel("Foto del Artista");
		lblFoto.setForeground(new Color(0, 100, 0));

		lblFoto.setFont(new Font("Arial", Font.BOLD, 15));
		panelHeaderFoto.add(lblFoto);

		JLabel lblImage = new JLabel("");

		lblImage.setHorizontalAlignment(SwingConstants.CENTER);

		String ruta = "/images/artistas/" + musicoSeleccionado.getImagen();

		if (VentanaArtista.class.getResource(ruta) != null) {
			ImageIcon icon = new ImageIcon(VentanaArtista.class.getResource(ruta));

			Image img = icon.getImage();
			Image imgEscalada = img.getScaledInstance(220, 220, Image.SCALE_SMOOTH);

			lblImage.setIcon(new ImageIcon(imgEscalada));
		} else {
			lblImage.setText("Imagen no disponible");
		}

		panelFoto.add(lblImage, BorderLayout.CENTER);

	}

	public Controlador getControlador() {
		return controlador;
	}

	public void setControlador(Controlador controlador) {
		this.controlador = controlador;
	}

	public Musico getMusicoSeleccionado() {
		return musicoSeleccionado;
	}

	public void setMusicoSeleccionado(Musico musicoSeleccionado) {
		this.musicoSeleccionado = musicoSeleccionado;
	}
}

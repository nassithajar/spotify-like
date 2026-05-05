package Vista.ClienteVentanas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.List;
import java.awt.ScrollPane;
import java.awt.Toolkit;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import Controlador.Controlador;
import Modelo.POO.Album;

public class VentanaAlbum extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Controlador controlador;
	private Album albumSeleccionado;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Controlador controlador=new Controlador();
					Album album =new Album();
					VentanaAlbum frame = new VentanaAlbum(controlador,album );
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 * @param albumSeleccionado 
	 * @param controlador 
	 */
	public VentanaAlbum(Controlador controlador, Album albumSeleccionado) {
		this.controlador = controlador;
		this.albumSeleccionado = albumSeleccionado;
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Ventana Album");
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

		JLabel LabelTitulo = new JLabel("INFORMACION DEL ALBUM");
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
		
		//LEFT PANEL
		JPanel panelLeft = new JPanel();
		panelLeft.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelLeft.setOpaque(false);
		panelLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
		panelFooter.add(panelLeft, BorderLayout.WEST);

		JButton btnAtras = new JButton("Atras");
		btnAtras.addActionListener(e -> {
			new VentanaArtista(controlador, albumSeleccionado.getArtista()).setVisible(true);
			dispose();
		});
		btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
		btnAtras.setForeground(new Color(51, 153, 0));
		btnAtras.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/iconAtras (1).png")));
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelLeft.add(btnAtras);
		
		//RIGHT PANEL
		JPanel panelRight = new JPanel();
		panelRight.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelRight.setOpaque(false);
		panelFooter.add(panelRight, BorderLayout.EAST);
		panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));
		
		
		JButton btnPerfil = new JButton("Perfil");
		btnPerfil.addActionListener(e -> {
			new VentanaPerfil(controlador).setVisible(true);
			dispose();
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
		
		JLabel lblDiscografía = new JLabel("Lista de canciones:");
		lblDiscografía.setAlignmentY(Component.TOP_ALIGNMENT);
		lblDiscografía.setAlignmentX(Component.RIGHT_ALIGNMENT);
		lblDiscografía.setForeground(new Color(0, 100, 0));
		lblDiscografía.setFont(new Font("Arial", Font.BOLD, 15));
		panelHeaderLeftCenter.add(lblDiscografía);
		
		ScrollPane scrollPane = new ScrollPane();
		panelLeftCenter.add(scrollPane, BorderLayout.CENTER);
		
		List list = new List();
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
		
		
		JLabel lblGénero = new JLabel("Género :");
		lblGénero.setBounds(10, 85, 58, 14);
		lblGénero.setAlignmentY(0.0f);
		lblGénero.setForeground(new Color(0, 100, 0));
		lblGénero.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblGénero);
		
		JLabel lblAño = new JLabel("Año :");
		lblAño.setBounds(10, 110, 46, 14);
		lblAño.setAlignmentY(0.0f);
		lblAño.setForeground(new Color(0, 100, 0));
		lblAño.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblAño);
		
		JLabel lblDescripción = new JLabel("Descripción :");
		lblDescripción.setBounds(10, 137, 88, 10);
		lblDescripción.setAlignmentY(0.0f);
		lblDescripción.setForeground(new Color(0, 100, 0));
		lblDescripción.setFont(new Font("Arial", Font.BOLD, 12));
		panelInfoCenter.add(lblDescripción);
		
		
		JLabel lblInformaciónArtista = new JLabel("Información del álbum");
		lblInformaciónArtista.setBounds(0, 21, 157, 18);
		lblInformaciónArtista.setForeground(new Color(0, 100, 0));
		lblInformaciónArtista.setFont(new Font("Arial", Font.BOLD, 15));
		panelInfoCenter.add(lblInformaciónArtista);
		
		JPanel panelFoto = new JPanel();
		panelFoto.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelFoto.setBounds(0, 215, 300, 239);
		panelInfoCenter.add(panelFoto);
		panelFoto.setLayout(new BorderLayout(0, 0));
		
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
		lblImage.setIcon(new ImageIcon(VentanaArtista.class.getResource("/images/artistas/Artista (1).jpg")));
		panelFoto.add(lblImage, BorderLayout.CENTER);
	}

}

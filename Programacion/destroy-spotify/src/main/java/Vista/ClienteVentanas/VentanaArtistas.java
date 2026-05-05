package Vista.ClienteVentanas;

import java.awt.BorderLayout;
import java.awt.Color;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;

import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import Controlador.Controlador;
import Modelo.POO.Musico;

import javax.swing.JList;


public class VentanaArtistas extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Controlador controlador;
	private ArrayList<Musico> musicos;
	private JList<String> list;
	private DefaultListModel<String> modeloArtistas;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Controlador controlador=new Controlador();
					VentanaArtistas frame = new VentanaArtistas(controlador);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 * @param controlador 
	 */
	public VentanaArtistas(Controlador controlador) {
		this.controlador = controlador;
		this.musicos = controlador.getMusicos();
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Ventana Artistas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 612, 579);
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

		JLabel LabelTitulo = new JLabel("DESCUBRIR ARTISTAS");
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
		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new VentanaMenu(controlador).setVisible(true);
				dispose();
			}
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
		
		//Center Panel
		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(0, 50, 0, 50));
		panelCentro.setBackground(new Color(240, 240, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));
		
		JPanel panelHeaderCenter = new JPanel();
		panelHeaderCenter.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelHeaderCenter.setOpaque(false);
		panelHeaderCenter.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		panelCentro.add(panelHeaderCenter, BorderLayout.NORTH);
		
		JLabel lblTutuloArtistas = new JLabel("Lista de artistas (número de reproducciones)");
		lblTutuloArtistas.setFont(new Font("Arial", Font.BOLD, 15));
		lblTutuloArtistas.setForeground(new Color(0, 100, 0));
		panelHeaderCenter.add(lblTutuloArtistas);
		
		JPanel PanelFooterCenter = new JPanel();
		PanelFooterCenter.setBorder(new EmptyBorder(0, 0, 0, 0));
		PanelFooterCenter.setOpaque(false);
		panelCentro.add(PanelFooterCenter, BorderLayout.SOUTH);
		
		JLabel lblInformacion = new JLabel("Haz clic en un artista para ver sus álbumes e información");
		lblInformacion.setForeground(new Color(0, 100, 0));
		lblInformacion.setFont(new Font("Arial", Font.BOLD, 15));
		PanelFooterCenter.add(lblInformacion);
		
		modeloArtistas = new DefaultListModel<String>();
		cargarArtistas();
		
		list = new JList<String>(modeloArtistas);
		list.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					abrirArtistaSeleccionado();
				}
			}
		});
		list.setFont(new Font("Arial", Font.BOLD, 14));
		list.setForeground(new Color(46, 100, 46));
		list.setFixedCellHeight(35);
		list.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		
		JScrollPane scrollPane = new JScrollPane(list);
		scrollPane.setBorder(new LineBorder(new Color(0, 100, 0)));
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

		panelCentro.add(scrollPane, BorderLayout.CENTER);

	}
	
	/**
	 * Carga los músicos en el modelo de la lista.
	 */
	private void cargarArtistas() {
		if (musicos == null || musicos.isEmpty()) {
			modeloArtistas.addElement("No hay artistas disponibles");
		} else {
			for (Musico m : musicos) {
				int reproducciones = controlador.getReproduccionesArtista(m.getIdArtista());
				modeloArtistas.addElement(m.getNombre() + " (" + reproducciones + " reproducciones)");
			}
		}
	}

	/**
	 * Abre la ventana de detalle del artista seleccionado.
	 */
	private void abrirArtistaSeleccionado() {
		int index = list.getSelectedIndex();

		if (index >= 0 && index < musicos.size()) {
			Musico musicoSeleccionado = musicos.get(index);
			new VentanaArtista(controlador, musicoSeleccionado).setVisible(true);
			dispose();
		}
	}

}

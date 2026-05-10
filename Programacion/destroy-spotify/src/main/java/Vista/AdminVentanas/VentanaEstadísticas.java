package Vista.ClienteVentanas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.DefaultComboBoxModel;

public class VentanaEstadísticas extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private DefaultTableModel modelo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaEstadísticas frame = new VentanaEstadísticas("Top Escuchados");
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public VentanaEstadísticas(String tipo) {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Ventana Estadísticas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(960, 800);
		setResizable(false);
		setLocationRelativeTo(null);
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

		JLabel LabelTitulo = new JLabel("ESTADISTICAS");
		LabelTitulo.setText(tipo.toUpperCase());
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

		JLabel LabeliconUser = new JLabel("Hajar");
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
		btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
		btnPerfil.setForeground(new Color(51, 153, 0));
		btnPerfil.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelRight.add(btnPerfil);

		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(0, 0, 0, 0));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

		JPanel panelFiltros = new JPanel();
		panelFiltros.setBorder(new EmptyBorder(20, 20, 10, 20));
		panelFiltros.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 5));
		panelCentro.add(panelFiltros, BorderLayout.NORTH);

		JLabel lblFiltrar = new JLabel("Filtrar por:");
		lblFiltrar.setFont(new Font("Arial", Font.BOLD, 15));
		lblFiltrar.setForeground(new Color(0, 100, 0));
		panelFiltros.add(lblFiltrar);

		JLabel lblSemana = new JLabel("Semana:");
		lblSemana.setFont(new Font("Arial", Font.BOLD, 15));
		lblSemana.setForeground(new Color(0, 100, 0));
		panelFiltros.add(lblSemana);

		JComboBox<String> comboSemana = new JComboBox<>();
		comboSemana.setFont(new Font("Arial", Font.BOLD, 10));
		comboSemana.setForeground(new Color(0, 100, 0));
		comboSemana.setModel(new DefaultComboBoxModel<>(new String[] { "Todos", "Enero", "Febrero", "Marzo" }));
		comboSemana.setPreferredSize(new Dimension(110, 30));
		panelFiltros.add(comboSemana);

		JLabel lblMes = new JLabel("Mes:");
		lblMes.setFont(new Font("Arial", Font.BOLD, 15));
		lblMes.setForeground(new Color(0, 100, 0));
		panelFiltros.add(lblMes);

		JComboBox<String> comboMes = new JComboBox<>();
		comboMes.setFont(new Font("Arial", Font.BOLD, 10));
		comboMes.setForeground(new Color(0, 100, 0));
		comboMes.setModel(new DefaultComboBoxModel<>(new String[] { "Todos", "Enero", "Febrero", "Marzo" }));
		comboMes.setPreferredSize(new Dimension(110, 30));
		panelFiltros.add(comboMes);

		JLabel lblAnio = new JLabel("Año:");
		lblAnio.setFont(new Font("Arial", Font.BOLD, 15));
		lblAnio.setForeground(new Color(0, 100, 0));
		panelFiltros.add(lblAnio);

		JComboBox<String> comboAnio = new JComboBox<String>();
		comboAnio.setFont(new Font("Arial", Font.BOLD, 10));
		comboAnio.setForeground(new Color(0, 100, 0));
		comboAnio.setModel(new DefaultComboBoxModel<>(new String[] { "Todos", "2023", "2023", "2023" }));
		comboAnio.setPreferredSize(new Dimension(110, 30));
		panelFiltros.add(comboAnio);

		JLabel lblExportar = new JLabel("Exportar a Fichero");
		lblExportar.setIcon(new ImageIcon(VentanaReproduccion.class.getResource("/images/icones/exportar.png")));
		lblExportar.setFont(new Font("Arial", Font.BOLD, 15));
		lblExportar.setForeground(new Color(0, 100, 0));
		lblExportar.setHorizontalAlignment(SwingConstants.RIGHT);
		panelFiltros.add(Box.createHorizontalStrut(30));
		panelFiltros.add(lblExportar);

		JPanel panelCardsCenter = new JPanel();
		panelCardsCenter.setBorder(new EmptyBorder(20, 20, 20, 20));
		panelCentro.add(panelCardsCenter, BorderLayout.CENTER);
		panelCardsCenter.setLayout(new BoxLayout(panelCardsCenter, BoxLayout.Y_AXIS));

		JPanel panelTabla = new JPanel();
		panelTabla.setBorder(new LineBorder(new Color(0, 128, 0)));
		panelTabla.setBackground(new Color(240, 240, 240));
		panelTabla.setPreferredSize(new Dimension(750, 450));
		panelTabla.setMaximumSize(new Dimension(750, 450));
		panelTabla.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelTabla.setLayout(new BorderLayout(0, 0));
		panelCardsCenter.add(panelTabla);

		String[] columnas = { "Posicion", "Artista", "Cancion", "Reproducciones" };

		modelo = new DefaultTableModel(columnas, 0) {
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		JTable tabla = new JTable(modelo);
		tabla.setRowHeight(30);
		tabla.setFont(new Font("Arial", Font.PLAIN, 14));
		tabla.setForeground(Color.BLACK);
		tabla.setBackground(Color.WHITE);
		tabla.setGridColor(new Color(0, 128, 0));
		tabla.setSelectionBackground(new Color(153, 204, 153));
		tabla.setSelectionForeground(Color.BLACK);

		JTableHeader headerTabla = tabla.getTableHeader();
		headerTabla.setFont(new Font("Arial", Font.BOLD, 14));
		headerTabla.setForeground(new Color(0, 100, 0));
		headerTabla.setBackground(new Color(220, 240, 220));

		JScrollPane scrollPane = new JScrollPane(tabla);
		scrollPane.setBorder(null);
		scrollPane.getViewport().setBackground(Color.WHITE);
		panelTabla.add(scrollPane, BorderLayout.CENTER);
		
		cargarDatos(tipo);

	}

	private void cargarDatos(String tipo) {

	    modelo.setRowCount(0);  

	    if (tipo.equals("Top Escuchados")) {
	        modelo.addRow(new Object[]{"1", "Aitana", "Mon Amour", "250.366"});
	        modelo.addRow(new Object[]{"2", "Quevedo", "Columbia", "198.452"});
	    }

	    else if (tipo.equals("Top Podcast")) {
	        modelo.addRow(new Object[]{"1", "Podcast 1", "Episodio 1", "150.000"});
	        modelo.addRow(new Object[]{"2", "Podcast 2", "Episodio 2", "120.000"});
	    }

	    else if (tipo.equals("Top Playlist")) {
	        modelo.addRow(new Object[]{"1", "Chill Mix", "20 canciones", "80.000"});
	    }

	    else if (tipo.equals("Top Gestores")) {
	        modelo.addRow(new Object[]{"1", "Admin", "-", "999"});
	    }
	}

}

package Vista.ClienteVentanas;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import Controlador.Controlador;
import Modelo.POO.*;
import Modelo.POO.enums.*;
import Modelo.POO.excepciones.*;

public class VentanaGestionPlaylist extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JList<String> listPlaylists;
	private DefaultListModel<String> modeloPlaylists;
	private JButton btnNueva;
	private JButton btnBorrar;
	private JButton btnImportar;
	private JButton btnExportar;
	private JButton btnFavoritos ;
	private Controlador controlador;
	private ArrayList<Playlist> lstPlaylists;

	/**
	 * Constructor con Controlador. Inicializa y construye todos los componentes visuales.
	 *
	 * @param controlador controlador compartido
	 */
	public VentanaGestionPlaylist(Controlador controlador) {
		this.controlador = controlador;
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaMenu.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Mis Playlists");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 850, 750);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

//CABECERA ---------------------------------------------------------------------
		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel lblTitulo = new JLabel("MIS PLAYLISTS");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo);

		JLabel lblIconMusic = new JLabel("");
		lblIconMusic.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/music.png")));
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		String nombreUsuario = "Usuario";
			if(controlador.getUsuarioActivo() !=null){
				nombreUsuario = controlador.getUsuarioActivo().getNombre();
			}

		JLabel lblIconUser = new JLabel(nombreUsuario);
		lblIconUser.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconUser, BorderLayout.EAST);

// FOOTER --------------------------------------------------------------------------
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

		//Atras
		JButton btnAtras = new JButton("Atras");
		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VentanaMenu ventanaMenu = new VentanaMenu(controlador);
				ventanaMenu.setVisible(true);
				dispose();
			}
		});
		btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
		btnAtras.setForeground(new Color(51, 153, 0));
		btnAtras.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/iconAtras (1).png")));
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelLeft.add(btnAtras);

		JPanel panelFooterRight = new JPanel();
		panelFooterRight.setOpaque(false);
		panelFooter.add(panelFooterRight, BorderLayout.EAST);
		panelFooterRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));

		//Perfil
		JButton btnPerfil = new JButton("Perfil");
		btnPerfil.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarPerfil();
			}
		});
		btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
		btnPerfil.setForeground(new Color(51, 153, 0));
		btnPerfil.setIcon(new ImageIcon(VentanaMenu.class.getResource("/images/icones/profil.png")));
		btnPerfil.setPreferredSize(new Dimension(135, 35));
		panelFooterRight.add(btnPerfil);

// CENTRO ------------------------------------------------------------------------------------
		JPanel panelCentro = new JPanel(new GridLayout(1, 2, 15, 0));
		panelCentro.setBackground(new Color(240, 240, 240));
		panelCentro.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
		contentPane.add(panelCentro, BorderLayout.CENTER);

		JPanel panelIzquierda = new JPanel(new BorderLayout(0, 5));
		panelIzquierda.setOpaque(false);
		panelCentro.add(panelIzquierda);

		modeloPlaylists = new DefaultListModel<>();
		listPlaylists = new JList<>(modeloPlaylists);
		listPlaylists.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent evento) {
				if(evento.getClickCount() == 2){
					int indice = listPlaylists.getSelectedIndex();
					if(indice >= 0 && indice < lstPlaylists.size()){
						VentanaPlaylist ventanaPlaylist = new VentanaPlaylist(controlador, lstPlaylists.get(indice));
						ventanaPlaylist.setVisible(true);
						dispose();
					}
				}
			}
		});
		listPlaylists.setFont(new Font("Arial", Font.PLAIN, 13));
		listPlaylists.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		JScrollPane scroll = new JScrollPane(listPlaylists);
		scroll.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
		panelIzquierda.add(scroll, BorderLayout.CENTER);

		JPanel panelDerecha = new JPanel();
		panelDerecha.setOpaque(false);
		panelDerecha.setLayout(new GridLayout(5, 1, 0, 15));
		panelDerecha.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
		panelCentro.add(panelDerecha);

		Dimension dimBtn = new Dimension(160, 40);

		btnNueva = new JButton("Crear nueva");
		btnNueva.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				crearNueva();
			}
		});
		btnNueva.setFont(new Font("Arial", Font.BOLD, 14));
		btnNueva.setForeground(new Color(51, 153, 0));
		btnNueva.setPreferredSize(dimBtn);

		btnBorrar = new JButton("Borrar playlist");
		btnBorrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				borrarSeleccionada();
			}
		});
		btnBorrar.setFont(new Font("Arial", Font.BOLD, 14));
		btnBorrar.setForeground(new Color(51, 153, 0));
		btnBorrar.setPreferredSize(dimBtn);

		btnImportar = new JButton("Importar");
		btnImportar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				importarDesdeFichero();
			}
		});
		btnImportar.setFont(new Font("Arial", Font.BOLD, 14));
		btnImportar.setForeground(new Color(51, 153, 0));
		btnImportar.setPreferredSize(dimBtn);

		btnExportar = new JButton("Exportar");
		btnExportar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				exportarAFichero();
			}
		});
		btnExportar.setFont(new Font("Arial", Font.BOLD, 14));
		btnExportar.setForeground(new Color(51, 153, 0));
		btnExportar.setPreferredSize(dimBtn);

		btnFavoritos = new JButton("Favoritos");
		btnFavoritos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				ArrayList<Cancion > cancionesfavoritas = controlador.getCancionesFavoritas();
				Playlist playlistFavoritos = new Playlist();
				playlistFavoritos.setTitulo("Favoritos");
				playlistFavoritos.setCanciones(cancionesfavoritas);
				
				VentanaPlaylist ventanaPlaylist = new VentanaPlaylist(controlador, playlistFavoritos);
				ventanaPlaylist.setVisible(true);
				dispose();
			}
		});
		btnFavoritos.setFont(new Font("Arial", Font.BOLD, 14));
		btnFavoritos.setForeground(new Color(51, 153, 0));
		btnFavoritos.setPreferredSize(dimBtn);

		panelDerecha.add(btnNueva);
		panelDerecha.add(btnBorrar);
		panelDerecha.add(btnImportar);
		panelDerecha.add(btnExportar);
		panelDerecha.add(btnFavoritos);

		recargarPlaylists();	
	}
	
	/**
	 * Recarga la lista de playlists del usuario activo.
	 */
	private void recargarPlaylists() {
		lstPlaylists = (ArrayList<Playlist>) controlador.getPlaylistsUsuario();
		modeloPlaylists.clear();
		
		for(Playlist playlist : lstPlaylists){
			int numCanciones = 0;
			if(playlist.getCanciones() !=null){
				numCanciones = playlist.getCanciones().size();
			}
			modeloPlaylists.addElement(playlist.getTitulo() + " (" + numCanciones + " canciones)");
		}
	}

	/**
	 * Crea una nueva playlist pidiendo el nombre al usuario.
	 */
	private void crearNueva() {
		String titulo = JOptionPane.showInputDialog(this,"Nombre de la nueva playlist:", "Crear playlist",JOptionPane.PLAIN_MESSAGE);

		if(titulo !=null && !titulo.isBlank()){
			try{
				boolean resultado = controlador.crearPlaylist(titulo.trim());
				
				if(resultado){
					JOptionPane.showMessageDialog(this, "Playlist creada");
					recargarPlaylists();
				}else{
					JOptionPane.showMessageDialog(this, "No se pudo crear la playlist","Error", JOptionPane.ERROR_MESSAGE);
				}
			} catch(LimiteFreeException ex){
				JOptionPane.showMessageDialog(this, ex.getMessage(),"Limite FREE", JOptionPane.WARNING_MESSAGE);
			}
		}
	}

	/**
	 * Borra la playlist seleccionada en la lista.
	 */
	private void borrarSeleccionada() {
		int indice = listPlaylists.getSelectedIndex();
		
		if(indice< 0 || indice >=lstPlaylists.size()){
			JOptionPane.showMessageDialog(this, "Selecciona una playlist");
		}else{
			Playlist playlist = lstPlaylists.get(indice);
			int confirmacion = JOptionPane.showConfirmDialog(this,"Seguro que quieres borrar la playlist \"" + playlist.getTitulo() + "\"?",
																	"Confirmar borrado", JOptionPane.YES_NO_OPTION);
			if(confirmacion ==JOptionPane.YES_OPTION){
				if(controlador.borrarPlaylist(playlist.getIdPlaylist())){
					recargarPlaylists();
				}else{
					JOptionPane.showMessageDialog(this, "No se pudo borrar","Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		}
	}

	/**
	 * Importa todas las playlists desde un fichero seleccionado por el usuario.
	 */
	private void importarDesdeFichero() {
		JFileChooser chooser = new JFileChooser();
		int resultado = chooser.showOpenDialog(this);
		
		if(resultado ==JFileChooser.APPROVE_OPTION){
			File fichero = chooser.getSelectedFile();
			int confirmacion = JOptionPane.showConfirmDialog(this,"Esto borrara todas tus playlists actuales. Continuar?",
															"Confirmar importar", JOptionPane.YES_NO_OPTION);
			if(confirmacion ==JOptionPane.YES_OPTION){
				try {
					controlador.importarPlaylists(fichero.getAbsolutePath());
					JOptionPane.showMessageDialog(this, "Playlists importadas correctamente");
					recargarPlaylists();
					
				}catch(LimiteFreeException ex){
					JOptionPane.showMessageDialog(this,"Importado parcialmente: " + ex.getMessage(),"Limite FREE", JOptionPane.WARNING_MESSAGE);
					recargarPlaylists();
					
				}catch(IOException ex){
					JOptionPane.showMessageDialog(this, "Error al importar: " + ex.getMessage(),"Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		}
	}

	/**
	 * Exporta todas las playlists del usuario a un fichero seleccionado por el usuario.
	 */
	private void exportarAFichero() {
		JFileChooser chooser = new JFileChooser();
		chooser.setDialogTitle("Guardar playlists");
		chooser.setSelectedFile(new File("mis_playlists_" + LocalDate.now() + ".txt"));
		chooser.setFileFilter(new FileNameExtensionFilter("Archivos de texto (*.txt)", "txt"));

		int resultado = chooser.showSaveDialog(this);
		if(resultado ==JFileChooser.APPROVE_OPTION){
			File fichero =chooser.getSelectedFile();
			String ruta = fichero.getAbsolutePath();
			
			if(!ruta.endsWith(".txt")){
				ruta += ".txt";
			}
			try{
				controlador.exportarPlaylists(ruta);
				JOptionPane.showMessageDialog(this,"Playlists exportadas correctamente a:\n" + ruta,"Exito", JOptionPane.INFORMATION_MESSAGE);
			} catch(IOException ex){
				JOptionPane.showMessageDialog(this,"Error al exportar:\n" + ex.getMessage(),"Error", JOptionPane.ERROR_MESSAGE);
			}
		}
	}
	
	/**
	 * Muestra el perfil del Usuario activo.
	 */
	private void mostrarPerfil() {
		String mensaje;
		String titulo;
		int tipo;

		Cliente cliente = controlador.getClienteActivo();
		if(cliente == null){
			mensaje = "Perfil de Administrador\nUsuario: " + controlador.getUsuarioActivo().getUsername();
			titulo = "Perfil";
			tipo = JOptionPane.INFORMATION_MESSAGE;
		}else{
			String tipoCliente = "FREE";
			if(cliente.getTipo() == TipoUsuario.PREMIUM){
				tipoCliente = "PREMIUM";
			}
			mensaje = "Nombre: " + cliente.getNombre() + " " + cliente.getApellido() + "\n"
					+ "Usuario: " + cliente.getUsername() + "\n"
					+ "Idioma: " + cliente.getIdioma() + "\n"
					+ "Tipo: " + tipoCliente;
			titulo = "Perfil";
			tipo = JOptionPane.INFORMATION_MESSAGE;
		}
		JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
	}

}
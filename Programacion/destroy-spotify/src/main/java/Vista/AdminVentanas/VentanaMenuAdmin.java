package Vista.AdminVentanas;

import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import Controlador.Controlador;
import Modelo.POO.Cliente;
import Modelo.POO.Usuario;
import Modelo.POO.enums.TipoUsuario;
import Vista.ClienteVentanas.*;
import java.awt.*;

public class VentanaMenuAdmin extends JFrame {

	private static final long serialVersionUID = 1L ;
	private  JPanel contentPane;

	private Controlador controlador ;
	
	public VentanaMenuAdmin(Controlador controlador) {
		 this(); 
		this.controlador = controlador;
		if (controlador != null && controlador.getUsuarioActivo() != null) {      // Mostrar el nombre del admin activo en la cabecera
			 setTitle("Menu Administrador - " + controlador.getUsuarioActivo().getUsername());
		}
	}

	public VentanaMenuAdmin() {
		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));

		try{
			setIconImage(Toolkit.getDefaultToolkit().getImage(
				VentanaMenuAdmin.class.getResource("/images/icones/iconoMusic.png")));
		} catch(Exception e) {
			System.out.println("Icono no encontrado") ;
		}

		setTitle("Menu Administrador");
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 612, 505);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

//CABECERA -----------------------------------------------------------------
		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel lblTitulo = new JLabel("MENU ADMINISTRADOR");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		
		panelHeader.add(lblTitulo, BorderLayout.CENTER);

		JLabel lblIconMusic = new JLabel("");
		try {
			lblIconMusic.setIcon(new ImageIcon(
				VentanaMenuAdmin.class.getResource("/images/icones/music.png")));
		}catch (Exception e) {
			
		}
		lblIconMusic.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		JLabel lblIconUser = new JLabel("Admin");
		try {
			lblIconUser.setIcon(new ImageIcon(
				VentanaMenuAdmin.class.getResource("/images/icones/profil.png")));
		} catch(Exception e) {
			
		}
		lblIconUser.setHorizontalAlignment(SwingConstants.CENTER);
		lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconUser, BorderLayout.EAST);

//FOOTER -------------------------------------------------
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
		try {
			btnAtras.setIcon(new ImageIcon(
				VentanaMenuAdmin.class.getResource("/images/icones/iconAtras (1).png")));
		}catch (Exception e) {
			
		}
		btnAtras.setPreferredSize(new Dimension(135, 35));
		btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
		panelLeft.add(btnAtras);

		//Perfil ---
		JPanel panelRight = new JPanel();
        panelRight.setOpaque(false);
        panelFooter.add(panelRight, BorderLayout.EAST);
        panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));

        JButton btnPerfil = new JButton("Perfil");
        btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
        btnPerfil.setForeground(new Color(51, 153, 0));
        try {
            btnPerfil.setIcon(new ImageIcon(
                VentanaMenu.class.getResource("/images/icones/profil.png")));
        } catch (Exception e) {}
        btnPerfil.setPreferredSize(new Dimension(135, 35));
        panelRight.add(btnPerfil);

//CENTRO ---------------------------------------------------------------------------------------------------------
		JPanel panelCentro = new JPanel();
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

		JPanel panelCards = new JPanel();
		panelCards.setBackground(new Color(240, 240, 240));
		panelCentro.add(panelCards, BorderLayout.CENTER);
		panelCards.setLayout(new GridLayout(3, 1, 20, 20));
		panelCards.setBorder(BorderFactory.createEmptyBorder(40, 120, 40, 120));

		JPanel panelMusica      = crearTarjeta("/images/icones/iconoMusic.png",    "Gestionar musica");
		JPanel panelPodcast     = crearTarjeta("/images/icones/iconoPodcast.png",  "Gestionar podcast");
		JPanel panelEstadisticas= crearTarjeta("/images/icones/iconoPlaylist.png", "Estadisticas");

		panelCards.add(panelMusica);
		panelCards.add(panelPodcast);
		panelCards.add(panelEstadisticas);

//EVENTOS -------------------------------------------------------------------------------------------------
		btnPerfil.addActionListener(e -> mostrarPerfil());
		/**
		 * Atras cierra sesion y vuelve al login) 
		 */
		btnAtras.addActionListener(e -> {
			if (controlador != null) {
				controlador.cerrarSesion();
				new VentanaLogin(controlador).setVisible(true);
			}
			dispose();
		});
	
		 panelMusica.addMouseListener(new MouseAdapter() {
			@Override 
			public void mouseClicked(MouseEvent e) {
				new VentanaGestionMusica(controlador).setVisible(true); // pasar Controlador + cerrar al avanzar)
				dispose();
				
			}
			@Override 
			public void mouseEntered(MouseEvent e) {
				panelMusica.setBackground(new Color(220, 245, 220));
			}
			@Override 
			public void mouseExited(MouseEvent e) {
				panelMusica.setBackground(new Color(245, 255, 250));
			}
		 }) ;

		panelPodcast.addMouseListener(new MouseAdapter() {
			@Override 
			public void mouseClicked(MouseEvent e) {
				new VentanaGestionPodcast(controlador).setVisible(true);
				 dispose();
			}
			@Override 
			public void mouseEntered(MouseEvent e) {
				panelPodcast.setBackground(new Color(220, 245, 220));
			}
			@Override 
			public void mouseExited(MouseEvent e) {
			  panelPodcast.setBackground(new Color(245, 255, 250));
			}
		}) ;

		panelEstadisticas.addMouseListener(new MouseAdapter() {
		
		
			@Override
			public void mouseClicked(MouseEvent e) {
				new VentanaMenuEstadisticas().setVisible(true);
				dispose();
			}
		
			@Override
			public void mouseEntered(MouseEvent e) {
				panelEstadisticas.setBackground(new Color(220, 245, 220));
			}
			@Override
			public void mouseExited(MouseEvent e) {
				panelEstadisticas.setBackground(new Color(245, 255, 250));
			}
		 });
	}
	
/*
 * Crea una tarjeta clickable con icono, texto y flecha.
 */
	private JPanel crearTarjeta(String rutaIcono, String texto) {
		JPanel panel = new JPanel(new BorderLayout(0, 0));
		panel.setBackground(new Color(245, 255, 250));
		panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panel.setCursor(new Cursor(Cursor.HAND_CURSOR));

		JLabel lblIcono = new JLabel("");
		try {
			lblIcono.setIcon(new ImageIcon(
			VentanaMenuAdmin.class.getResource(rutaIcono)));
		}catch (Exception e ){
			
		}
		panel.add(lblIcono, BorderLayout.WEST);

		JLabel lblTexto = new JLabel(texto);
		lblTexto.setForeground(new Color(51, 153, 102));
		lblTexto.setFont(new Font("Arial", Font.BOLD, 16));
		lblTexto.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(lblTexto, BorderLayout.CENTER);

		JLabel lblFlecha = new JLabel(">");
		lblFlecha.setForeground(new Color(51, 153, 51));
		lblFlecha.setFont(new Font("Arial", Font.BOLD, 18));
		panel.add(lblFlecha, BorderLayout.EAST);

	return panel;
	}
	
	/*
	 * mostrar Perfil activo
	 */
	 private void mostrarPerfil() {
		    if (controlador == null || controlador.getUsuarioActivo() == null) {
		        JOptionPane.showMessageDialog(this, 
		            "No hay sesión activa",
		            "Error", JOptionPane.ERROR_MESSAGE);
		        return;
		    } 
		    Usuario admin = controlador.getUsuarioActivo();
		   
		    JOptionPane.showMessageDialog(this,
		        "Usuario: " + admin.getUsername() + "\n" +
		        "Nombre: " + admin.getNombre() + " " + admin.getApellido() + "\n" +
		        "Idioma: " + admin.getIdioma() + "\n" +
		        "Tipo: ADMINISTRADOR\n\n" +
		        "",
		        "Perfil de Administrador",
		        JOptionPane.INFORMATION_MESSAGE);
	 }
	 
}

package Vista.ClienteVentanas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import Controlador.Controlador;
import Modelo.POO.Usuario;
import Modelo.POO.enums.TipoUsuario;
import Modelo.POO.excepciones.LoginIncorrectoException;
import Vista.AdminVentanas.VentanaMenuAdmin;

public class VentanaLogin extends JFrame {
//Usuario => koldo, password => 123
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtUsuario;
	private JPasswordField txtPassword;
	private JComboBox<String> cmbTipo;
	private JButton btnLogin;
	private JButton btnRegistrar;

	private Controlador controlador;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Controlador c = new Controlador();
					VentanaLogin frame = new VentanaLogin(c);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public VentanaLogin(Controlador controlador) {
		this.controlador = controlador;

		setFont(new Font("Dialog", Font.BOLD, 14));
		setForeground(new Color(0, 102, 0));
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(VentanaLogin.class.getResource("/images/icones/iconoMusic.png")));
		setTitle("Inicio de Sesion");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 612, 505);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		// CABECERA
		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(new Color(46, 139, 87));
		panelHeader.setPreferredSize(new Dimension(0, 70));
		contentPane.add(panelHeader, BorderLayout.NORTH);
		panelHeader.setLayout(new BorderLayout(0, 0));

		JLabel lblTitulo = new JLabel("INICIO DE SESION");
		lblTitulo.setForeground(new Color(240, 248, 255));
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
		lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblTitulo, BorderLayout.CENTER);

		JLabel lblIconMusic = new JLabel("");
		lblIconMusic.setIcon(new ImageIcon(VentanaLogin.class.getResource("/images/icones/music.png")));
		lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconMusic, BorderLayout.WEST);

		JLabel lblIconUser = new JLabel("");
		lblIconUser.setIcon(new ImageIcon(VentanaLogin.class.getResource("/images/icones/profil.png")));
		lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelHeader.add(lblIconUser, BorderLayout.EAST);

		// PIE
		JPanel panelFooter = new JPanel();
		panelFooter.setBackground(new Color(153, 204, 153));
		panelFooter.setPreferredSize(new Dimension(0, 70));
		panelFooter.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
		panelFooter.setLayout(new BorderLayout(0, 0));
		contentPane.add(panelFooter, BorderLayout.SOUTH);

		JPanel panelLeft = new JPanel();
		panelLeft.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelLeft.setOpaque(false);
		panelLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
		panelFooter.add(panelLeft, BorderLayout.WEST);

		btnLogin = new JButton("Login");
		btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
		btnLogin.setForeground(new Color(51, 153, 0));
		btnLogin.setIcon(new ImageIcon(VentanaLogin.class.getResource("/images/icones/iconAtras (1).png")));
		btnLogin.setPreferredSize(new Dimension(150, 35));
		btnLogin.setHorizontalAlignment(SwingConstants.LEFT);
		panelLeft.add(btnLogin);

		JPanel panelRight = new JPanel();
		panelRight.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelRight.setOpaque(false);
		panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));
		panelFooter.add(panelRight, BorderLayout.EAST);

		btnRegistrar = new JButton("Registrar");
		btnRegistrar.setFont(new Font("Arial", Font.BOLD, 14));
		btnRegistrar.setForeground(new Color(51, 153, 0));
		btnRegistrar.setIcon(new ImageIcon(VentanaLogin.class.getResource("/images/icones/profil.png")));
		btnRegistrar.setPreferredSize(new Dimension(150, 35));
		panelRight.add(btnRegistrar);

		// CENTRO
		JPanel panelCentro = new JPanel();
		panelCentro.setBorder(new EmptyBorder(0, 0, 0, 0));
		panelCentro.setBackground(new Color(240, 255, 240));
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 0));

		JPanel panelCards = new JPanel();
		panelCards.setBackground(new Color(240, 240, 240));
		panelCentro.add(panelCards, BorderLayout.CENTER);
		panelCards.setLayout(new GridLayout(3, 1, 20, 20));
		panelCards.setBorder(BorderFactory.createEmptyBorder(40, 120, 40, 120));

		Dimension campoDimension = new Dimension(200, 35);

		// Usuario
		JPanel panelUsuario = new JPanel();
		panelCards.add(panelUsuario);
		panelUsuario.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelUsuario.setLayout(new BorderLayout(0, 0));
		JLabel lblUsuarioTexto = new JLabel("Usuario:");
		lblUsuarioTexto.setForeground(new Color(51, 153, 102));
		lblUsuarioTexto.setFont(new Font("Arial", Font.BOLD, 14));
		lblUsuarioTexto.setPreferredSize(new Dimension(100, 0));
		panelUsuario.add(lblUsuarioTexto, BorderLayout.WEST);
		txtUsuario = new JTextField();
		txtUsuario.setFont(new Font("Arial", Font.PLAIN, 13));
		txtUsuario.setPreferredSize(campoDimension);
		txtUsuario.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)),
				BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelUsuario.add(txtUsuario, BorderLayout.CENTER);

		// Contrasena
		JPanel panelPassword = new JPanel();
		panelPassword.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelCards.add(panelPassword);
		panelPassword.setLayout(new BorderLayout(0, 0));
		JLabel lblPasswordTexto = new JLabel("Contrasena:");
		lblPasswordTexto.setForeground(new Color(51, 153, 102));
		lblPasswordTexto.setFont(new Font("Arial", Font.BOLD, 14));
		lblPasswordTexto.setPreferredSize(new Dimension(100, 0));
		panelPassword.add(lblPasswordTexto, BorderLayout.WEST);
		txtPassword = new JPasswordField();
		txtPassword.setFont(new Font("Arial", Font.PLAIN, 13));
		txtPassword.setPreferredSize(campoDimension);
		txtPassword.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(new Color(51, 153, 102)), BorderFactory.createEmptyBorder(2, 5, 2, 5)));
		panelPassword.add(txtPassword, BorderLayout.CENTER);

		// Tipo
		JPanel panelTipo = new JPanel();
		panelTipo.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
		panelCards.add(panelTipo);
		panelTipo.setLayout(new BorderLayout(0, 0));

		JLabel lblTipoTexto = new JLabel("Tipo:");
		lblTipoTexto.setForeground(new Color(51, 153, 102));
		lblTipoTexto.setFont(new Font("Arial", Font.BOLD, 14));
		lblTipoTexto.setPreferredSize(new Dimension(100, 0));
		panelTipo.add(lblTipoTexto, BorderLayout.WEST);

		cmbTipo = new JComboBox<>(new String[] { "Cliente", "Admin" });
		cmbTipo.setFont(new Font("Arial", Font.BOLD, 13));
		cmbTipo.setForeground(new Color(51, 153, 102));
		cmbTipo.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(new Color(51, 153, 102)),
				BorderFactory.createEmptyBorder(2, 5, 2, 5)));

		panelTipo.add(cmbTipo, BorderLayout.CENTER);

		// =====================================================
		// LISTENERS
		// =====================================================

		// Login
		btnLogin.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				doLogin();
			}
		});

		// Registrar (solo si esta seleccionado "Cliente")
		btnRegistrar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if ("Admin".equals(cmbTipo.getSelectedItem())) {
					JOptionPane.showMessageDialog(VentanaLogin.this,
							"Solo se pueden registrar clientes, no administradores", "Aviso",
							JOptionPane.WARNING_MESSAGE);
					return;
				}
				VentanaRegistro vr = new VentanaRegistro(controlador);
				vr.setVisible(true);
				dispose();
			}
		});
	}
	

	private void doLogin() {
		String user = txtUsuario.getText().trim();
		String pass = new String(txtPassword.getPassword());

		if (user.isEmpty() || pass.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Rellena usuario y contrasena", "Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {
			Usuario u = controlador.login(user, pass);

			// Comprobar que el tipo elegido coincide con el real
			boolean queriaAdmin = "Admin".equals(cmbTipo.getSelectedItem());
			boolean esAdmin = u.getTipo() == TipoUsuario.ADMIN;
			if (queriaAdmin != esAdmin) {
				JOptionPane.showMessageDialog(this, "El tipo seleccionado no coincide con el usuario", "Error",
						JOptionPane.ERROR_MESSAGE);
				controlador.cerrarSesion();
				limpiarCampos();
				return;
			}

			// Abrir menu correspondiente
			if (esAdmin) {
				new VentanaMenuAdmin(controlador).setVisible(true);
			} else {
				new VentanaMenu(controlador).setVisible(true);
			}
			dispose();

		} catch (LoginIncorrectoException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Login incorrecto", JOptionPane.ERROR_MESSAGE);
			limpiarCampos();
		} catch (Exception ex) {
			// Cualquier otro error inesperado (NullPointer, BD caida, etc.)
			JOptionPane.showMessageDialog(this, "Error inesperado: " + ex.getMessage(), "Error",
					JOptionPane.ERROR_MESSAGE);
			limpiarCampos();
		}
	}

	/** Limpia los campos y devuelve el foco al usuario. */
	private void limpiarCampos() {
		txtPassword.setText("");
		txtUsuario.requestFocus();
	}
}

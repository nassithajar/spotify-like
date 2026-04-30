package Vista;

import java.awt.EventQueue;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Toolkit;

public class VentanaRegistro extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmar;
    private JTextField txtFechaNacimiento;
    private JComboBox<String> cmbIdioma;
    private JButton btnGuardar;
    private JButton btnAtras;
    private JButton btnPremium;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    VentanaRegistro frame = new VentanaRegistro();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public VentanaRegistro() {
        setFont(new Font("Dialog", Font.BOLD, 14));
        setForeground(new Color(0, 102, 0));
        setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaRegistro.class.getResource("/images/icones/iconoMusic.png")));
        setTitle("Registro de Usuario");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 650, 644);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

        // HEADER 
        JPanel panelHeader = new JPanel();
        panelHeader.setBorder(new EmptyBorder(0, 0, 0, 0));
        panelHeader.setBackground(new Color(46, 139, 87));
        panelHeader.setPreferredSize(new Dimension(0, 70));
        contentPane.add(panelHeader, BorderLayout.NORTH);
        panelHeader.setLayout(new BorderLayout(0, 0));

        JLabel lblTitulo = new JLabel("REGISTRO DE USUARIO");
        lblTitulo.setForeground(new Color(240, 248, 255));
        lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelHeader.add(lblTitulo, BorderLayout.CENTER);

        JLabel lblIconMusic = new JLabel("");
        lblIconMusic.setIcon(new ImageIcon(VentanaRegistro.class.getResource("/images/icones/music.png")));
        lblIconMusic.setHorizontalAlignment(SwingConstants.CENTER);
        lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelHeader.add(lblIconMusic, BorderLayout.WEST);

        JLabel lblIconUser = new JLabel("");
        lblIconUser.setIcon(new ImageIcon(VentanaRegistro.class.getResource("/images/icones/profil.png")));
        lblIconUser.setHorizontalAlignment(SwingConstants.CENTER);
        lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelHeader.add(lblIconUser, BorderLayout.EAST);

        //  FOOTER 
        JPanel panelFooter = new JPanel();
        panelFooter.setBackground(new Color(153, 204, 153));
        panelFooter.setPreferredSize(new Dimension(0, 70));
        panelFooter.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
        panelFooter.setLayout(new BorderLayout(0, 0));
        contentPane.add(panelFooter, BorderLayout.SOUTH);

        // Footer IZQUIERDA  boton Atras
        JPanel panelLeft = new JPanel();
        panelLeft.setBorder(new EmptyBorder(0, 0, 0, 0));
        panelLeft.setOpaque(false);
        panelLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panelFooter.add(panelLeft, BorderLayout.WEST);

        btnAtras = new JButton("Atras");
        btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
        btnAtras.setForeground(new Color(51, 153, 0));
        btnAtras.setIcon(new ImageIcon(VentanaRegistro.class.getResource("/images/icones/iconAtras (1).png")));
        btnAtras.setPreferredSize(new Dimension(135, 35));
        btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
        panelLeft.add(btnAtras);

        // Footer CENTRO - boton Comprar Premium
        JPanel panelCentroFooter = new JPanel();
        panelCentroFooter.setBorder(new EmptyBorder(0, 0, 0, 0));
        panelCentroFooter.setOpaque(false);
        panelCentroFooter.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelFooter.add(panelCentroFooter, BorderLayout.CENTER);

        btnPremium = new JButton("Comprar Premium");
        btnPremium.setFont(new Font("Arial", Font.BOLD, 11));
        btnPremium.setForeground(new Color(51, 153, 0));
        btnPremium.setIcon(new ImageIcon(VentanaRegistro.class.getResource("/images/icones/profil.png")));
        btnPremium.setPreferredSize(new Dimension(170, 35));
        panelCentroFooter.add(btnPremium);

        // Footer DERECHA - boton Guardar
        JPanel panelRight = new JPanel();
        panelRight.setBorder(new EmptyBorder(0, 0, 0, 0));
        panelRight.setOpaque(false);
        panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        panelFooter.add(panelRight, BorderLayout.EAST);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 11));
        btnGuardar.setForeground(new Color(51, 153, 0));
        btnGuardar.setIcon(new ImageIcon(VentanaRegistro.class.getResource("/images/icones/profil.png")));
        btnGuardar.setPreferredSize(new Dimension(135, 35));
        panelRight.add(btnGuardar);

        // CENTRO 
        JPanel panelCentro = new JPanel();
        panelCentro.setBorder(new EmptyBorder(0, 0, 0, 0));
        panelCentro.setBackground(new Color(240, 255, 240));
        contentPane.add(panelCentro, BorderLayout.CENTER);
        panelCentro.setLayout(new BorderLayout(0, 0));

        // panelCards igual que VentanaMenu
        JPanel panelCards = new JPanel();
        panelCards.setBackground(new Color(169, 169, 169));
        panelCentro.add(panelCards, BorderLayout.CENTER);
        panelCards.setLayout(new GridLayout(7, 1, 10, 10));
        panelCards.setBorder(BorderFactory.createEmptyBorder(20, 80, 20, 80));

        // Dimension fija identica para todos los campos
        Dimension campoDimension = new Dimension(200, 35);
        Dimension labelDimension = new Dimension(130, 0);

        // Nombre 
        JPanel panelNombre = new JPanel();
        panelNombre.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        panelCards.add(panelNombre);
        panelNombre.setLayout(new BorderLayout(0, 0));

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setForeground(new Color(51, 153, 102));
        lblNombre.setFont(new Font("Arial", Font.BOLD, 13));
        lblNombre.setPreferredSize(labelDimension);
        lblNombre.setHorizontalAlignment(SwingConstants.LEFT);
        panelNombre.add(lblNombre, BorderLayout.WEST);

        txtNombre = new JTextField();
        txtNombre.setFont(new Font("Arial", Font.PLAIN, 13));
        txtNombre.setPreferredSize(campoDimension);
        txtNombre.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 153, 102)),
            BorderFactory.createEmptyBorder(2, 5, 2, 5)
        ));
        panelNombre.add(txtNombre, BorderLayout.CENTER);

        //  Apellido
        JPanel panelApellido = new JPanel();
        panelApellido.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        panelCards.add(panelApellido);
        panelApellido.setLayout(new BorderLayout(0, 0));

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setForeground(new Color(51, 153, 102));
        lblApellido.setFont(new Font("Arial", Font.BOLD, 13));
        lblApellido.setPreferredSize(labelDimension);
        lblApellido.setHorizontalAlignment(SwingConstants.LEFT);
        panelApellido.add(lblApellido, BorderLayout.WEST);

        txtApellido = new JTextField();
        txtApellido.setFont(new Font("Arial", Font.PLAIN, 13));
        txtApellido.setPreferredSize(campoDimension);
        txtApellido.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 153, 102)),
            BorderFactory.createEmptyBorder(2, 5, 2, 5)
        ));
        panelApellido.add(txtApellido, BorderLayout.CENTER);

        // Usuario
        JPanel panelUsuario = new JPanel();
        panelUsuario.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        panelCards.add(panelUsuario);
        panelUsuario.setLayout(new BorderLayout(0, 0));

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setForeground(new Color(51, 153, 102));
        lblUsuario.setFont(new Font("Arial", Font.BOLD, 13));
        lblUsuario.setPreferredSize(labelDimension);
        lblUsuario.setHorizontalAlignment(SwingConstants.LEFT);
        panelUsuario.add(lblUsuario, BorderLayout.WEST);

        txtUsuario = new JTextField();
        txtUsuario.setFont(new Font("Arial", Font.PLAIN, 13));
        txtUsuario.setPreferredSize(campoDimension);
        txtUsuario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 153, 102)),
            BorderFactory.createEmptyBorder(2, 5, 2, 5)
        ));
        panelUsuario.add(txtUsuario, BorderLayout.CENTER);

        //Contrasena 
        JPanel panelPassword = new JPanel();
        panelPassword.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        panelCards.add(panelPassword);
        panelPassword.setLayout(new BorderLayout(0, 0));

        JLabel lblPassword = new JLabel("Contrasena:");
        lblPassword.setForeground(new Color(51, 153, 102));
        lblPassword.setFont(new Font("Arial", Font.BOLD, 13));
        lblPassword.setPreferredSize(labelDimension);
        lblPassword.setHorizontalAlignment(SwingConstants.LEFT);
        panelPassword.add(lblPassword, BorderLayout.WEST);

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 13));
        txtPassword.setPreferredSize(campoDimension);
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 153, 102)),
            BorderFactory.createEmptyBorder(2, 5, 2, 5)
        ));
        panelPassword.add(txtPassword, BorderLayout.CENTER);

        //Confirmar Contrasena
        JPanel panelConfirmar = new JPanel();
        panelConfirmar.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        panelCards.add(panelConfirmar);
        panelConfirmar.setLayout(new BorderLayout(0, 0));

        JLabel lblConfirmar = new JLabel("Confirmar:");
        lblConfirmar.setForeground(new Color(51, 153, 102));
        lblConfirmar.setFont(new Font("Arial", Font.BOLD, 13));
        lblConfirmar.setPreferredSize(labelDimension);
        lblConfirmar.setHorizontalAlignment(SwingConstants.LEFT);
        panelConfirmar.add(lblConfirmar, BorderLayout.WEST);

        txtConfirmar = new JPasswordField();
        txtConfirmar.setFont(new Font("Arial", Font.PLAIN, 13));
        txtConfirmar.setPreferredSize(campoDimension);
        txtConfirmar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 153, 102)),
            BorderFactory.createEmptyBorder(2, 5, 2, 5)
        ));
        panelConfirmar.add(txtConfirmar, BorderLayout.CENTER);

        //  Fecha de Nacimiento 
        JPanel panelFecha = new JPanel();
        panelFecha.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        panelCards.add(panelFecha);
        panelFecha.setLayout(new BorderLayout(0, 0));

        JLabel lblFecha = new JLabel("Fecha Nacimiento:");
        lblFecha.setForeground(new Color(51, 153, 102));
        lblFecha.setFont(new Font("Arial", Font.BOLD, 13));
        lblFecha.setPreferredSize(labelDimension);
        lblFecha.setHorizontalAlignment(SwingConstants.LEFT);
        panelFecha.add(lblFecha, BorderLayout.WEST);

        txtFechaNacimiento = new JTextField();
        txtFechaNacimiento.setFont(new Font("Arial", Font.PLAIN, 13));
        txtFechaNacimiento.setText("yyyy-mm-dd");
        txtFechaNacimiento.setForeground(Color.GRAY);
        txtFechaNacimiento.setPreferredSize(campoDimension);
        txtFechaNacimiento.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 153, 102)),
            BorderFactory.createEmptyBorder(2, 5, 2, 5)
        ));
        panelFecha.add(txtFechaNacimiento, BorderLayout.CENTER);

        // Idioma 
        JPanel panelIdioma = new JPanel();
        panelIdioma.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        panelCards.add(panelIdioma);
        panelIdioma.setLayout(new BorderLayout(0, 0));

        JLabel lblIdioma = new JLabel("Idioma:");
        lblIdioma.setForeground(new Color(51, 153, 102));
        lblIdioma.setFont(new Font("Arial", Font.BOLD, 13));
        lblIdioma.setPreferredSize(labelDimension);
        lblIdioma.setHorizontalAlignment(SwingConstants.LEFT);
        panelIdioma.add(lblIdioma, BorderLayout.WEST);

        cmbIdioma = new JComboBox<>(new String[]{"Euskara", "Castellano", "English"});
        cmbIdioma.setFont(new Font("Arial", Font.PLAIN, 13));
        cmbIdioma.setForeground(new Color(51, 153, 102));
        cmbIdioma.setPreferredSize(campoDimension);
        cmbIdioma.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 153, 102)),
            BorderFactory.createEmptyBorder(2, 5, 2, 5)
        ));
        panelIdioma.add(cmbIdioma, BorderLayout.CENTER);
    }
}
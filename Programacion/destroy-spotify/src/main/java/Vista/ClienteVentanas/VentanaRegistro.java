package Vista.ClienteVentanas;

import java.awt.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import Controlador.Controlador;
import Modelo.POO.excepciones.RegistroInvalidoException;
import Vista.VentanaLogin;

import java.awt.Component;

public class VentanaRegistro extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    
//Campos del formulario ------------------------------------------
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmar;
    private JTextField txtFechaNacimiento;
    private JComboBox<String> cmbIdioma;
    private JComboBox<String> cmbTipo;  // FREE / PREMIUM
    private JTextField txtFechaRenovacion;  // Solo si es PREMIUM
    
    private JButton btnGuardar;
    private JButton btnAtras;
    
    
    private Controlador controlador;

    public VentanaRegistro(Controlador controlador) {
        this.controlador = controlador;

        setFont(new Font("Dialog", Font.BOLD, 14));
        setForeground(new Color(0, 102, 0));
        setIconImage(Toolkit.getDefaultToolkit().getImage(
            VentanaRegistro.class.getResource("/images/icones/iconoMusic.png")));
        setTitle("Registro de Usuario");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 800, 700);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

 // CABECERA -----------------------------------------------
        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(new Color(46, 139, 87));
        panelHeader.setPreferredSize(new Dimension(0, 70));
        contentPane.add(panelHeader, BorderLayout.NORTH);
        panelHeader.setLayout(new BorderLayout(0, 0));

        JLabel lblTitulo = new JLabel("REGISTRO DE USUARIO");
        lblTitulo.setForeground(new Color(240, 248, 255));
        lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelHeader.add(lblTitulo, BorderLayout.CENTER);

        JLabel lblIconMusic = new JLabel("");
        try {
            lblIconMusic.setIcon(new ImageIcon(
                VentanaRegistro.class.getResource("/images/icones/music.png")));
        }catch(Exception e) {
        	
        }
        panelHeader.add(lblIconMusic, BorderLayout.WEST);

        JLabel lblIconUser = new JLabel("");
        try {
            lblIconUser.setIcon(new ImageIcon(
                VentanaRegistro.class.getResource("/images/icones/profil.png")));
        }catch (Exception e) {
        	
        }
        panelHeader.add(lblIconUser, BorderLayout.EAST);

//FOOTER -------------------------------------------------------------------------------------------
        JPanel panelFooter = new JPanel();
        panelFooter.setBackground(new Color(153, 204, 153));
        panelFooter.setPreferredSize(new Dimension(0, 70));
        panelFooter.setLayout(new BorderLayout(0, 0));
        contentPane.add(panelFooter, BorderLayout.SOUTH);

        JPanel panelLeft = new JPanel();
        panelLeft.setOpaque(false);
        panelLeft.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panelFooter.add(panelLeft, BorderLayout.WEST);
        
        btnAtras = new JButton("Atras");
        btnAtras.setFont(new Font("Arial", Font.BOLD, 14));
        btnAtras.setForeground(new Color(51, 153, 0));
        try {
            btnAtras.setIcon(new ImageIcon(
                VentanaRegistro.class.getResource("/images/icones/iconAtras (1).png")));
        } catch(Exception e) {
        	
        }
        btnAtras.setPreferredSize(new Dimension(140, 35));
        panelLeft.add(btnAtras);

        JPanel panelRight = new JPanel();
        panelRight.setOpaque(false);
        panelRight.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        panelFooter.add(panelRight, BorderLayout.EAST);
        
        btnGuardar = new JButton("Guardar");
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 14));
        btnGuardar.setForeground(new Color(51, 153, 0));
        btnGuardar.setPreferredSize(new Dimension(140, 35));
        panelRight.add(btnGuardar);

  //CENTRO ---------------------------------------------------------------------
        JPanel panelCentro = new JPanel();
        panelCentro.setBackground(new Color(240, 255, 240));
        contentPane.add(panelCentro, BorderLayout.CENTER);
        
        JPanel panelCards = new JPanel();
        panelCards.setBackground(new Color(240, 240, 240));
        panelCentro.add(panelCards, BorderLayout.CENTER);
        panelCards.setLayout(new GridLayout(0, 1, 10, 10));
        panelCards.setBorder(BorderFactory.createEmptyBorder(80, 80, 20, 80));

        Dimension campoDim = new Dimension(250, 35);
        Dimension labelDim = new Dimension(242, 0);

        //Nombre + Apellido en una fila
        JPanel pNombreApellido = new JPanel();
        pNombreApellido.setOpaque(false);
        pNombreApellido.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelCards.add(pNombreApellido);
        
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(new Font("Arial", Font.BOLD, 14));
        lblNombre.setForeground(new Color(51, 153, 102));
        pNombreApellido.add(lblNombre);
        
        JLabel label = new JLabel("Usuario:");
        label.setPreferredSize(new Dimension(150, 0));
        label.setForeground(new Color(51, 153, 102));
        label.setFont(new Font("Arial", Font.BOLD, 14));
        
        pNombreApellido.add(label);
        txtNombre = new JTextField();
        txtNombre.setPreferredSize(new Dimension(180, 40));
        pNombreApellido.add(txtNombre);
        
        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setFont(new Font("Arial", Font.BOLD, 14));
        lblApellido.setForeground(new Color(51, 153, 102));
        pNombreApellido.add(lblApellido);
        txtApellido = new JTextField();
        txtApellido.setPreferredSize(new Dimension(200, 40));
        pNombreApellido.add(txtApellido);

        //Usuario
        txtUsuario = crearFilaConLabel(panelCards, "Usuario:", new JTextField(), labelDim, campoDim);
        txtUsuario.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        //Idioma 
        JPanel pIdioma = new JPanel();
        pIdioma.setOpaque(false);
        pIdioma.setLayout(new BorderLayout(0, 0));
        panelCards.add(pIdioma);
        JLabel lblIdioma = new JLabel("  Idioma:");
        lblIdioma.setFont(new Font("Arial", Font.BOLD, 14));
        lblIdioma.setForeground(new Color(51, 153, 102));
        lblIdioma.setPreferredSize(labelDim);
        pIdioma.add(lblIdioma, BorderLayout.WEST);
        cmbIdioma = new JComboBox<>(new String[]{"Euskara", "Castellano", "English"});
        cmbIdioma.setPreferredSize(campoDim);
        cmbIdioma.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 153, 102)),
            BorderFactory.createEmptyBorder(2, 5, 2, 5)));
        pIdioma.add(cmbIdioma, BorderLayout.CENTER);
        
        //Password
        txtPassword = (JPasswordField) crearFilaConLabel(panelCards, "Contrasena:", new JPasswordField(), labelDim, campoDim);
        
        //Confirmar Password
        txtConfirmar = (JPasswordField) crearFilaConLabel(panelCards, "Confirmar:", new JPasswordField(), labelDim, campoDim);
        
        //Fecha Nacimiento
        txtFechaNacimiento = (JTextField) crearFilaConLabel(panelCards, "Fecha Nacimiento (yyyy-mm-dd):", new JTextField(), labelDim, campoDim);
        
        //Tipo de cuenta (FREE / PREMIUM)
        JPanel pTipo = new JPanel();
        pTipo.setOpaque(false);
        pTipo.setLayout(new BorderLayout(0, 0));
        panelCards.add(pTipo);
        JLabel lblTipo = new JLabel(" Tipo de cuenta:");
        lblTipo.setFont(new Font("Arial", Font.BOLD, 14));
        lblTipo.setForeground(new Color(51, 153, 102));
        lblTipo.setPreferredSize(labelDim);
        pTipo.add(lblTipo, BorderLayout.WEST);
        cmbTipo = new JComboBox<>(new String[]{"FREE", "PREMIUM"});
        cmbTipo.setPreferredSize(campoDim);
        cmbTipo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 153, 102)),
            BorderFactory.createEmptyBorder(2, 5, 2, 5)));
        pTipo.add(cmbTipo, BorderLayout.CENTER);
        
        //Fecha Renovacion (solo para PREMIUM )
        txtFechaRenovacion = new JTextField();
        txtFechaRenovacion.setEditable(false);
        txtFechaRenovacion.setBackground(new Color(220, 220, 220));
        txtFechaRenovacion.setForeground(Color.GRAY);
        JPanel pRenovacion = new JPanel();
        pRenovacion.setOpaque(false);
        pRenovacion.setLayout(new BorderLayout(0, 0));
        panelCards.add(pRenovacion);
        JLabel lblRenovacion = new JLabel(" Fecha Renovacion Premium:");
        lblRenovacion.setFont(new Font("Arial", Font.BOLD, 14));
        lblRenovacion.setForeground(new Color(51, 153, 102));
        lblRenovacion.setPreferredSize(labelDim);
        pRenovacion.add(lblRenovacion, BorderLayout.WEST);
        txtFechaRenovacion.setPreferredSize(campoDim);
        pRenovacion.add(txtFechaRenovacion, BorderLayout.CENTER);

//LISTENERS ---------------------------------------------------------------------------
        
        //Atras
        btnAtras.addActionListener(e -> {
            new VentanaLogin(controlador).setVisible(true);
            dispose();
        });
        
        //Cuando cambia el tipo, habilitar/deshabilitar fecha renovacion
        cmbTipo.addActionListener(e -> {
            if ("PREMIUM".equals(cmbTipo.getSelectedItem())) {
                txtFechaRenovacion.setEditable(true);
                txtFechaRenovacion.setBackground(Color.WHITE);
                txtFechaRenovacion.setForeground(Color.BLACK);
                txtFechaRenovacion.setText(LocalDate.now().plusYears(1).toString());
            } else {
                txtFechaRenovacion.setEditable(false);
                txtFechaRenovacion.setBackground(new Color(220, 220, 220));
                txtFechaRenovacion.setForeground(Color.GRAY);
                txtFechaRenovacion.setText("");
            }
        });
        
        //Guardar ------
        btnGuardar.addActionListener(e -> doGuardar());
    }
    
    /**
     * Crea una fila con label + campo y devuelve el campo
     */
    private JTextField crearFilaConLabel(JPanel panel, String textoLabel, JTextField campo, Dimension labelDim, Dimension campoDim) {
        JPanel fila = new JPanel();
        fila.setOpaque(false);
        fila.setLayout(new BorderLayout(0, 0));
        panel.add(fila);
        
        JLabel labelUsuario = new JLabel("  Usuario:");
        labelUsuario.setForeground(new Color(51, 153, 102));
        labelUsuario.setFont(new Font("Arial", Font.BOLD, 14));
        labelUsuario.setPreferredSize(labelDim);
        fila.add(labelUsuario, BorderLayout.WEST);
        
        campo.setPreferredSize(campoDim);
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 153, 102)),
            BorderFactory.createEmptyBorder(2, 5, 2, 5)));
        fila.add(campo, BorderLayout.CENTER);
        
      return campo;
    }
    
    private void doGuardar() {
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String pass = new String(txtPassword.getPassword());
        String confirmar = new String(txtConfirmar.getPassword());
        String fechaNacStr = txtFechaNacimiento.getText().trim();
        String idioma = (String) cmbIdioma.getSelectedItem();
        String tipo = (String) cmbTipo.getSelectedItem();
        
        //Validaciones --------------------
        if (nombre.isEmpty() || apellido.isEmpty() || usuario.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!pass.equals(confirmar)) {
            JOptionPane.showMessageDialog(this, "Las contrasenas no coinciden", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        LocalDate fechaNac;
        try{
            fechaNac = LocalDate.parse(fechaNacStr);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Fecha invalida. Formato: yyyy-mm-dd", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            if ("PREMIUM".equals(tipo)) {
                String fechaRenStr = txtFechaRenovacion.getText().trim();
                if (fechaRenStr.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Debes indicar fecha de renovacion para PREMIUM", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                LocalDate fechaRenovacion = LocalDate.parse(fechaRenStr);
                controlador.registrarPremium(nombre, apellido, idioma, usuario, pass, fechaNac, fechaRenovacion);
            } else {
                controlador.registrarFree(nombre, apellido, idioma, usuario, pass, fechaNac);
            }
            
            JOptionPane.showMessageDialog(this, "Usuario registrado correctamente");
            new VentanaLogin(controlador).setVisible(true);
            dispose();
            
        }catch (RegistroInvalidoException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error en registro", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
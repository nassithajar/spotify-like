package Vista.AdminVentanas;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;


public class VentanaCRUDAlbum extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    private JTextField txtId;
    private JTextField txtTitulo;
    private JTextField txtGenero;
    private JTextField txtAnio;
    private JTextField txtImagenPortada;
    private JTextArea  txtDescripcion;
    private JComboBox<String> cmbArtista;

    private JList<String> listaAlbumes;
    private DefaultListModel<String> modeloAlbumes;

    private JList<String> listaCanciones;
    private DefaultListModel<String> modeloCanciones;

    private JLabel lblPortada;
    private JButton btnAtras;

    private JButton btnNuevo;
    private JButton btnModificar;
    private JButton btnEliminar;
    private JButton btnLimpiar;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    VentanaCRUDAlbum frame = new VentanaCRUDAlbum();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public VentanaCRUDAlbum() {
        setFont(new Font("Dialog", Font.BOLD, 14));
        setForeground(new Color(0, 102, 0));

        try {
            setIconImage(Toolkit.getDefaultToolkit().getImage(
                VentanaCRUDAlbum.class.getResource("/images/icones/iconoMusic.png")));
        } catch (Exception e) {
            System.out.println("Icono no encontrado");
        }

        setTitle("CRUD Albumes");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 950, 620);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

// CABESERA --------------------------------------------------------
        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(new Color(46, 139, 87));
        panelHeader.setPreferredSize(new Dimension(0, 70));
        contentPane.add(panelHeader, BorderLayout.NORTH);
        panelHeader.setLayout(new BorderLayout(0, 0));

        JLabel lblTitulo = new JLabel("GESTION DE ALBUMES");
        lblTitulo.setForeground(new Color(240, 248, 255));
        lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelHeader.add(lblTitulo, BorderLayout.CENTER);

        JLabel lblIconMusic = new JLabel("");
        try {
            lblIconMusic.setIcon(new ImageIcon(
                VentanaCRUDAlbum.class.getResource("/images/icones/music.png")));
        } catch (Exception e) {}
        lblIconMusic.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelHeader.add(lblIconMusic, BorderLayout.WEST);

        JLabel lblIconUser = new JLabel("Admin");
        try {
            lblIconUser.setIcon(new ImageIcon(
                VentanaCRUDAlbum.class.getResource("/images/icones/profil.png")));
        } catch (Exception e) {}
        lblIconUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelHeader.add(lblIconUser, BorderLayout.EAST);

 //  FOOTER + BOTONES--------------------------------------------------
        JPanel panelSur = new JPanel(new BorderLayout(0, 0));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        panelBotones.setBackground(new Color(204, 229, 204));
        panelBotones.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(51, 153, 102)));
        panelBotones.setPreferredSize(new Dimension(0, 55));

        btnNuevo = new JButton("Nuevo");
        estiloBoton(btnNuevo);
        panelBotones.add(btnNuevo);

        btnModificar = new JButton("Modificar");
        estiloBoton(btnModificar);
        panelBotones.add(btnModificar);

        btnEliminar = new JButton("Eliminar");
        estiloBoton(btnEliminar);
        panelBotones.add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");
        estiloBoton(btnLimpiar);
        panelBotones.add(btnLimpiar);

        JPanel panelFooter = new JPanel();
        panelFooter.setBackground(new Color(153, 204, 153));
        panelFooter.setPreferredSize(new Dimension(0, 70));
        panelFooter.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
        panelFooter.setLayout(new BorderLayout(0, 0));

        JPanel panelFooterLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panelFooterLeft.setOpaque(false);
        panelFooter.add(panelFooterLeft, BorderLayout.WEST);

        btnAtras = new JButton("Atras");
        btnAtras.setFont(new Font("Arial", Font.BOLD, 12));
        btnAtras.setForeground(new Color(51, 153, 0));
        try {
            btnAtras.setIcon(new ImageIcon(
                VentanaCRUDAlbum.class.getResource("/images/icones/iconAtras (1).png")));
        } catch (Exception e) {}
        btnAtras.setPreferredSize(new Dimension(135, 35));
        btnAtras.setHorizontalAlignment(SwingConstants.LEFT);
        panelFooterLeft.add(btnAtras);

        JPanel panelFooterRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        panelFooterRight.setOpaque(false);
        panelFooter.add(panelFooterRight, BorderLayout.EAST);

        JButton btnPerfil = new JButton("Perfil");
        btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
        btnPerfil.setForeground(new Color(51, 153, 0));
        try {
            btnPerfil.setIcon(new ImageIcon(
                VentanaCRUDAlbum.class.getResource("/images/icones/profil.png")));
        } catch (Exception e) {}
        btnPerfil.setPreferredSize(new Dimension(135, 35));
        panelFooterRight.add(btnPerfil);

   
        panelSur.add(panelBotones, BorderLayout.NORTH);
        panelSur.add(panelFooter, BorderLayout.SOUTH);
        contentPane.add(panelSur, BorderLayout.SOUTH);

 //CENTRO ---------------------------------------------------------------------------------
        JPanel panelCentro = new JPanel(new BorderLayout(0, 0));
        panelCentro.setBackground(new Color(240, 255, 240));
        contentPane.add(panelCentro, BorderLayout.CENTER);

        // Lista de Albumes 
        JPanel panelListaAlbums = new JPanel(new BorderLayout(0, 0));
        panelListaAlbums.setBackground(new Color(245, 255, 250));
        panelListaAlbums.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 10));
        panelListaAlbums.setPreferredSize(new Dimension(220, 0));
        panelCentro.add(panelListaAlbums, BorderLayout.WEST);

        JLabel lblTituloLista = new JLabel("Albumes");
        lblTituloLista.setForeground(new Color(51, 153, 102));
        lblTituloLista.setFont(new Font("Arial", Font.BOLD, 15));
        lblTituloLista.setHorizontalAlignment(SwingConstants.CENTER);
        lblTituloLista.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        panelListaAlbums.add(lblTituloLista, BorderLayout.NORTH);

        modeloAlbumes = new DefaultListModel<>();
        listaAlbumes = new JList<>(modeloAlbumes);
        listaAlbumes.setFont(new Font("Arial", Font.PLAIN, 13));
        listaAlbumes.setBackground(new Color(240, 255, 240));
        listaAlbumes.setForeground(new Color(0, 102, 0));
        listaAlbumes.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
        panelListaAlbums.add(new JScrollPane(listaAlbumes), BorderLayout.CENTER);

        // Formulario 
        JPanel panelForm = new JPanel();
        panelForm.setBackground(new Color(240, 240, 240));
        panelForm.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));
        panelForm.setLayout(new GridLayout(7, 1, 8, 8));
        panelCentro.add(panelForm, BorderLayout.CENTER);

        Dimension labelDim = new Dimension(110, 0);
        Dimension campoDim = new Dimension(220, 30);

        txtId            = nuevoCampo(true);
        txtTitulo        = nuevoCampo(false);
        txtGenero        = nuevoCampo(false);
        txtAnio          = nuevoCampo(false);
        txtImagenPortada = nuevoCampo(false);
        txtDescripcion   = new JTextArea(3, 20);

        panelForm.add(crearFila("ID:",      txtId,     labelDim, campoDim));
        panelForm.add(crearFila("Titulo:",  txtTitulo, labelDim, campoDim));
        panelForm.add(crearFila("Genero:",  txtGenero, labelDim, campoDim));
        panelForm.add(crearFila("Anio:",    txtAnio,   labelDim, campoDim));

        // Combo Artista
        JPanel panelArtista = new JPanel(new BorderLayout(0, 0));
        panelArtista.setOpaque(false);
        JLabel lblArt = new JLabel("Musico:");
        lblArt.setForeground(new Color(51, 153, 102));
        lblArt.setFont(new Font("Arial", Font.BOLD, 14));
        lblArt.setPreferredSize(labelDim);
        panelArtista.add(lblArt, BorderLayout.WEST);
        cmbArtista = new JComboBox<>(new String[]{"-- Seleccionar musico --"});
        cmbArtista.setFont(new Font("Arial", Font.BOLD, 13));
        cmbArtista.setForeground(new Color(51, 153, 102));
        cmbArtista.setPreferredSize(campoDim);
        cmbArtista.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 153, 102)),
            BorderFactory.createEmptyBorder(2, 5, 2, 5)
        ));
        panelArtista.add(cmbArtista, BorderLayout.CENTER);
        panelForm.add(panelArtista);

        panelForm.add(crearFila("Imagen:", txtImagenPortada, labelDim, campoDim));

        // Descripcion
        JPanel panelDesc = new JPanel(new BorderLayout(0, 0));
        panelDesc.setOpaque(false);
        JLabel lblDesc = new JLabel("Descripcion:");
        lblDesc.setForeground(new Color(51, 153, 102));
        lblDesc.setFont(new Font("Arial", Font.BOLD, 14));
        lblDesc.setPreferredSize(labelDim);
        panelDesc.add(lblDesc, BorderLayout.WEST);
        txtDescripcion.setFont(new Font("Arial", Font.PLAIN, 13));
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        txtDescripcion.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 153, 102)),
            BorderFactory.createEmptyBorder(2, 5, 2, 5)
        ));
        panelDesc.add(new JScrollPane(txtDescripcion), BorderLayout.CENTER);
        panelForm.add(panelDesc);

        // Portada + canciones
        JPanel panelDerecha = new JPanel(new BorderLayout(0, 10));
        panelDerecha.setBackground(new Color(245, 255, 250));
        panelDerecha.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 25));
        panelDerecha.setPreferredSize(new Dimension(240, 0));
        panelCentro.add(panelDerecha, BorderLayout.EAST);

        JPanel panelPortada = new JPanel(new BorderLayout(0, 5));
        panelPortada.setOpaque(false);
        JLabel lblPortadaTitle = new JLabel("Portada");
        lblPortadaTitle.setForeground(new Color(51, 153, 102));
        lblPortadaTitle.setFont(new Font("Arial", Font.BOLD, 15));
        lblPortadaTitle.setHorizontalAlignment(SwingConstants.CENTER);
        panelPortada.add(lblPortadaTitle, BorderLayout.NORTH);

        lblPortada = new JLabel();
        lblPortada.setHorizontalAlignment(SwingConstants.CENTER);
        lblPortada.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
        lblPortada.setPreferredSize(new Dimension(180, 180));
        lblPortada.setText("Sin imagen");
        panelPortada.add(lblPortada, BorderLayout.CENTER);
        panelDerecha.add(panelPortada, BorderLayout.NORTH);

        JPanel panelCanciones = new JPanel(new BorderLayout(0, 5));
        panelCanciones.setOpaque(false);
        JLabel lblCancTit = new JLabel("Canciones");
        lblCancTit.setForeground(new Color(51, 153, 102));
        lblCancTit.setFont(new Font("Arial", Font.BOLD, 15));
        lblCancTit.setHorizontalAlignment(SwingConstants.CENTER);
        panelCanciones.add(lblCancTit, BorderLayout.NORTH);

        modeloCanciones = new DefaultListModel<>();
        listaCanciones = new JList<>(modeloCanciones);
        listaCanciones.setFont(new Font("Arial", Font.PLAIN, 13));
        listaCanciones.setBackground(new Color(240, 255, 240));
        listaCanciones.setForeground(new Color(0, 102, 0));
        listaCanciones.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
        panelCanciones.add(new JScrollPane(listaCanciones), BorderLayout.CENTER);
        panelDerecha.add(panelCanciones, BorderLayout.CENTER);

  // EVENTOS ------------------------------------------------------------------------------------
        configurarEventos();
    }

    private void configurarEventos() {
        btnAtras.addActionListener(e -> dispose());
        btnNuevo.addActionListener(e -> limpiarFormulario());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        btnModificar.addActionListener(e -> {
            System.out.println("Modificar álbum - pendiente BD");
        });
        btnEliminar.addActionListener(e -> {
            System.out.println("Eliminar álbum - pendiente BD");
        });
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtTitulo.setText("");
        txtGenero.setText("");
        txtAnio.setText("");
        txtImagenPortada.setText("");
        txtDescripcion.setText("");
        cmbArtista.setSelectedIndex(0);
        lblPortada.setIcon(null);
        lblPortada.setText("Sin imagen");
    }

    private JTextField nuevoCampo(boolean readOnly) {
        JTextField t = new JTextField();
        t.setFont(new Font("Arial", Font.PLAIN, 13));
        t.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 153, 102)),
            BorderFactory.createEmptyBorder(2, 5, 2, 5)
        ));
        if (readOnly) {
            t.setEditable(false);
            t.setBackground(new Color(220, 220, 220));
            t.setForeground(Color.GRAY);
        }
        return t;
    }

    private JPanel crearFila(String etiqueta, JTextField campo,
                              Dimension labelDim, Dimension campoDim) {
        JPanel fila = new JPanel(new BorderLayout(0, 0));
        fila.setOpaque(false);
        JLabel lbl = new JLabel(etiqueta);
        lbl.setForeground(new Color(51, 153, 102));
        lbl.setFont(new Font("Arial", Font.BOLD, 14));
        lbl.setPreferredSize(labelDim);
        fila.add(lbl, BorderLayout.WEST);
        campo.setPreferredSize(campoDim);
        fila.add(campo, BorderLayout.CENTER);
        return fila;
    }

    private void estiloBoton(JButton b) {
        b.setFont(new Font("Arial", Font.BOLD, 12));
        b.setForeground(new Color(51, 153, 0));
        b.setPreferredSize(new Dimension(105, 35));
    }
}
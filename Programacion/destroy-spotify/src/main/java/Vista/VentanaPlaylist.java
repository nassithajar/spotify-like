package Vista;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.Toolkit;

/**
 * Ventana de una Playlist concreta.
 * Muestra las canciones. Click en cancion -> VentanaReproduccion.
 * Se puede borrar la cancion con el boton Borrar de cada fila.
 */
public class VentanaPlaylist extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JButton btnAtras;
    private JButton btnPerfil;
    private JPanel panelCanciones;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                VentanaPlaylist frame = new VentanaPlaylist();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public VentanaPlaylist() {
        setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaPlaylist.class.getResource("/images/icones/iconoMusic.png")));
        setTitle("Música Euskera");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 650, 530);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

        // HEADER
        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(new Color(46, 139, 87));
        panelHeader.setPreferredSize(new Dimension(0, 70));
        panelHeader.setLayout(new BorderLayout(0, 0));
        contentPane.add(panelHeader, BorderLayout.NORTH);

        btnAtras = new JButton("Atrás");
        btnAtras.setFont(new Font("Arial", Font.BOLD, 11));
        btnAtras.setForeground(new Color(51, 153, 0));
        btnAtras.setIcon(new ImageIcon(VentanaPlaylist.class.getResource("/images/icones/iconAtras (1).png")));
        btnAtras.setPreferredSize(new Dimension(135, 35));
        JPanel panelHeaderLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 17));
        panelHeaderLeft.setOpaque(false);
        panelHeaderLeft.add(btnAtras);
        panelHeader.add(panelHeaderLeft, BorderLayout.WEST);

        JLabel lblTitulo = new JLabel("Música Euskera");
        lblTitulo.setForeground(new Color(240, 248, 255));
        lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 21));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelHeader.add(lblTitulo, BorderLayout.CENTER);

        btnPerfil = new JButton("Perfil");
        btnPerfil.setFont(new Font("Arial", Font.BOLD, 11));
        btnPerfil.setForeground(new Color(51, 153, 0));
        btnPerfil.setIcon(new ImageIcon(VentanaPlaylist.class.getResource("/images/icones/profil.png")));
        btnPerfil.setPreferredSize(new Dimension(100, 35));
        JPanel panelHeaderRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 17));
        panelHeaderRight.setOpaque(false);
        panelHeaderRight.add(btnPerfil);
        panelHeader.add(panelHeaderRight, BorderLayout.EAST);

        // CENTRO - lista de canciones con botón borrar en cada fila
        JPanel panelCentro = new JPanel(new BorderLayout());
        panelCentro.setBackground(new Color(169, 169, 169));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        contentPane.add(panelCentro, BorderLayout.CENTER);

        panelCanciones = new JPanel();
        panelCanciones.setLayout(new BoxLayout(panelCanciones, BoxLayout.Y_AXIS));
        panelCanciones.setBackground(Color.WHITE);

        String[] canciones = {
            "DAP DAP - Janus Lester - 198.828 - 2:54",
            "Gizon polita - ETS - 150.231 - 3:18",
            "Euskal herriko maitasuna - Zetak - 250.104 - 4:02",
            "Hau da bulego - Bulego - 189.567 - 3:45",
            "Izarren hautsa - ETS - 176.895 - 3:10",
            "Zeruan - Zetak - 210.321 - 3:55"
        };

        for (String cancion : canciones) {
            JPanel fila = crearFilaCancion(cancion);
            panelCanciones.add(fila);
            panelCanciones.add(new JSeparator());
        }

        JScrollPane scroll = new JScrollPane(panelCanciones);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(51, 153, 102)));
        panelCentro.add(scroll, BorderLayout.CENTER);

        // FOOTER
        JPanel panelFooter = new JPanel();
        panelFooter.setBackground(new Color(153, 204, 153));
        panelFooter.setPreferredSize(new Dimension(0, 50));
        panelFooter.setLayout(new FlowLayout(FlowLayout.CENTER));
        JLabel lblHint = new JLabel("Haz clic en una canción para reproducirla · El botón + borra la canción");
        lblHint.setFont(new Font("Arial", Font.ITALIC, 11));
        lblHint.setForeground(new Color(51, 102, 0));
        panelFooter.add(lblHint);
        contentPane.add(panelFooter, BorderLayout.SOUTH);
    }

    /**
     * Crea una fila con el nombre de la cancion y un boton para borrarla.
     */
    private JPanel crearFilaCancion(String nombreCancion) {
        JPanel fila = new JPanel(new BorderLayout(5, 0));
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        fila.setBackground(Color.WHITE);
        fila.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));

        JLabel lblCancion = new JLabel(nombreCancion);
        lblCancion.setFont(new Font("Arial", Font.PLAIN, 12));
        fila.add(lblCancion, BorderLayout.CENTER);

        JButton btnBorrar = new JButton("+");
        btnBorrar.setFont(new Font("Arial", Font.BOLD, 12));
        btnBorrar.setForeground(new Color(51, 153, 0));
        btnBorrar.setPreferredSize(new Dimension(35, 25));
        btnBorrar.setToolTipText("Borrar");
        fila.add(btnBorrar, BorderLayout.EAST);

        return fila;
    }
}

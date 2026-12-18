package ns.dam.p2e5dmv;

import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

/** Panel con pestañas que también se pueden abrir desde el menú. */
public class PanelNavegacion extends JPanel {

    final JMenuBar barraMenu = new JMenuBar();
    final JMenu menuNavegacion = new JMenu("Navegación");
    final JMenuItem irInicio = new JMenuItem("Inicio");
    final JMenuItem irDetalle = new JMenuItem("Detalle");
    final JMenuItem irResumen = new JMenuItem("Resumen");
    final JTabbedPane pestanas = new JTabbedPane();
    final JSplitPane divisionDetalle;

    public PanelNavegacion() {
        setLayout(new BorderLayout());

        // La primera pestaña contiene una bienvenida.
        JPanel inicio = new JPanel(new BorderLayout());
        inicio.add(new JLabel("Página de inicio", SwingConstants.CENTER));

        // La segunda pestaña se divide en dos zonas ajustables.
        JPanel izquierda = new JPanel(new BorderLayout());
        izquierda.add(new JLabel("Información", SwingConstants.CENTER));
        JTextArea textoDetalle = new JTextArea("Aquí se muestra el detalle.");
        textoDetalle.setEditable(false);
        divisionDetalle = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                izquierda, new JScrollPane(textoDetalle));
        divisionDetalle.setResizeWeight(0.35);

        JPanel resumen = new JPanel(new BorderLayout());
        resumen.add(new JLabel("Resumen de la aplicación", SwingConstants.CENTER));

        // Los índices dependen del orden en que añadimos las pestañas.
        pestanas.addTab("Inicio", inicio);
        pestanas.addTab("Detalle", divisionDetalle);
        pestanas.addTab("Resumen", resumen);
        pestanas.setPreferredSize(new Dimension(440, 220));
        add(pestanas, BorderLayout.CENTER);

        // Cada opción del menú selecciona su pestaña correspondiente.
        irInicio.addActionListener(evento -> pestanas.setSelectedIndex(0));
        irDetalle.addActionListener(evento -> pestanas.setSelectedIndex(1));
        irResumen.addActionListener(evento -> pestanas.setSelectedIndex(2));
        menuNavegacion.add(irInicio);
        menuNavegacion.add(irDetalle);
        menuNavegacion.add(irResumen);
        barraMenu.add(menuNavegacion);
    }
}

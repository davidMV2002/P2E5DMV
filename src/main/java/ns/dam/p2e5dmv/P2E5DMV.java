package ns.dam.p2e5dmv;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/** Punto de entrada para mostrar la navegación por pestañas. */
public class P2E5DMV {

    public static void main(String[] args) {
        // Swing crea la ventana y sus controles en el hilo de eventos.
        SwingUtilities.invokeLater(() -> {
            PanelNavegacion panel = new PanelNavegacion();
            JFrame ventana = new JFrame("Navegación");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setJMenuBar(panel.barraMenu);
            ventana.setContentPane(panel);
            ventana.pack();
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}

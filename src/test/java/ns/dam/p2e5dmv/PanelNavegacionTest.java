package ns.dam.p2e5dmv;

import javax.swing.JSplitPane;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PanelNavegacionTest {

    @Test
    void estructuraInicial() {
        Edt.run(() -> {
            PanelNavegacion panel = new PanelNavegacion();

            // Assert: hay tres pestañas y al iniciar se muestra Inicio.
            assertAll(
                    () -> assertEquals(3, panel.pestanas.getTabCount()),
                    () -> assertEquals(0, panel.pestanas.getSelectedIndex()),
                    () -> assertEquals("Inicio", panel.pestanas.getTitleAt(0)),
                    () -> assertEquals("Detalle", panel.pestanas.getTitleAt(1)),
                    () -> assertEquals("Resumen", panel.pestanas.getTitleAt(2))
            );
        });
    }

    @Test
    void segundaPestanaContieneUnSplitPane() {
        Edt.run(() -> {
            PanelNavegacion panel = new PanelNavegacion();

            // La segunda pestaña contiene las dos zonas del JSplitPane.
            assertTrue(panel.pestanas.getComponentAt(1) instanceof JSplitPane);
            assertSame(panel.divisionDetalle, panel.pestanas.getComponentAt(1));
            assertEquals(JSplitPane.HORIZONTAL_SPLIT, panel.divisionDetalle.getOrientation());
            assertNotNull(panel.divisionDetalle.getLeftComponent());
            assertNotNull(panel.divisionDetalle.getRightComponent());
        });
    }

    @Test
    void menuContieneLasOpcionesDeNavegacion() {
        Edt.run(() -> {
            PanelNavegacion panel = new PanelNavegacion();

            // Comprobamos que las opciones están en la barra de menú.
            assertSame(panel.menuNavegacion, panel.barraMenu.getMenu(0));
            assertEquals(3, panel.menuNavegacion.getItemCount());
            assertSame(panel.irInicio, panel.menuNavegacion.getItem(0));
            assertSame(panel.irDetalle, panel.menuNavegacion.getItem(1));
            assertSame(panel.irResumen, panel.menuNavegacion.getItem(2));
        });
    }

    @Test
    void lasOpcionesDelMenuCambianLaPestana() {
        Edt.run(() -> {
            PanelNavegacion panel = new PanelNavegacion();

            // Act y Assert: cada opción selecciona su pestaña.
            panel.irDetalle.doClick(0);
            assertEquals(1, panel.pestanas.getSelectedIndex());
            panel.irResumen.doClick(0);
            assertEquals(2, panel.pestanas.getSelectedIndex());
            panel.irInicio.doClick(0);
            assertEquals(0, panel.pestanas.getSelectedIndex());
        });
    }
}

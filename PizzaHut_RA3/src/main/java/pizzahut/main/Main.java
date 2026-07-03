package pizzahut.main;

import pizzahut.gui.PizzaHutApp;

import javax.swing.*;

/**
  PUNTO DE ENTRADA DE LA APLICACION
 */
public class Main {

    public static void main(String[] args) {
        /* SwingUtilities.invokeLater garantiza que la GUI se cree
         en el hilo de despacho de eventos de Swing (EDT), lo
         cual evita problemas de concurrencia.
         */
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                System.err.println("No se pudo aplicar el Look and Feel del sistema: " + e.getMessage());
            }

            PizzaHutApp app = new PizzaHutApp();
            app.setVisible(true);
        });
    }
}

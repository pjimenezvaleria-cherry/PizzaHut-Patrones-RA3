package pizzahut.gui;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
  CLASE DE UTILIDAD: ComponentesUI
 */
public class ComponentesUI {

    /*
      Crea un panel tipo "tarjeta".
     */
    public static JPanel crearTarjeta() {
        JPanel tarjeta = new JPanel();
        tarjeta.setOpaque(false);
        tarjeta.setBorder(new BordeSombra());
        tarjeta.setBackground(EstiloApp.BLANCO);
        return tarjeta;
    }

    /*
      Crea un boton grande. Se usa para todas las acciones principales de la app
      (Agregar, Personalizar, Pagar, Confirmar, etc.)
     */
    public static JButton crearBoton(String texto, Color colorFondo) {
        JButton boton = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), EstiloApp.RADIO_BORDE, EstiloApp.RADIO_BORDE);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        boton.setFont(EstiloApp.FUENTE_BOTON);
        boton.setForeground(EstiloApp.BLANCO);
        boton.setBackground(colorFondo);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setContentAreaFilled(false);
        boton.setOpaque(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setPreferredSize(new Dimension(boton.getPreferredSize().width, EstiloApp.ALTO_BOTON));
        return boton;
    }

    /*
      Version "outline" del boton. Se usa para acciones secundarias
      (Atras, Personalizar, Ver detalle).
     */
    public static JButton crearBotonOutline(String texto, Color colorBorde) {
        JButton boton = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(EstiloApp.BLANCO);
                g2.fillRoundRect(1, 1, getWidth() - 2, getHeight() - 2, EstiloApp.RADIO_BORDE, EstiloApp.RADIO_BORDE);
                g2.setColor(colorBorde);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, EstiloApp.RADIO_BORDE, EstiloApp.RADIO_BORDE);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        boton.setFont(EstiloApp.FUENTE_BOTON);
        boton.setForeground(colorBorde);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setContentAreaFilled(false);
        boton.setOpaque(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setPreferredSize(new Dimension(boton.getPreferredSize().width, EstiloApp.ALTO_BOTON));
        return boton;
    }

    // Borde personalizado
    private static class BordeSombra extends AbstractBorder {
        private static final int GROSOR_SOMBRA = 6;

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Dibuja varias capas de sombra cada vez mas transparentes (efecto difuminado)
            for (int i = GROSOR_SOMBRA; i > 0; i--) {
                int alpha = 10 + (GROSOR_SOMBRA - i) * 3;
                g2.setColor(new Color(0, 0, 0, Math.min(alpha, 35)));
                g2.fill(new RoundRectangle2D.Float(
                    x + i, y + i, width - GROSOR_SOMBRA * 2, height - GROSOR_SOMBRA * 2,
                    EstiloApp.RADIO_BORDE, EstiloApp.RADIO_BORDE));
            }

            // Dibuja la tarjeta blanca encima de las sombras
            g2.setColor(EstiloApp.BLANCO);
            g2.fill(new RoundRectangle2D.Float(
                x, y, width - GROSOR_SOMBRA, height - GROSOR_SOMBRA,
                EstiloApp.RADIO_BORDE, EstiloApp.RADIO_BORDE));

            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(EstiloApp.PADDING_TARJETA, EstiloApp.PADDING_TARJETA,
                               EstiloApp.PADDING_TARJETA + GROSOR_SOMBRA, EstiloApp.PADDING_TARJETA + GROSOR_SOMBRA);
        }
    }

    private ComponentesUI() {
        // Clase de utilidad: no se instancia
    }
}

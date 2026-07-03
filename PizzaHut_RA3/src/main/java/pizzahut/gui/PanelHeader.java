package pizzahut.gui;

import pizzahut.state.ContextoPedido;

import javax.swing.*;
import java.awt.*;

/**
  PANEL: PanelHeader
  -----------------------------------------------------------
  Barra superior fija de la aplicacion: muestra el "logo" (no esta el logo real de pizzaHut) de
  Pizza Hut, y debajo de ella la barra de progreso con los
  4 pasos del flujo (Carta, Personalizacion, Pago,
  Preparacion). El paso activo se resalta segun el estado
  actual del ContextoPedido (Patron State).

  Este panel se actualiza solo cada vez que el estado cambia,
  porque PizzaHutApp lo registra como parte del refresco
  general de pantalla.
  -----------------------------------------------------------
 */
public class PanelHeader extends JPanel {

    private final ContextoPedido contexto;

    // Etiquetas de los 4 pasos del flujo, en el mismo orden que los estados
    private static final String[] NOMBRES_PASOS = {
        "Carta", "Personalizacion", "Pago", "Preparacion"
    };
    private static final String[] CLAVES_ESTADO = {
        "NUEVO_PEDIDO", "PERSONALIZACION", "PAGO", "PREPARACION"
    };

    // Circulos numerados que representan cada paso (se repintan al cambiar de estado)
    private final JLabel[] circulosPaso = new JLabel[4];
    private final JLabel[] textosPaso = new JLabel[4];

    public PanelHeader(ContextoPedido contexto) {
        this.contexto = contexto;
        setLayout(new BorderLayout());
        setBackground(EstiloApp.BLANCO);

        add(crearBarraLogo(), BorderLayout.NORTH);
        add(crearBarraPasos(), BorderLayout.SOUTH);
    }

    // Barra superior con el "logo" y el nombre de la marca.
    private JPanel crearBarraLogo() {
        JPanel barra = new JPanel(new BorderLayout());
        barra.setBackground(EstiloApp.BLANCO);
        barra.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        // Cuadro rojo con iniciales + nombre de marca
        JPanel ladoIzquierdo = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        ladoIzquierdo.setOpaque(false);

        JLabel logoCuadro = new JLabel("PH");
        logoCuadro.setOpaque(true);
        logoCuadro.setBackground(EstiloApp.ROJO_PRINCIPAL);
        logoCuadro.setForeground(EstiloApp.BLANCO);
        logoCuadro.setFont(new Font(EstiloApp.FAMILIA, Font.BOLD, 18));
        logoCuadro.setHorizontalAlignment(SwingConstants.CENTER);
        logoCuadro.setPreferredSize(new Dimension(55, 55));

        JPanel textosMarca = new JPanel(new GridLayout(2, 1));
        textosMarca.setOpaque(false);
        JLabel nombreMarca = new JLabel("PIZZA HUT");
        nombreMarca.setFont(new Font(EstiloApp.FAMILIA, Font.BOLD, 22));
        JLabel lema = new JLabel("Tu pizzeria favorita");
        lema.setFont(EstiloApp.FUENTE_PEQUENA);
        lema.setForeground(EstiloApp.GRIS_TEXTO);
        textosMarca.add(nombreMarca);
        textosMarca.add(lema);

        ladoIzquierdo.add(logoCuadro);
        ladoIzquierdo.add(textosMarca);

        barra.add(ladoIzquierdo, BorderLayout.WEST);
        return barra;
    }

    // Barra con el estado actual, indicador de tiempo y los 4 pasos numerados.
    private JPanel crearBarraPasos() {
        JPanel barra = new JPanel(new BorderLayout());
        barra.setBackground(EstiloApp.GRIS_CLARO);
        barra.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        JPanel contenedorPasos = new JPanel(new FlowLayout(FlowLayout.CENTER, 35, 0));
        contenedorPasos.setOpaque(false);

        for (int i = 0; i < 4; i++) {
            JPanel paso = crearIndicadorPaso(i + 1, NOMBRES_PASOS[i], i);
            contenedorPasos.add(paso);

            // Linea conectora entre pasos (excepto despues del ultimo)
            if (i < 3) {
                JLabel linea = new JLabel("________");
                linea.setForeground(EstiloApp.GRIS_BORDE);
                contenedorPasos.add(linea);
            }
        }

        barra.add(contenedorPasos, BorderLayout.CENTER);
        return barra;
    }

    // Crea un circulo numerado con su etiqueta debajo (ej: "1 Carta").
    private JPanel crearIndicadorPaso(int numero, String nombre, int indice) {
        JPanel contenedor = new JPanel(new BorderLayout(0, 6));
        contenedor.setOpaque(false);

        JLabel circulo = new JLabel(String.valueOf(numero), SwingConstants.CENTER);
        circulo.setOpaque(true);
        circulo.setFont(new Font(EstiloApp.FAMILIA, Font.BOLD, 14));
        circulo.setPreferredSize(new Dimension(32, 32));
        circulo.setForeground(EstiloApp.BLANCO);
        circulosPaso[indice] = circulo;

        JLabel texto = new JLabel(nombre, SwingConstants.CENTER);
        texto.setFont(EstiloApp.FUENTE_TEXTO_BOLD);
        textosPaso[indice] = texto;

        JPanel envoltura = new JPanel(new FlowLayout(FlowLayout.CENTER));
        envoltura.setOpaque(false);
        envoltura.add(circulo);

        contenedor.add(envoltura, BorderLayout.NORTH);
        contenedor.add(texto, BorderLayout.SOUTH);
        return contenedor;
    }

    /**
      Actualiza los colores de los 4 indicadores de paso segun
      el estado actual del pedido. El paso activo se pinta en
      rojo; los pasos ya completados o pendientes se pintan gris.
      Este metodo se llama automaticamente al refrescar la GUI.
     */
    public void actualizar() {
        String estadoActual = contexto.getNombreEstado();
        int indiceActivo = 0;
        for (int i = 0; i < CLAVES_ESTADO.length; i++) {
            if (CLAVES_ESTADO[i].equals(estadoActual)) {
                indiceActivo = i;
                break;
            }
        }

        for (int i = 0; i < 4; i++) {
            boolean activo = (i == indiceActivo);
            boolean completado = (i < indiceActivo);
            Color colorCirculo = (activo || completado) ? EstiloApp.ROJO_PRINCIPAL : EstiloApp.GRIS_BORDE;
            circulosPaso[i].setBackground(colorCirculo);
            textosPaso[i].setForeground(activo ? EstiloApp.NEGRO_TEXTO : EstiloApp.GRIS_TEXTO);
        }
        revalidate();
        repaint();
    }
}

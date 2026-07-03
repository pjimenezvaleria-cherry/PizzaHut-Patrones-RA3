package pizzahut.gui;

import pizzahut.observer.CarritoPedido;
import pizzahut.state.ContextoPedido;
import pizzahut.strategy.CalculadoraPago;

import javax.swing.*;
import java.awt.*;

/**
  VENTANA PRINCIPAL: PizzaHutApp
  -----------------------------------------------------------
  Esta es la unica ventana que en lugar de
  usar pestanas o multiples ventanas, el area central cambia
  de contenido segun el estado actual del pedido (Patron
  State), mientras que el carrito lateral (Patron Observer)
  permanece visible y se actualiza solo siempre,
  excepto en la pantalla final de Preparacion.

  Esta clase conecta los 4 patrones de comportamiento:
    - Crea el CarritoPedido (Subject del Observer)
    - Crea el ContextoPedido (Context del State) y se
      registra para refrescar la pantalla cada vez que el
      estado cambia
    - Crea la CalculadoraPago (Context del Strategy)
    - Los botones de cada panel disparan los Command
      concretos que modifican carrito, pago o estado
  -----------------------------------------------------------
 */
public class PizzaHutApp extends JFrame {

    // Objetos centrales de los 4 patrones de comportamiento
    private final CarritoPedido carrito;
    private final ContextoPedido contexto;
    private final CalculadoraPago calculadora;

    // Componentes de la ventana que necesitan refrescarse al cambiar de estado
    private PanelHeader panelHeader;
    private PanelNavegacion panelNavegacion;
    private JPanel areaPrincipal;       // contenedor central que cambia de contenido

    /* Lista de paneles actualmente suscritos al carrito como observadores.
     Se usa para desuscribirlos cada vez que se cambia de pantalla y
     evitar que paneles viejos sigan reaccionando a cambios del carrito.
     */
    private final java.util.List<pizzahut.observer.CarritoObserver> observadoresActivos = new java.util.ArrayList<>();

    public PizzaHutApp() {
        // Inicializa los objetos de los 4 patrones de comportamiento
        carrito = new CarritoPedido();
        contexto = new ContextoPedido(carrito);
        calculadora = new CalculadoraPago();

        configurarVentana();
        construirInterfaz();

        // Cada vez que el estado cambie, este callback reconstruye el area principal con el panel correspondiente (Patron State)
        contexto.setOnCambioEstado(this::refrescarPantalla);

        refrescarPantalla(); // dibuja la pantalla inicial (Carta)
    }

    // Configura titulo, tamano y comportamiento basico de la ventana.
    private void configurarVentana() {
        setTitle("Pizza Hut - Sistema de Pedidos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1400, 850);
        setMinimumSize(new Dimension(1100, 700));
        setLocationRelativeTo(null);
        getContentPane().setBackground(EstiloApp.GRIS_CLARO);
    }

    // Construye la estructura fija de la ventana (header, area central, navegacion).
    private void construirInterfaz() {
        setLayout(new BorderLayout());

        panelHeader = new PanelHeader(contexto);
        add(panelHeader, BorderLayout.NORTH);

        panelNavegacion = new PanelNavegacion(contexto);
        add(panelNavegacion, BorderLayout.SOUTH);

        // El area principal es un panel vacio que se rellena dinamicamente
        // segun el estado actual cada vez que refrescarPantalla() se ejecuta
        areaPrincipal = new JPanel(new BorderLayout());
        areaPrincipal.setBackground(EstiloApp.GRIS_CLARO);
        areaPrincipal.setBorder(BorderFactory.createEmptyBorder(
            EstiloApp.PADDING_SECCION, EstiloApp.PADDING_SECCION, EstiloApp.PADDING_SECCION, 0));
        add(areaPrincipal, BorderLayout.CENTER);
    }

    /**
      Metodo central, se llama cada vez que el
      estado del pedido cambia (registrado como callback en
      ContextoPedido). Reconstruye el area principal mostrando
      el panel correspondiente al estado actual, y muestra u
      oculta el carrito lateral segun corresponda.
     */
    private void refrescarPantalla() {
        /* Antes de reconstruir, se quitan del carrito los observadores
         de la pantalla anterior. Sin este paso, cada cambio de estado
         deja "vivos" paneles viejos suscritos al carrito, y estos
         siguen intentando actualizarse aunque ya no esten visibles,
         lo que rompe el resumen del pedido y el carrito lateral.
         */
        for (pizzahut.observer.CarritoObserver obsViejo : observadoresActivos) {
            carrito.eliminarObservador(obsViejo);
        }
        observadoresActivos.clear();

        areaPrincipal.removeAll();

        String estado = contexto.getNombreEstado();
        JPanel panelContenido;
        boolean mostrarCarritoLateral = true;

        switch (estado) {
            case "NUEVO_PEDIDO" -> panelContenido = new PanelCarta(carrito);
            case "PERSONALIZACION" -> {
                PanelPersonalizacion p = new PanelPersonalizacion(carrito);
                observadoresActivos.add(p);
                panelContenido = p;
            }
            case "PAGO" -> {
                PanelPago p = new PanelPago(carrito, contexto, calculadora);
                observadoresActivos.add(p);
                panelContenido = p;
            }
            case "PREPARACION" -> {
                PanelPreparacion p = new PanelPreparacion(carrito, contexto, calculadora);
                observadoresActivos.add(p);
                panelContenido = p;
                mostrarCarritoLateral = false; // ya no aplica editar el carrito
            }
            default -> panelContenido = new PanelCarta(carrito);
        }

        areaPrincipal.add(panelContenido, BorderLayout.CENTER);

        if (mostrarCarritoLateral) {
            PanelCarritoLateral panelCarritoLateral = new PanelCarritoLateral(carrito, contexto);
            observadoresActivos.add(panelCarritoLateral);
            areaPrincipal.add(panelCarritoLateral, BorderLayout.EAST);
        }

        // Refresca tambien la barra de pasos y el boton Atras
        panelHeader.actualizar();
        panelNavegacion.actualizar();

        // Repinta toda la ventana para reflejar los cambios
        areaPrincipal.revalidate();
        areaPrincipal.repaint();
    }
}

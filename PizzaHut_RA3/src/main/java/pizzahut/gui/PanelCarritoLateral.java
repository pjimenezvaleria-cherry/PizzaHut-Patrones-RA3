package pizzahut.gui;

import pizzahut.command.EliminarPizzaCommand;
import pizzahut.modelo.Pizza;
import pizzahut.observer.CarritoObserver;
import pizzahut.observer.CarritoPedido;
import pizzahut.state.ContextoPedido;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * PANEL: PanelCarritoLateral
  -----------------------------------------------------------
  Panel derecho que permanece SIEMPRE visible sin importar en
  que pantalla del flujo este el cliente (Carta, Personaliza-
  cion o Pago). Muestra la lista de pizzas en el carrito y
  los botones para avanzar en el flujo (Personalizar / Ir a
  Pagar).

  Se implementa CarritoObserver: cada vez que el carrito cambia
  (se agrega una pizza, se elimina, o se modifica su precio
  por personalizacion). Se actualiza solo.
  -----------------------------------------------------------
 */
public class PanelCarritoLateral extends JPanel implements CarritoObserver {

    private final CarritoPedido carrito;
    private final ContextoPedido contexto;

    private JLabel lblCantidadBadge;
    private JPanel contenedorItems;
    private JButton btnIrAPagar;
    private JButton btnPersonalizar;

    public PanelCarritoLateral(CarritoPedido carrito, ContextoPedido contexto) {
        this.carrito = carrito;
        this.contexto = contexto;

        setLayout(new BorderLayout());
        setBackground(EstiloApp.GRIS_CLARO);
        setPreferredSize(new Dimension(340, 0));

        add(crearTarjetaCarrito(), BorderLayout.CENTER);

        // Se suscribe al carrito para refrescarse automaticamente (Patron Observer)
        carrito.agregarObservador(this);
        onCarritoActualizado();
    }

    // Tarjeta unica: titulo "Carrito de compras", lista de items y botones de accion.
    private JPanel crearTarjetaCarrito() {
        JPanel tarjeta = ComponentesUI.crearTarjeta();
        tarjeta.setLayout(new BorderLayout(0, 14));

        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setOpaque(false);

        JLabel titulo = new JLabel("CARRITO DE COMPRAS");
        titulo.setFont(EstiloApp.FUENTE_SUBTITULO);

        lblCantidadBadge = new JLabel("0", SwingConstants.CENTER);
        lblCantidadBadge.setOpaque(true);
        lblCantidadBadge.setBackground(EstiloApp.ROJO_PRINCIPAL);
        lblCantidadBadge.setForeground(EstiloApp.BLANCO);
        lblCantidadBadge.setFont(EstiloApp.FUENTE_TEXTO_BOLD);
        lblCantidadBadge.setPreferredSize(new Dimension(26, 26));

        JPanel contTitulo = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        contTitulo.setOpaque(false);
        contTitulo.add(titulo);
        contTitulo.add(lblCantidadBadge);

        encabezado.add(contTitulo, BorderLayout.WEST);

        contenedorItems = new JPanel();
        contenedorItems.setLayout(new BoxLayout(contenedorItems, BoxLayout.Y_AXIS));
        contenedorItems.setOpaque(false);

        JScrollPane scroll = new JScrollPane(contenedorItems);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(EstiloApp.BLANCO);
        scroll.getVerticalScrollBar().setUnitIncrement(14);

        // Botones de accion: Personalizar (si hay items) e Ir a Pagar
        JPanel botones = new JPanel(new GridLayout(2, 1, 0, 10));
        botones.setOpaque(false);
        botones.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        btnPersonalizar = ComponentesUI.crearBotonOutline("Personalizar", EstiloApp.ROJO_PRINCIPAL);
        btnPersonalizar.setPreferredSize(new Dimension(0, EstiloApp.ALTO_BOTON));
        btnPersonalizar.addActionListener(e -> contexto.irAPersonalizar());

        btnIrAPagar = ComponentesUI.crearBoton("Ir a Pagar", EstiloApp.ROJO_PRINCIPAL);
        btnIrAPagar.setPreferredSize(new Dimension(0, EstiloApp.ALTO_BOTON));
        btnIrAPagar.addActionListener(e -> contexto.irAPagar());

        botones.add(btnPersonalizar);
        botones.add(btnIrAPagar);

        tarjeta.add(encabezado, BorderLayout.NORTH);
        tarjeta.add(scroll, BorderLayout.CENTER);
        tarjeta.add(botones, BorderLayout.SOUTH);
        return tarjeta;
    }

    /**
      Metodo del Patron Observer: se ejecuta automaticamente
      cada vez que el CarritoPedido notifica un cambio. Aqui se
      reconstruye la lista de items y la disponibilidad de los
      botones de accion.
     */
    @Override
    public void onCarritoActualizado() {
        actualizarListaItems();
        actualizarDisponibilidadBotones();
    }

    // Reconstruye la lista visual de pizzas en el carrito.
    private void actualizarListaItems() {
        contenedorItems.removeAll();

        List<Pizza> pizzas = carrito.getPizzas();
        if (pizzas.isEmpty()) {
            JLabel vacio = new JLabel("Tu carrito esta vacio");
            vacio.setFont(EstiloApp.FUENTE_TEXTO);
            vacio.setForeground(EstiloApp.GRIS_TEXTO);
            vacio.setBorder(BorderFactory.createEmptyBorder(15, 5, 15, 5));
            contenedorItems.add(vacio);
        } else {
            for (Pizza pizza : pizzas) {
                contenedorItems.add(crearFilaItem(pizza));
                contenedorItems.add(Box.createVerticalStrut(8));
            }
        }
        contenedorItems.revalidate();
        contenedorItems.repaint();
    }

    // Crea una fila individual del carrito: nombre, personalizacion, precio y boton eliminar.
    private JPanel crearFilaItem(Pizza pizza) {
        JPanel fila = new JPanel(new BorderLayout());
        fila.setOpaque(false);
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
        fila.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));

        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);

        JLabel nombre = new JLabel(pizza.getNombre() + " (" + pizza.getTamano() + ")");
        nombre.setFont(EstiloApp.FUENTE_TEXTO_BOLD);

        JLabel detalle = new JLabel(pizza.getResumenPersonalizacion());
        detalle.setFont(EstiloApp.FUENTE_PEQUENA);
        detalle.setForeground(EstiloApp.GRIS_TEXTO);

        info.add(nombre);
        info.add(detalle);

        JPanel ladoDerecho = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        ladoDerecho.setOpaque(false);

        JLabel precio = new JLabel("S/" + String.format("%.2f", pizza.getPrecioFinal()));
        precio.setFont(EstiloApp.FUENTE_PRECIO);

        JButton eliminar = new JButton("X");
        eliminar.setFont(EstiloApp.FUENTE_PEQUENA);
        eliminar.setForeground(EstiloApp.ROJO_PRINCIPAL);
        eliminar.setBorderPainted(false);
        eliminar.setContentAreaFilled(false);
        eliminar.setFocusPainted(false);
        eliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Al eliminar, se ejecuta el comando correspondiente (Patron Command),
        // que a su vez notifica al carrito y este panel se refresca solo.
        eliminar.addActionListener(e -> {
            new EliminarPizzaCommand(carrito, pizza.getIdCarrito()).ejecutar();
        });

        ladoDerecho.add(precio);
        ladoDerecho.add(eliminar);

        fila.add(info, BorderLayout.WEST);
        fila.add(ladoDerecho, BorderLayout.EAST);
        return fila;
    }

    // Actualiza el badge con la cantidad de items en el carrito.
    private void actualizarResumen() {
        lblCantidadBadge.setText(String.valueOf(carrito.getCantidadItems()));
    }

    // Habilita/inhabilita y muestra/oculta los botones de accion segun si hay items en el carrito.
    private void actualizarDisponibilidadBotones() {
        actualizarResumen();
        boolean hayItems = !carrito.estaVacio();
        btnPersonalizar.setVisible(hayItems);
        btnIrAPagar.setEnabled(hayItems);
    }
}

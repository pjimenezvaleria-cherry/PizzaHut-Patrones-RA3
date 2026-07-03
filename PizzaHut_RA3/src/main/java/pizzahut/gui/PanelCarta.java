package pizzahut.gui;

import pizzahut.command.AgregarPizzaCommand;
import pizzahut.modelo.ItemMenu;
import pizzahut.modelo.MenuPizzaHut;
import pizzahut.observer.CarritoPedido;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
  PANEL: PanelCarta
  -----------------------------------------------------------
  Primera pantalla del flujo (estado NUEVO_PEDIDO). Muestra
  la lista completa de pizzas disponibles en el menu, cada
  una con un boton "Agregar" que ejecuta un AgregarPizzaCommand
  (Patron Command) para sumarla al carrito.

  Esta pantalla NO conoce el carrito directamente mas que para
  pasarlo al comando; toda la actualizacion visual del carrito
  ocurre en otro panel via el Patron Observer.
  -----------------------------------------------------------
 */
public class PanelCarta extends JPanel {

    private final CarritoPedido carrito;

    public PanelCarta(CarritoPedido carrito) {
        this.carrito = carrito;
        setLayout(new BorderLayout());
        setBackground(EstiloApp.GRIS_CLARO);
        setBorder(BorderFactory.createEmptyBorder(0, 0, 0, EstiloApp.PADDING_SECCION));

        add(crearTarjetaMenu(), BorderLayout.CENTER);
    }

    // Construye la tarjeta blanca que contiene el titulo y la lista de pizzas.
    private JPanel crearTarjetaMenu() {
        JPanel tarjeta = ComponentesUI.crearTarjeta();
        tarjeta.setLayout(new BorderLayout(0, 15));

        JLabel titulo = new JLabel("CARTA DE PIZZA HUT");
        titulo.setFont(EstiloApp.FUENTE_TITULO);

        tarjeta.add(titulo, BorderLayout.NORTH);
        tarjeta.add(crearListaScrollable(), BorderLayout.CENTER);

        return tarjeta;
    }

    // Lista vertical con scroll de todas las pizzas del menu.
    private JScrollPane crearListaScrollable() {
        JPanel listaCompleta = new JPanel();
        listaCompleta.setLayout(new BoxLayout(listaCompleta, BoxLayout.Y_AXIS));
        listaCompleta.setOpaque(false);

        List<ItemMenu> carta = MenuPizzaHut.getCarta();
        for (int i = 0; i < carta.size(); i++) {
            listaCompleta.add(crearFilaItem(carta.get(i)));
            if (i < carta.size() - 1) {
                listaCompleta.add(crearSeparador());
            }
        }

        JScrollPane scroll = new JScrollPane(listaCompleta);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(EstiloApp.BLANCO);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        return scroll;
    }

    // Una fila del menu (pizza): nombre, precio y boton para agregar al carrito.
    private JPanel crearFilaItem(ItemMenu item) {
        JPanel fila = new JPanel(new BorderLayout());
        fila.setOpaque(false);
        fila.setBorder(BorderFactory.createEmptyBorder(14, 4, 14, 4));
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        JLabel nombre = new JLabel(item.getNombre().toUpperCase());
        nombre.setFont(EstiloApp.FUENTE_SUBTITULO);

        JPanel ladoDerecho = new JPanel(new FlowLayout(FlowLayout.RIGHT, 25, 0));
        ladoDerecho.setOpaque(false);

        JLabel precio = new JLabel("S/" + (int) item.getPrecio());
        precio.setFont(EstiloApp.FUENTE_PRECIO);
        precio.setForeground(EstiloApp.ROJO_PRINCIPAL);

        JButton agregar = ComponentesUI.crearBotonOutline("Agregar +", EstiloApp.NARANJA_TIEMPO);
        agregar.setPreferredSize(new Dimension(130, 40));

        // Al hacer clic, se crea y ejecuta el comando que agrega el item al carrito.
        // El carrito se encarga de notificar a los observadores automaticamente.
        agregar.addActionListener(e -> {
            new AgregarPizzaCommand(carrito, item).ejecutar();
        });

        ladoDerecho.add(precio);
        ladoDerecho.add(agregar);

        fila.add(nombre, BorderLayout.WEST);
        fila.add(ladoDerecho, BorderLayout.EAST);
        return fila;
    }

    // Linea fina gris para separar visualmente cada item del menu.
    private JSeparator crearSeparador() {
        JSeparator sep = new JSeparator();
        sep.setForeground(EstiloApp.GRIS_BORDE);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        return sep;
    }
}

package pizzahut.gui;

import pizzahut.command.AgregarIngredienteCommand;
import pizzahut.command.QuitarIngredienteCommand;
import pizzahut.command.ToggleIngredienteBaseCommand;
import pizzahut.modelo.IngredienteExtra;
import pizzahut.modelo.MenuPizzaHut;
import pizzahut.modelo.Pizza;
import pizzahut.observer.CarritoObserver;
import pizzahut.observer.CarritoPedido;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
  PANEL: PanelPersonalizacion
  -----------------------------------------------------------
  Segunda pantalla del flujo (estado PERSONALIZACION). Muestra
  todas las pizzas que el cliente tiene en el carrito, y para
  cada una permite:
    - Quitar ingredientes de la receta original (checkboxes)
    - Agregar ingredientes extra con costo adicional (botones)

  Cada accion del usuario se encapsula en un comando concreto
  (AgregarIngredienteCommand, QuitarIngredienteCommand,
  ToggleIngredienteBaseCommand) que modifica el precio de la
  pizza y notifica el cambio. Como este panel implementa
  CarritoObserver, se reconstruye solo cuando el carrito
  cambia (carrito, resumen, total).
  -----------------------------------------------------------
 */
public class PanelPersonalizacion extends JPanel implements CarritoObserver {

    private final CarritoPedido carrito;
    private final JPanel contenedorPizzas;

    public PanelPersonalizacion(CarritoPedido carrito) {
        this.carrito = carrito;
        setLayout(new BorderLayout());
        setBackground(EstiloApp.GRIS_CLARO);
        setBorder(BorderFactory.createEmptyBorder(0, 0, 0, EstiloApp.PADDING_SECCION));

        JPanel tarjeta = ComponentesUI.crearTarjeta();
        tarjeta.setLayout(new BorderLayout(0, 15));

        JLabel titulo = new JLabel("PERSONALIZA TUS PIZZAS");
        titulo.setFont(EstiloApp.FUENTE_TITULO);
        tarjeta.add(titulo, BorderLayout.NORTH);

        // Contenedor vertical donde se dibuja una tarjeta por cada pizza del carrito
        contenedorPizzas = new JPanel();
        contenedorPizzas.setLayout(new BoxLayout(contenedorPizzas, BoxLayout.Y_AXIS));
        contenedorPizzas.setOpaque(false);

        JScrollPane scroll = new JScrollPane(contenedorPizzas);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(EstiloApp.BLANCO);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        tarjeta.add(scroll, BorderLayout.CENTER);

        add(tarjeta, BorderLayout.CENTER);

        // Se suscribe al carrito para reconstruirse cada vez que algo cambia
        carrito.agregarObservador(this);
        reconstruirContenido();
    }

    /**
      Metodo del Patron Observer: se llama automaticamente cuando
      el carrito notifica un cambio (pizza agregada/quitada o
      ingrediente modificado). Vuelve a dibujar todas las tarjetas
      de personalizacion con los datos actualizados.
     */
    @Override
    public void onCarritoActualizado() {
        reconstruirContenido();
    }

    // Reconstruye desde cero la lista de tarjetas de personalizacion.
    private void reconstruirContenido() {
        contenedorPizzas.removeAll();

        List<Pizza> pizzas = carrito.getPizzas();
        if (pizzas.isEmpty()) {
            JLabel vacio = new JLabel("No hay pizzas en el carrito para personalizar.");
            vacio.setFont(EstiloApp.FUENTE_TEXTO);
            vacio.setForeground(EstiloApp.GRIS_TEXTO);
            vacio.setBorder(BorderFactory.createEmptyBorder(20, 5, 20, 5));
            contenedorPizzas.add(vacio);
        } else {
            for (Pizza pizza : pizzas) {
                contenedorPizzas.add(crearTarjetaPizza(pizza));
                contenedorPizzas.add(Box.createVerticalStrut(15));
            }
        }

        contenedorPizzas.revalidate();
        contenedorPizzas.repaint();
    }

    // Crea la tarjeta de personalizacion individual de una pizza del carrito.
    private JPanel crearTarjetaPizza(Pizza pizza) {
        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BorderLayout(0, 10));
        tarjeta.setBackground(EstiloApp.GRIS_CLARO);
        tarjeta.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        tarjeta.setMaximumSize(new Dimension(Integer.MAX_VALUE, 260));
        tarjeta.setAlignmentX(Component.LEFT_ALIGNMENT);

        // --- Encabezado: nombre de la pizza y precio actualizado ---
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setOpaque(false);

        JLabel nombre = new JLabel(pizza.getNombre() + " (" + pizza.getTamano() + ")");
        nombre.setFont(EstiloApp.FUENTE_SUBTITULO);

        JLabel precio = new JLabel("S/" + String.format("%.2f", pizza.getPrecioFinal()));
        precio.setFont(EstiloApp.FUENTE_PRECIO);
        precio.setForeground(EstiloApp.ROJO_PRINCIPAL);

        encabezado.add(nombre, BorderLayout.WEST);
        encabezado.add(precio, BorderLayout.EAST);

        // --- Cuerpo: dos columnas (ingredientes base (los cuales se pueden quitar) | agregar extras) ---
        JPanel cuerpo = new JPanel(new GridLayout(1, 2, 20, 0));
        cuerpo.setOpaque(false);
        cuerpo.add(crearColumnaQuitarBase(pizza));
        cuerpo.add(crearColumnaAgregarExtra(pizza));

        tarjeta.add(encabezado, BorderLayout.NORTH);
        tarjeta.add(cuerpo, BorderLayout.CENTER);
        return tarjeta;
    }

    // Columna izquierda: checkboxes para quitar ingredientes de la receta base.
    private JPanel crearColumnaQuitarBase(Pizza pizza) {
        JPanel columna = new JPanel();
        columna.setLayout(new BoxLayout(columna, BoxLayout.Y_AXIS));
        columna.setOpaque(false);

        JLabel titulo = new JLabel("Ingredientes de la receta:");
        titulo.setFont(EstiloApp.FUENTE_TEXTO_BOLD);
        columna.add(titulo);
        columna.add(Box.createVerticalStrut(6));

        // Busca el item de menu original para saber los ingredientes base
        List<String> ingredientesBase = buscarIngredientesBase(pizza.getNombre());

        for (String ingrediente : ingredientesBase) {
            boolean quitado = pizza.getIngredientesQuitados().contains(ingrediente);

            JCheckBox check = new JCheckBox(ingrediente, !quitado);
            check.setOpaque(false);
            check.setFont(EstiloApp.FUENTE_TEXTO);

            // Si el usuario desmarca, se ejecuta el comando para quitar el ingrediente;
            // si lo vuelve a marcar, se ejecuta para restaurarlo.
            check.addActionListener(e -> {
                boolean seleccionado = check.isSelected();
                new ToggleIngredienteBaseCommand(carrito, pizza, ingrediente, !seleccionado).ejecutar();
            });
            columna.add(check);
        }

        return columna;
    }

    // Columna derecha: lista de ingredientes extra disponibles para agregar.
    private JPanel crearColumnaAgregarExtra(Pizza pizza) {
        JPanel columna = new JPanel();
        columna.setLayout(new BoxLayout(columna, BoxLayout.Y_AXIS));
        columna.setOpaque(false);

        JLabel titulo = new JLabel("Agregar extras:");
        titulo.setFont(EstiloApp.FUENTE_TEXTO_BOLD);
        columna.add(titulo);
        columna.add(Box.createVerticalStrut(6));

        for (IngredienteExtra ingrediente : MenuPizzaHut.getIngredientesDisponibles()) {
            boolean yaAgregado = pizza.getIngredientesAgregados().contains(ingrediente);

            JCheckBox check = new JCheckBox(ingrediente.toString(), yaAgregado);
            check.setOpaque(false);
            check.setFont(EstiloApp.FUENTE_TEXTO);

            check.addActionListener(e -> {
                if (check.isSelected()) {
                    new AgregarIngredienteCommand(carrito, pizza, ingrediente).ejecutar();
                } else {
                    new QuitarIngredienteCommand(carrito, pizza, ingrediente).ejecutar();
                }
            });
            columna.add(check);
        }

        return columna;
    }

    // Busca en el menu original los ingredientes base de una pizza por su nombre.
    private List<String> buscarIngredientesBase(String nombrePizza) {
        for (var item : MenuPizzaHut.getCarta()) {
            if (item.getNombre().equals(nombrePizza)) {
                return item.getIngredientesBase();
            }
        }
        return List.of();
    }
}

package pizzahut.modelo;

import java.util.ArrayList;
import java.util.List;

/**
  CLASE MODELO: MenuPizzaHut
  -----------------------------------------------------------
  Contiene la lista fija de pizzas disponibles en la carta y
  la lista de ingredientes extra que se pueden agregar durante
  la personalizacion. Es un catalogo de solo lectura que la
  GUI consulta para construir los botones del menu.
  -----------------------------------------------------------
 */
public class MenuPizzaHut {

    // Carta completa de pizzas disponibles
    private static final List<ItemMenu> CARTA = new ArrayList<>();

    // Ingredientes extra disponibles para personalizacion (con su costo)
    private static final List<IngredienteExtra> INGREDIENTES_DISPONIBLES = new ArrayList<>();

    // Bloque estatico: se ejecuta una sola vez al cargar la clase,
    // llena las listas con los datos fijos del negocio.
    static {
        CARTA.add(new ItemMenu("Hawaiana",    35.0, "Con carne",     "Jamon", "Pina", "Queso"));
        CARTA.add(new ItemMenu("Pepperoni",   42.0, "Con carne",     "Pepperoni", "Queso", "Salsa de tomate"));
        CARTA.add(new ItemMenu("Vegetariana", 38.0, "Vegetariana",   "Pimiento", "Champinon", "Aceituna", "Queso"));
        CARTA.add(new ItemMenu("Margarita",   32.0, "Vegetariana",   "Tomate", "Mozzarella", "Albahaca"));
        CARTA.add(new ItemMenu("4 Estaciones", 40.0, "Familiar",     "Jamon", "Champinon", "Aceituna", "Pimiento"));
        CARTA.add(new ItemMenu("BBQ Chicken", 45.0, "Con carne",     "Pollo", "Salsa BBQ", "Cebolla", "Queso"));

        INGREDIENTES_DISPONIBLES.add(new IngredienteExtra("Queso extra",       3.50));
        INGREDIENTES_DISPONIBLES.add(new IngredienteExtra("Borde relleno",     5.00));
        INGREDIENTES_DISPONIBLES.add(new IngredienteExtra("Pepperoni extra",  4.50));
        INGREDIENTES_DISPONIBLES.add(new IngredienteExtra("Champinones",      3.00));
        INGREDIENTES_DISPONIBLES.add(new IngredienteExtra("Aceitunas",        2.50));
        INGREDIENTES_DISPONIBLES.add(new IngredienteExtra("Salsa picante",    1.50));
    }

    public static List<ItemMenu> getCarta() {
        return CARTA;
    }

    public static List<IngredienteExtra> getIngredientesDisponibles() {
        return INGREDIENTES_DISPONIBLES;
    }
}

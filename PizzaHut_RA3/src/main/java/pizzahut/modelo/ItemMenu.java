package pizzahut.modelo;

import java.util.List;
import java.util.Arrays;

/**
  CLASE MODELO: ItemMenu
  -----------------------------------------------------------
  Representa una pizza disponible en la carta (menu) antes de
  ser agregada al carrito. Contiene el nombre, precio base,
  categoria de la receta original
  -----------------------------------------------------------
 */
public class ItemMenu {

    private final String nombre;
    private final double precio;
    private final String categoria;          // "Vegetariana", "Con carne", "Familiar", "Clasica"
    private final List<String> ingredientesBase;

    public ItemMenu(String nombre, double precio, String categoria, String... ingredientesBase) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.ingredientesBase = Arrays.asList(ingredientesBase);
    }

    public String getNombre()      { return nombre; }
    public double getPrecio()      { return precio; }
    public String getCategoria()   { return categoria; }
    public List<String> getIngredientesBase() { return ingredientesBase; }
}

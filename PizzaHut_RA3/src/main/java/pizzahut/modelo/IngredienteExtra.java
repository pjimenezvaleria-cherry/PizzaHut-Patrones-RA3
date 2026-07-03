package pizzahut.modelo;

/**
  CLASE MODELO: IngredienteExtra
  -----------------------------------------------------------
  Representa un ingrediente adicional que el cliente puede
  agregar a una pizza durante la personalizacion. Cada
  ingrediente tiene un nombre y un costo adicional fijo.
  -----------------------------------------------------------
 */
public class IngredienteExtra {

    private final String nombre;
    private final double precio;

    public IngredienteExtra(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }

    @Override
    public String toString() {
        return nombre + " (+S/." + String.format("%.2f", precio) + ")";
    }

    // Dos ingredientes son iguales si tienen el mismo nombre
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof IngredienteExtra)) return false;
        return nombre.equals(((IngredienteExtra) o).nombre);
    }

    @Override
    public int hashCode() {
        return nombre.hashCode();
    }
}

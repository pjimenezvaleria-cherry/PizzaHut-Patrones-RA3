package pizzahut.modelo;

import java.util.ArrayList;
import java.util.List;

/**
  CLASE MODELO: Pizza
  -----------------------------------------------------------
  Representa una pizza del menu que el cliente puede agregar
  al carrito. Cada pizza tiene un precio base y puede llevar
  ingredientes extra agregados o ingredientes base quitados,
  lo que modifica su precio final.

  Esta clase NO es un patron de diseno por si misma; es el
  objeto de datos que los patrones (los 4 usados en este RA)
  manipulan a lo largo de la aplicacion.
  -----------------------------------------------------------
 */
public class Pizza {

    // Identificador unico dentro del carrito (para poder editar/quitar)
    private final String idCarrito;

    // Datos base de la pizza (vienen del menu)
    private final String nombre;
    private final double precioBase;
    private final String tamano;

    // Personalizacion: ingredientes que el cliente agrego (con costo extra)
    private final List<IngredienteExtra> ingredientesAgregados = new ArrayList<>();

    // Personalizacion: ingredientes base que el cliente decidio quitar
    private final List<String> ingredientesQuitados = new ArrayList<>();

    public Pizza(String idCarrito, String nombre, double precioBase, String tamano) {
        this.idCarrito = idCarrito;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.tamano = tamano;
    }

    // Agrega un ingrediente extra (ej: "Queso extra", costo +3.50)
    public void agregarIngrediente(IngredienteExtra ingrediente) {
        ingredientesAgregados.add(ingrediente);
    }

    // Quita un ingrediente extra previamente agregado
    public void quitarIngredienteAgregado(IngredienteExtra ingrediente) {
        ingredientesAgregados.remove(ingrediente);
    }

    // Marca un ingrediente base (de la receta original) como quitado
    public void quitarIngredienteBase(String nombreIngrediente) {
        if (!ingredientesQuitados.contains(nombreIngrediente)) {
            ingredientesQuitados.add(nombreIngrediente);
        }
    }

    // Revierte la quita de un ingrediente base (lo vuelve a incluir)
    public void restaurarIngredienteBase(String nombreIngrediente) {
        ingredientesQuitados.remove(nombreIngrediente);
    }

    /**
      Calcula el precio final de esta pizza individual:
      precio base + suma de todos los ingredientes agregados.
      (Quitar ingredientes base no descuenta precio, solo cambia receta).
     */
    public double getPrecioFinal() {
        double extra = 0.0;
        for (IngredienteExtra ing : ingredientesAgregados) {
            extra += ing.getPrecio();
        }
        return precioBase + extra;
    }

    // Texto resumen de la personalizacion para mostrar en el carrito.
    public String getResumenPersonalizacion() {
        if (ingredientesAgregados.isEmpty() && ingredientesQuitados.isEmpty()) {
            return "Receta original";
        }
        StringBuilder sb = new StringBuilder();
        if (!ingredientesAgregados.isEmpty()) {
            sb.append("+ ");
            for (int i = 0; i < ingredientesAgregados.size(); i++) {
                sb.append(ingredientesAgregados.get(i).getNombre());
                if (i < ingredientesAgregados.size() - 1) sb.append(", ");
            }
        }
        if (!ingredientesQuitados.isEmpty()) {
            if (sb.length() > 0) sb.append("  ");
            sb.append("- ").append(String.join(", ", ingredientesQuitados));
        }
        return sb.toString();
    }

    public String getIdCarrito()        { return idCarrito; }
    public String getNombre()           { return nombre; }
    public double getPrecioBase()       { return precioBase; }
    public String getTamano()           { return tamano; }
    public List<IngredienteExtra> getIngredientesAgregados() { return ingredientesAgregados; }
    public List<String> getIngredientesQuitados()            { return ingredientesQuitados; }
}

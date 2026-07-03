package pizzahut.command;

import pizzahut.modelo.Pizza;
import pizzahut.observer.CarritoPedido;

/**
  PATRON COMMAND - ConcreteCommand: Quitar/Restaurar Ingrediente Base
  -----------------------------------------------------------
  Encapsula la accion de marcar (o desmarcar) un ingrediente
  de la receta original como "quitado" durante la
  personalizacion. Por ejemplo, un cliente alergico al jamon
  puede quitarlo de su Pizza Hawaiana.
  -----------------------------------------------------------
 */
public class ToggleIngredienteBaseCommand implements AccionPedido {

    private final CarritoPedido carrito;
    private final Pizza pizza;
    private final String nombreIngrediente;
    private final boolean quitar; // true = quitar, false = restaurar

    public ToggleIngredienteBaseCommand(CarritoPedido carrito, Pizza pizza,
                                          String nombreIngrediente, boolean quitar) {
        this.carrito = carrito;
        this.pizza = pizza;
        this.nombreIngrediente = nombreIngrediente;
        this.quitar = quitar;
    }

    @Override
    public void ejecutar() {
        if (quitar) {
            pizza.quitarIngredienteBase(nombreIngrediente);
        } else {
            pizza.restaurarIngredienteBase(nombreIngrediente);
        }
        carrito.notificarCambioPersonalizacion();
    }
}

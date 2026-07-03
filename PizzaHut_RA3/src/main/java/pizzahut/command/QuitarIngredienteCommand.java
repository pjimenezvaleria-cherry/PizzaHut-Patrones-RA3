package pizzahut.command;

import pizzahut.modelo.IngredienteExtra;
import pizzahut.modelo.Pizza;
import pizzahut.observer.CarritoPedido;

/**
  PATRON COMMAND - ConcreteCommand: Quitar Ingrediente Extra
  -----------------------------------------------------------
  Encapsula la accion inversa a AgregarIngredienteCommand:
  remueve un ingrediente extra previamente agregado a la
  pizza durante la personalizacion.
  -----------------------------------------------------------
 */
public class QuitarIngredienteCommand implements AccionPedido {

    private final CarritoPedido carrito;
    private final Pizza pizza;
    private final IngredienteExtra ingrediente;

    public QuitarIngredienteCommand(CarritoPedido carrito, Pizza pizza, IngredienteExtra ingrediente) {
        this.carrito = carrito;
        this.pizza = pizza;
        this.ingrediente = ingrediente;
    }

    @Override
    public void ejecutar() {
        pizza.quitarIngredienteAgregado(ingrediente);
        carrito.notificarCambioPersonalizacion();
    }
}

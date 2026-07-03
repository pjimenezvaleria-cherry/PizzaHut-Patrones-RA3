package pizzahut.command;

import pizzahut.modelo.IngredienteExtra;
import pizzahut.modelo.Pizza;
import pizzahut.observer.CarritoPedido;

/**
  PATRON COMMAND - ConcreteCommand: Agregar Ingrediente Extra
  -----------------------------------------------------------
  Encapsula la accion de agregar un ingrediente adicional a
  una pizza que se esta personalizando. Al ejecutarse, modifica
  el precio de esa pizza y notifica el cambio para que el
  carrito y el resumen de pago se actualicen solos.

  Receiver: Pizza (a traves del CarritoPedido para notificar)
  -----------------------------------------------------------
 */
public class AgregarIngredienteCommand implements AccionPedido {

    private final CarritoPedido carrito;
    private final Pizza pizza;
    private final IngredienteExtra ingrediente;

    public AgregarIngredienteCommand(CarritoPedido carrito, Pizza pizza, IngredienteExtra ingrediente) {
        this.carrito = carrito;
        this.pizza = pizza;
        this.ingrediente = ingrediente;
    }

    @Override
    public void ejecutar() {
        pizza.agregarIngrediente(ingrediente);
        // Notifica para que el precio en el carrito y el resumen se actualicen
        carrito.notificarCambioPersonalizacion();
    }
}

package pizzahut.command;

import pizzahut.observer.CarritoPedido;

/**
  PATRON COMMAND - ConcreteCommand: Eliminar Pizza del Carrito
  -----------------------------------------------------------
  Encapsula la accion de quitar una pizza especifica del
  carrito, identificada por su id unico.

  Receiver: CarritoPedido
  -----------------------------------------------------------
 */
public class EliminarPizzaCommand implements AccionPedido {

    private final CarritoPedido carrito;
    private final String idPizzaEnCarrito;

    public EliminarPizzaCommand(CarritoPedido carrito, String idPizzaEnCarrito) {
        this.carrito = carrito;
        this.idPizzaEnCarrito = idPizzaEnCarrito;
    }

    @Override
    public void ejecutar() {
        carrito.eliminarPizza(idPizzaEnCarrito);
    }
}

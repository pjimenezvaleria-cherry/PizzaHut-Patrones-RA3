package pizzahut.command;

import pizzahut.modelo.ItemMenu;
import pizzahut.modelo.Pizza;
import pizzahut.observer.CarritoPedido;

/**
  PATRON COMMAND - ConcreteCommand: Agregar Pizza al Carrito
  -----------------------------------------------------------
  Encapsula la accion de tomar un item de la carta (menu) y
  convertirlo en una pizza dentro del carrito, en su version
  mediana sin personalizacion (el cliente puede personalizarla
  despues desde el carrito).

  Receiver: CarritoPedido
  -----------------------------------------------------------
 */
public class AgregarPizzaCommand implements AccionPedido {

    private final CarritoPedido carrito;
    private final ItemMenu itemMenu;

    public AgregarPizzaCommand(CarritoPedido carrito, ItemMenu itemMenu) {
        this.carrito = carrito;
        this.itemMenu = itemMenu;
    }

    @Override
    public void ejecutar() {
        // Crea una nueva instancia de Pizza a partir del item del menu
        String id = carrito.generarNuevoId();
        Pizza pizza = new Pizza(id, itemMenu.getNombre(), itemMenu.getPrecio(), "Mediana");

        // Agregarla al carrito dispara automaticamente la notificacion
        // a todos los observadores (Patron Observer)
        carrito.agregarPizza(pizza);
    }
}

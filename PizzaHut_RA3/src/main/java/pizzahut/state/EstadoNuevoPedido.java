package pizzahut.state;

/**
  PATRON STATE - ConcreteState: NUEVO_PEDIDO
  -----------------------------------------------------------
  Estado inicial del flujo. Aqui el cliente ve la carta
  completa y puede agregar pizzas al carrito. Desde aqui se
  puede ir a Personalizar (si hay algo en el carrito) o
  saltar directo a Pagar.
  -----------------------------------------------------------
 */
public class EstadoNuevoPedido implements EstadoPedido {

    @Override
    public void irAPersonalizar(ContextoPedido ctx) {
        if (!ctx.getCarrito().estaVacio()) {
            ctx.setEstado(new EstadoPersonalizacion());
        }
        // Si el carrito esta vacio, no hay nada que personalizar (se ignora)
    }

    @Override
    public void irAPagar(ContextoPedido ctx) {
        if (!ctx.getCarrito().estaVacio()) {
            ctx.setEstado(new EstadoPago());
        }
        // Si el carrito esta vacio, no se puede pagar (se ignora)
    }

    @Override
    public void confirmarPago(ContextoPedido ctx) {
        // No aplica en este estado: aun no se llego a pagar
    }

    @Override
    public void volverAtras(ContextoPedido ctx) {
        // Ya estamos en el primer paso, no hay a donde volver
    }

    @Override
    public void nuevoPedido(ContextoPedido ctx) {
        // Ya estamos en un pedido nuevo, no hace nada
    }

    @Override
    public String getNombre() {
        return "NUEVO_PEDIDO";
    }
}

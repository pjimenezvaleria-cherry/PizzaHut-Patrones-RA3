package pizzahut.state;

/**
  PATRON STATE - ConcreteState: PERSONALIZACION
  -----------------------------------------------------------
  Estado opcional del flujo. Aqui el cliente puede agregar o
  quitar ingredientes de las pizzas que ya tiene en el
  carrito. Desde aqui solo se puede avanzar a Pagar o volver
  a la Carta (Nuevo Pedido).
  -----------------------------------------------------------
 */
public class EstadoPersonalizacion implements EstadoPedido {

    @Override
    public void irAPersonalizar(ContextoPedido ctx) {
        // Ya estamos en personalizacion, no hace nada
    }

    @Override
    public void irAPagar(ContextoPedido ctx) {
        if (!ctx.getCarrito().estaVacio()) {
            ctx.setEstado(new EstadoPago());
        }
    }

    @Override
    public void confirmarPago(ContextoPedido ctx) {
        // No aplica todavia: falta pasar por la pantalla de pago
    }

    @Override
    public void volverAtras(ContextoPedido ctx) {
        // Vuelve a la carta para seguir agregando o ver el menu
        ctx.setEstado(new EstadoNuevoPedido());
    }

    @Override
    public void nuevoPedido(ContextoPedido ctx) {
        ctx.setEstado(new EstadoNuevoPedido());
    }

    @Override
    public String getNombre() {
        return "PERSONALIZACION";
    }
}

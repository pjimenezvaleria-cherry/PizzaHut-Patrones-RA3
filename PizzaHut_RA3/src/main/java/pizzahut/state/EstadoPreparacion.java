package pizzahut.state;

/**
  PATRON STATE - ConcreteState: PREPARACION (estado final del flujo)
  -----------------------------------------------------------
  El pedido ya fue pagado y esta siendo preparado en cocina.
  Es un estado de "solo lectura": el cliente ve el resumen
  final y el tiempo estimado, pero no puede modificar nada.
  La unica accion disponible es iniciar un Nuevo Pedido, lo
  que vacia el carrito y reinicia el flujo.
  -----------------------------------------------------------
 */
public class EstadoPreparacion implements EstadoPedido {

    @Override
    public void irAPersonalizar(ContextoPedido ctx) {
        // No aplica: el pedido ya esta pagado y en preparacion
    }

    @Override
    public void irAPagar(ContextoPedido ctx) {
        // No aplica: ya se pago
    }

    @Override
    public void confirmarPago(ContextoPedido ctx) {
        // Ya se confirmo, no hace nada
    }

    @Override
    public void volverAtras(ContextoPedido ctx) {
        // No se permite retroceder un pedido que ya esta en preparacion
    }

    @Override
    public void nuevoPedido(ContextoPedido ctx) {
        // Vacia el carrito y vuelve al inicio del flujo
        ctx.getCarrito().vaciarCarrito();
        ctx.setEstado(new EstadoNuevoPedido());
    }

    @Override
    public String getNombre() {
        return "PREPARACION";
    }
}

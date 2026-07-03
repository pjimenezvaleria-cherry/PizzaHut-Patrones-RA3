package pizzahut.state;

/**
  PATRON STATE - ConcreteState: PAGO
  -----------------------------------------------------------
  En este estado el cliente elige su metodo de pago (Efectivo,
  Tarjeta, Yape o Plin) y confirma. Al confirmar el pago, el
  sistema avanza AUTOMATICAMENTE a Preparacion, sin que el
  cliente tenga que hacer nada mas. Por eso confirmarPago()
  es la unica transicion de salida "hacia adelante" en este
  estado.
  -----------------------------------------------------------
 */
public class EstadoPago implements EstadoPedido {

    @Override
    public void irAPersonalizar(ContextoPedido ctx) {
        // No se permite personalizar despues de llegar a pago
        // (se debe volver atras primero)
    }

    @Override
    public void irAPagar(ContextoPedido ctx) {
        // Ya estamos en pago, no hace nada
    }

    @Override
    public void confirmarPago(ContextoPedido ctx) {
        // Transicion automatica: pago confirmado -> preparacion
        ctx.setEstado(new EstadoPreparacion());
    }

    @Override
    public void volverAtras(ContextoPedido ctx) {
        /* Vuelve a la carta (no hay forma de saber si vino de
         personalizacion o directo de la carta, asi que se
         regresa siempre al punto de partida del flujo)
         */
        ctx.setEstado(new EstadoNuevoPedido());
    }

    @Override
    public void nuevoPedido(ContextoPedido ctx) {
        ctx.setEstado(new EstadoNuevoPedido());
    }

    @Override
    public String getNombre() {
        return "PAGO";
    }
}

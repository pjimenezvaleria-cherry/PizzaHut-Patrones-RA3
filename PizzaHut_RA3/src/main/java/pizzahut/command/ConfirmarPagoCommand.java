package pizzahut.command;

import pizzahut.observer.CarritoPedido;
import pizzahut.state.ContextoPedido;

/**
  PATRON COMMAND - ConcreteCommand: Confirmar Pago
  -----------------------------------------------------------
  Encapsula la accion de finalizar el pago del pedido. Al
  ejecutarse, this comando le dice al patron State que avance
  automaticamente al estado PREPARACION (segun el flujo
  solicitado: el pedido pagado pasa solo a preparacion).

  Este comando conecta el patron Command con el patron State.
  -----------------------------------------------------------
 */
public class ConfirmarPagoCommand implements AccionPedido {

    private final ContextoPedido contexto;

    public ConfirmarPagoCommand(ContextoPedido contexto) {
        this.contexto = contexto;
    }

    @Override
    public void ejecutar() {
        // Delega en el patron State: el estado actual (Pago) decide
        // que la siguiente transicion valida es ir a Preparacion
        contexto.confirmarPago();
    }
}

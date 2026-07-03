package pizzahut.state;

/**
  PATRON STATE - Interfaz State
  -----------------------------------------------------------
  Define las transiciones posibles del flujo de un pedido:

    CARTA -> PERSONALIZACION (opcional) -> PAGO -> PREPARACION

  Cada estado concreto decide a que estado se puede avanzar
  desde ahi. La GUI nunca pregunta "en que estado estoy" con
  un if/else gigante; en su lugar, el ContextoPedido delega
  la operacion al estado actual y el estado decide que hacer.

  Rol en el patron: State
  -----------------------------------------------------------
 */
public interface EstadoPedido {

    // Avanza de la Carta/Menu hacia la pantalla de Personalizacion.
    void irAPersonalizar(ContextoPedido ctx);

    // Avanza hacia la pantalla de Pago (ya sea desde Carta o desde Personalizacion).
    void irAPagar(ContextoPedido ctx);

    // Confirma el pago y avanza automaticamente a Preparacion.
    void confirmarPago(ContextoPedido ctx);

    // Vuelve a la pantalla anterior del flujo (boton Atras).
    void volverAtras(ContextoPedido ctx);

    // Reinicia todo el flujo a un Nuevo Pedido.
    void nuevoPedido(ContextoPedido ctx);

    // Nombre del estado, usado para decidir que panel mostrar en la GUI.
    String getNombre();
}

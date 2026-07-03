package pizzahut.state;

import pizzahut.observer.CarritoPedido;

/**
  PATRON STATE - Context: ContextoPedido
  -----------------------------------------------------------
  Mantiene la referencia al estado actual del pedido y delega
  todas las operaciones de navegacion a ese estado. La GUI
  solo interactua con este objeto, y un listener registrado
  aqui permite que el panel principal cambie de pantalla
  automaticamente cada vez que el estado cambia.

  Rol en el patron: Context
  -----------------------------------------------------------
 */
public class ContextoPedido {

    // Estado actual del flujo del pedido
    private EstadoPedido estadoActual;

    // Referencia al carrito (algunos estados necesitan saber si esta vacio)
    private final CarritoPedido carrito;

    // Listener simple que la GUI registra para reaccionar a cambios de estado
    private Runnable onCambioEstado;

    public ContextoPedido(CarritoPedido carrito) {
        this.carrito = carrito;
        this.estadoActual = new EstadoNuevoPedido(); // estado inicial del flujo
    }

    // La GUI registra aqui que hacer cuando el estado cambie
    public void setOnCambioEstado(Runnable callback) {
        this.onCambioEstado = callback;
    }

    // Los ConcreteState llaman a este metodo para transicionar de estado.
    public void setEstado(EstadoPedido nuevoEstado) {
        this.estadoActual = nuevoEstado;
        if (onCambioEstado != null) {
            onCambioEstado.run(); // avisa a la GUI que debe refrescar la pantalla
        }
    }

    // ---- Operaciones delegadas al estado actual ------------------

    public void irAPersonalizar() { estadoActual.irAPersonalizar(this); }
    public void irAPagar()        { estadoActual.irAPagar(this); }
    public void confirmarPago()   { estadoActual.confirmarPago(this); }
    public void volverAtras()     { estadoActual.volverAtras(this); }
    public void nuevoPedido()     { estadoActual.nuevoPedido(this); }

    public String getNombreEstado() { return estadoActual.getNombre(); }
    public CarritoPedido getCarrito() { return carrito; }
}

package pizzahut.observer;

/**
  PATRON OBSERVER - Interfaz Observer
  -----------------------------------------------------------
  Cualquier parte de la GUI que necesite reaccionar cuando el
  carrito cambia (se agrega/quita una pizza, se actualiza el
  precio o el tiempo estimado) debe implementar esta interfaz
  y registrarse en el CarritoSujeto.

  Rol en el patron: Observer
  -----------------------------------------------------------
 */
public interface CarritoObserver {

    /**
      Se llama automaticamente cada vez que el carrito cambia.
      No recibe parametros porque el observador simplemente debe
      volver a leer el estado actual del carrito y refrescar su
      parte de la pantalla (lista de items, total, tiempo, etc).
     */
    void onCarritoActualizado();
}

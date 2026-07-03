package pizzahut.strategy;

/**
  PATRON STRATEGY - Interfaz Strategy: MetodoPago
  -----------------------------------------------------------
  Define el contrato que deben cumplir todos los metodos de
  pago disponibles (Efectivo, Tarjeta, Yape, Plin). Cada uno
  puede aplicar un descuento o recargo distinto sobre el
  subtotal, y esto se puede cambiar en tiempo de ejecucion
  sin modificar la logica de calculo del pedido.

  Rol en el patron: Strategy
  -----------------------------------------------------------
 */
public interface MetodoPago {

    /**
      Calcula el monto final a pagar aplicando el ajuste propio
      de este metodo de pago (descuento, recargo, o ninguno).
     */
    double calcularTotal(double subtotal);

    // Nombre visible del metodo de pago (ej: "Yape").
    String getNombre();

    // Texto descriptivo del beneficio o condicion (ej: "5% de descuento").
    String getDescripcionBeneficio();
}

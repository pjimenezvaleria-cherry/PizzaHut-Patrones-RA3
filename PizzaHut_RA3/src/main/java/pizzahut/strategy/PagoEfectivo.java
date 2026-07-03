package pizzahut.strategy;

/**
  PATRON STRATEGY - ConcreteStrategy: Pago en Efectivo
  -----------------------------------------------------------
  El pago en efectivo no aplica ningun descuento ni recargo;
  el cliente paga exactamente el subtotal del pedido.
  -----------------------------------------------------------
 */
public class PagoEfectivo implements MetodoPago {

    @Override
    public double calcularTotal(double subtotal) {
        return subtotal; // sin cambios
    }

    @Override
    public String getNombre() {
        return "Efectivo";
    }

    @Override
    public String getDescripcionBeneficio() {
        return "Pago al recibir el pedido";
    }
}

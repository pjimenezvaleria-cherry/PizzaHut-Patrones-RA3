package pizzahut.strategy;

/**
  PATRON STRATEGY - ConcreteStrategy: Pago con Plin
  -----------------------------------------------------------
  De forma similar a Yape, el pago con Plin ofrece un 4% de
  descuento sobre el subtotal como incentivo al pago digital.
  -----------------------------------------------------------
 */
public class PagoPlin implements MetodoPago {

    private static final double DESCUENTO = 0.04; // 4% de descuento

    @Override
    public double calcularTotal(double subtotal) {
        double descuento = subtotal * DESCUENTO;
        return redondear(subtotal - descuento);
    }

    @Override
    public String getNombre() {
        return "Plin";
    }

    @Override
    public String getDescripcionBeneficio() {
        return "4% de descuento";
    }

    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}

package pizzahut.strategy;

/**
  PATRON STRATEGY - ConcreteStrategy: Pago con Yape
  -----------------------------------------------------------
  Pizza Hut incentiva el pago por billetera digital Yape
  ofreciendo un 5% de descuento sobre el subtotal.
  -----------------------------------------------------------
 */
public class PagoYape implements MetodoPago {

    private static final double DESCUENTO = 0.05; // 5% de descuento

    @Override
    public double calcularTotal(double subtotal) {
        double descuento = subtotal * DESCUENTO;
        return redondear(subtotal - descuento);
    }

    @Override
    public String getNombre() {
        return "Yape";
    }

    @Override
    public String getDescripcionBeneficio() {
        return "5% de descuento";
    }

    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}

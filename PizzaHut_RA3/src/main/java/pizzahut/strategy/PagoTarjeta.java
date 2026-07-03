package pizzahut.strategy;

/**
  PATRON STRATEGY - ConcreteStrategy: Pago con Tarjeta
  -----------------------------------------------------------
  El pago con tarjeta (debito o credito) aplica una pequena
  comision por procesamiento bancario del 2%.
  -----------------------------------------------------------
 */
public class PagoTarjeta implements MetodoPago {

    private static final double COMISION = 0.02; // 2% de comision

    @Override
    public double calcularTotal(double subtotal) {
        double comision = subtotal * COMISION;
        return redondear(subtotal + comision);
    }

    @Override
    public String getNombre() {
        return "Tarjeta";
    }

    @Override
    public String getDescripcionBeneficio() {
        return "Comision bancaria de 2%";
    }

    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}

package pizzahut.strategy;

/**
  PATRON STRATEGY - Context: CalculadoraPago
  -----------------------------------------------------------
  Esta clase no conoce los detalles de ningun metodo de pago
  especifico; simplemente delega el calculo del total final
  al MetodoPago que el cliente haya seleccionado en la GUI.

  Rol en el patron: Context
  -----------------------------------------------------------
 */
public class CalculadoraPago {

    // Metodo de pago actualmente seleccionado
    private MetodoPago metodoActual;

    public CalculadoraPago() {
        this.metodoActual = new PagoEfectivo(); // metodo por defecto
    }

    // Cambia el metodo de pago activo (llamado desde la GUI al elegir).
    public void setMetodoPago(MetodoPago metodo) {
        this.metodoActual = metodo;
    }

    public MetodoPago getMetodoActual() {
        return metodoActual;
    }

    // Calcula el total final delegando en la estrategia seleccionada.
    public double calcularTotalFinal(double subtotal) {
        return metodoActual.calcularTotal(subtotal);
    }
}

package pizzahut.observer;

import pizzahut.modelo.Pizza;

import java.util.ArrayList;
import java.util.List;

/**
  PATRON OBSERVER - ConcreteSubject: CarritoPedido
  -----------------------------------------------------------
  Esta clase es el corazon de datos del pedido: guarda la
  lista de pizzas agregadas y calcula el subtotal y el tiempo
  estimado de entrega.

  Cada vez que el carrito cambia (agregar, quitar, modificar
  una pizza), se notifica automaticamente a todos los
  observadores registrados (carrito visual, resumen de pago,
  panel de tiempo estimado, etc), sin que esta clase necesite
  saber que partes de la GUI existen.
  -----------------------------------------------------------
 */
public class CarritoPedido {

    // Lista de pizzas actualmente en el carrito
    private final List<Pizza> pizzas = new ArrayList<>();

    // Lista de observadores suscritos a cambios del carrito
    private final List<CarritoObserver> observadores = new ArrayList<>();

    // Contador para generar ids unicos de cada pizza en el carrito
    private int contadorId = 0;

    // ---- Metodos del patron Observer (Subject) ----------------

    public void agregarObservador(CarritoObserver obs) {
        observadores.add(obs);
    }

    public void eliminarObservador(CarritoObserver obs) {
        observadores.remove(obs);
    }

    // Avisa a todos los observadores que algo cambio en el carrito.
    public void notificarObservadores() {
        for (CarritoObserver obs : observadores) {
            obs.onCarritoActualizado();
        }
    }

    // ---- Logica de negocio del carrito --------------------------

    // Genera un id unico para una nueva pizza dentro del carrito.
    public String generarNuevoId() {
        contadorId++;
        return "item-" + contadorId;
    }

    // Agrega una pizza al carrito y notifica el cambio.
    public void agregarPizza(Pizza pizza) {
        pizzas.add(pizza);
        notificarObservadores();
    }

    // Elimina una pizza del carrito (por su id) y notifica el cambio.
    public void eliminarPizza(String idCarrito) {
        pizzas.removeIf(p -> p.getIdCarrito().equals(idCarrito));
        notificarObservadores();
    }

    // Busca una pizza del carrito por su id (usado al personalizar).
    public Pizza buscarPorId(String idCarrito) {
        for (Pizza p : pizzas) {
            if (p.getIdCarrito().equals(idCarrito)) return p;
        }
        return null;
    }

    // Llamar despues de modificar una pizza (personalizacion) para refrescar la GUI.
    public void notificarCambioPersonalizacion() {
        notificarObservadores();
    }

    // Vacia completamente el carrito (al confirmar pago o cancelar).
    public void vaciarCarrito() {
        pizzas.clear();
        contadorId = 0;
        notificarObservadores();
    }

    // Calcula el subtotal sumando el precio final de cada pizza.
    public double getSubtotal() {
        double total = 0.0;
        for (Pizza p : pizzas) {
            total += p.getPrecioFinal();
        }
        return total;
    }

    /**
      Calcula el tiempo estimado de entrega segun la cantidad de
      pizzas en el carrito: base de 20 minutos + 3 minutos por
      cada pizza adicional a la primera.
     */
    public String getTiempoEstimado() {
        if (pizzas.isEmpty()) return "--";
        int base = 20;
        int extra = Math.max(0, pizzas.size() - 1) * 3;
        int minimo = base + extra;
        int maximo = minimo + 10;
        return minimo + "-" + maximo + " min";
    }

    public List<Pizza> getPizzas() { return pizzas; }
    public int getCantidadItems()  { return pizzas.size(); }
    public boolean estaVacio()     { return pizzas.isEmpty(); }
}

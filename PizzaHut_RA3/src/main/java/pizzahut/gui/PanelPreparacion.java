package pizzahut.gui;

import pizzahut.observer.CarritoObserver;
import pizzahut.observer.CarritoPedido;
import pizzahut.state.ContextoPedido;
import pizzahut.strategy.CalculadoraPago;

import javax.swing.*;
import java.awt.*;

/**
  PANEL: PanelPreparacion
  -----------------------------------------------------------
  Cuarta y ultima pantalla del flujo (estado PREPARACION).
  Se muestra automaticamente justo despues de que el cliente
  confirma el pago (sin que el cliente tenga que hacer nada
  mas). Presenta un resumen final de lo pedido, el total
  pagado y el tiempo estimado de entrega, mas un boton para
  iniciar un nuevo pedido (que reinicia todo).
  -----------------------------------------------------------
 */
public class PanelPreparacion extends JPanel implements CarritoObserver {

    private final CarritoPedido carrito;
    private final ContextoPedido contexto;
    private final CalculadoraPago calculadora;

    private JLabel lblTiempo;
    private JLabel lblTotalPagado;
    private JLabel lblMetodoUsado;

    public PanelPreparacion(CarritoPedido carrito, ContextoPedido contexto, CalculadoraPago calculadora) {
        this.carrito = carrito;
        this.contexto = contexto;
        this.calculadora = calculadora;

        setLayout(new BorderLayout());
        setBackground(EstiloApp.GRIS_CLARO);
        setBorder(BorderFactory.createEmptyBorder(0, 0, 0, EstiloApp.PADDING_SECCION));

        JPanel tarjeta = ComponentesUI.crearTarjeta();
        tarjeta.setLayout(new BorderLayout(0, 20));
        tarjeta.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        tarjeta.add(crearMensajePrincipal(), BorderLayout.NORTH);
        tarjeta.add(crearResumenFinal(), BorderLayout.CENTER);
        tarjeta.add(crearBotonNuevoPedido(), BorderLayout.SOUTH);

        add(tarjeta, BorderLayout.CENTER);

        carrito.agregarObservador(this);
        actualizarResumen();
    }

    // Mensaje principal de confirmacion, centrado y destacado.
    private JPanel crearMensajePrincipal() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JLabel titulo = new JLabel("Pedido confirmado");
        titulo.setFont(new Font(EstiloApp.FAMILIA, Font.BOLD, 26));
        titulo.setForeground(EstiloApp.VERDE_ACCION);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtexto = new JLabel("Tu pedido esta siendo preparado en cocina");
        subtexto.setFont(EstiloApp.FUENTE_TEXTO);
        subtexto.setForeground(EstiloApp.GRIS_TEXTO);
        subtexto.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(titulo);
        panel.add(Box.createVerticalStrut(8));
        panel.add(subtexto);
        panel.add(Box.createVerticalStrut(20));
        return panel;
    }

    // Tarjeta gris con el resumen de tiempo estimado, total pagado y metodo usado.
    private JPanel crearResumenFinal() {
        JPanel resumen = new JPanel();
        resumen.setLayout(new GridLayout(3, 1, 0, 14));
        resumen.setBackground(EstiloApp.GRIS_CLARO);
        resumen.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        lblTiempo = crearValorResumen(EstiloApp.NARANJA_TIEMPO);
        lblTotalPagado = crearValorResumen(EstiloApp.ROJO_PRINCIPAL);
        lblMetodoUsado = crearValorResumen(EstiloApp.AZUL_INFO);

        resumen.add(envolverFila("Tiempo estimado de entrega:", lblTiempo));
        resumen.add(envolverFila("Total pagado:", lblTotalPagado));
        resumen.add(envolverFila("Metodo de pago:", lblMetodoUsado));

        return resumen;
    }

    // Crea el JLabel de valor para una fila del resumen (se actualiza luego).
    private JLabel crearValorResumen(Color color) {
        JLabel valor = new JLabel();
        valor.setFont(EstiloApp.FUENTE_SUBTITULO);
        valor.setForeground(color);
        return valor;
    }

    // Combina la etiqueta y el valor en una fila horizontal.
    private JPanel envolverFila(String etiqueta, JLabel valor) {
        JPanel fila = new JPanel(new BorderLayout());
        fila.setOpaque(false);
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(EstiloApp.FUENTE_TEXTO);
        fila.add(lbl, BorderLayout.WEST);
        fila.add(valor, BorderLayout.EAST);
        return fila;
    }

    // Boton grande para iniciar un nuevo pedido (reinicia).
    private JButton crearBotonNuevoPedido() {
        JButton boton = ComponentesUI.crearBoton("Iniciar Nuevo Pedido", EstiloApp.ROJO_PRINCIPAL);
        boton.setPreferredSize(new Dimension(0, EstiloApp.ALTO_BOTON));
        boton.addActionListener(e -> contexto.nuevoPedido());
        return boton;
    }


    @Override
    public void onCarritoActualizado() {
        actualizarResumen();
    }

    // Refresca el tiempo estimado, total pagado y metodo de pago usado.
    private void actualizarResumen() {
        double subtotal = carrito.getSubtotal();
        double totalFinal = calculadora.calcularTotalFinal(subtotal);

        lblTiempo.setText(carrito.getTiempoEstimado());
        lblTotalPagado.setText("S/" + String.format("%.2f", totalFinal));
        lblMetodoUsado.setText(calculadora.getMetodoActual().getNombre());
    }
}

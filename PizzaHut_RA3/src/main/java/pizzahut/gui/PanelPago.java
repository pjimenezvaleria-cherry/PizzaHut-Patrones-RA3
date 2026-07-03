package pizzahut.gui;

import pizzahut.command.ConfirmarPagoCommand;
import pizzahut.observer.CarritoObserver;
import pizzahut.observer.CarritoPedido;
import pizzahut.state.ContextoPedido;
import pizzahut.strategy.*;

import javax.swing.*;
import java.awt.*;

/**
  PANEL: PanelPago
  -----------------------------------------------------------
  Tercera pantalla del flujo (estado PAGO). Muestra el
  subtotal del pedido y cuatro tarjetas seleccionables, una
  por cada metodo de pago (Efectivo, Tarjeta, Yape, Plin).

  Al elegir un metodo se activa la estrategia correspondiente
  (Patron Strategy) en la CalculadoraPago, y el total final
  se recalcula automaticamente aplicando el descuento o
  recargo propio de ese metodo. Al presionar "Confirmar Pago"
  se ejecuta un ConfirmarPagoCommand (Patron Command) que
  avanza el flujo al estado PREPARACION (Patron State).
  -----------------------------------------------------------
 */
public class PanelPago extends JPanel implements CarritoObserver {

    private final CarritoPedido carrito;
    private final ContextoPedido contexto;
    private final CalculadoraPago calculadora;

    // Tarjetas de seleccion de metodo de pago (se repintan al elegir una)
    private JPanel[] tarjetasMetodo;
    private MetodoPago[] metodosDisponibles;

    private JLabel lblSubtotal;
    private JLabel lblAjuste;
    private JLabel lblTotalFinal;
    private JButton btnConfirmar;

    public PanelPago(CarritoPedido carrito, ContextoPedido contexto, CalculadoraPago calculadora) {
        this.carrito = carrito;
        this.contexto = contexto;
        this.calculadora = calculadora;

        setLayout(new BorderLayout());
        setBackground(EstiloApp.GRIS_CLARO);
        setBorder(BorderFactory.createEmptyBorder(0, 0, 0, EstiloApp.PADDING_SECCION));

        JPanel tarjeta = ComponentesUI.crearTarjeta();
        tarjeta.setLayout(new BorderLayout(0, 20));

        JLabel titulo = new JLabel("METODO DE PAGO");
        titulo.setFont(EstiloApp.FUENTE_TITULO);
        tarjeta.add(titulo, BorderLayout.NORTH);

        tarjeta.add(crearGridMetodos(), BorderLayout.CENTER);
        tarjeta.add(crearResumenPago(), BorderLayout.SOUTH);

        add(tarjeta, BorderLayout.CENTER);

        carrito.agregarObservador(this);
        actualizarMontos();
    }

    // Crea la cuadricula de 4 tarjetas seleccionables, una por metodo de pago.
    private JPanel crearGridMetodos() {
        metodosDisponibles = new MetodoPago[] {
            new PagoEfectivo(), new PagoTarjeta(), new PagoYape(), new PagoPlin()
        };
        tarjetasMetodo = new JPanel[4];

        JPanel grid = new JPanel(new GridLayout(2, 2, 18, 18));
        grid.setOpaque(false);

        for (int i = 0; i < metodosDisponibles.length; i++) {
            final int indice = i;
            MetodoPago metodo = metodosDisponibles[i];

            JPanel tarjetaMetodo = new JPanel(new BorderLayout(0, 6));
            tarjetaMetodo.setBackground(EstiloApp.GRIS_CLARO);
            tarjetaMetodo.setCursor(new Cursor(Cursor.HAND_CURSOR));
            tarjetaMetodo.setPreferredSize(new Dimension(0, 90));

            JLabel nombre = new JLabel(metodo.getNombre(), SwingConstants.CENTER);
            nombre.setFont(EstiloApp.FUENTE_SUBTITULO);

            JLabel beneficio = new JLabel(metodo.getDescripcionBeneficio(), SwingConstants.CENTER);
            beneficio.setFont(EstiloApp.FUENTE_PEQUENA);
            beneficio.setForeground(EstiloApp.GRIS_TEXTO);

            JPanel textos = new JPanel(new GridLayout(2, 1));
            textos.setOpaque(false);
            textos.add(nombre);
            textos.add(beneficio);

            tarjetaMetodo.add(textos, BorderLayout.CENTER);
            tarjetaMetodo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(EstiloApp.GRIS_BORDE, 2, true),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
            ));

            // Al hacer clic en la tarjeta, se cambia la estrategia activa de pago
            tarjetaMetodo.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    calculadora.setMetodoPago(metodosDisponibles[indice]);
                    seleccionarTarjeta(indice);
                    actualizarMontos();
                }
            });

            tarjetasMetodo[i] = tarjetaMetodo;
            grid.add(tarjetaMetodo);
        }

        // Por defecto, el primer metodo (Efectivo) queda seleccionado visualmente
        seleccionarTarjeta(0);
        return grid;
    }

    // Resalta visualmente la tarjeta de metodo de pago elegida y des-resalta las demas.
    private void seleccionarTarjeta(int indiceSeleccionado) {
        for (int i = 0; i < tarjetasMetodo.length; i++) {
            boolean activo = (i == indiceSeleccionado);
            Color colorBorde = activo ? EstiloApp.ROJO_PRINCIPAL : EstiloApp.GRIS_BORDE;
            Color colorFondo = activo ? new Color(0xFD, 0xEC, 0xEE) : EstiloApp.GRIS_CLARO;

            tarjetasMetodo[i].setBackground(colorFondo);
            tarjetasMetodo[i].setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(colorBorde, activo ? 3 : 2, true),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
            ));
        }
    }

    // Construye la seccion inferior: subtotal, ajuste por metodo de pago, total y boton confirmar.
    private JPanel crearResumenPago() {
        JPanel resumen = new JPanel(new BorderLayout(0, 12));
        resumen.setOpaque(false);
        resumen.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        JPanel montos = new JPanel(new GridLayout(3, 2, 10, 6));
        montos.setOpaque(false);

        JLabel etiqSubtotal = new JLabel("Subtotal:");
        etiqSubtotal.setFont(EstiloApp.FUENTE_TEXTO);
        lblSubtotal = new JLabel("S/0.00");
        lblSubtotal.setFont(EstiloApp.FUENTE_TEXTO_BOLD);
        lblSubtotal.setHorizontalAlignment(SwingConstants.RIGHT);

        JLabel etiqAjuste = new JLabel("Ajuste por metodo de pago:");
        etiqAjuste.setFont(EstiloApp.FUENTE_TEXTO);
        lblAjuste = new JLabel("S/0.00");
        lblAjuste.setFont(EstiloApp.FUENTE_TEXTO_BOLD);
        lblAjuste.setHorizontalAlignment(SwingConstants.RIGHT);
        lblAjuste.setForeground(EstiloApp.VERDE_ACCION);

        JLabel etiqTotal = new JLabel("TOTAL A PAGAR:");
        etiqTotal.setFont(EstiloApp.FUENTE_SUBTITULO);
        lblTotalFinal = new JLabel("S/0.00");
        lblTotalFinal.setFont(new Font(EstiloApp.FAMILIA, Font.BOLD, 22));
        lblTotalFinal.setForeground(EstiloApp.ROJO_PRINCIPAL);
        lblTotalFinal.setHorizontalAlignment(SwingConstants.RIGHT);

        montos.add(etiqSubtotal); montos.add(lblSubtotal);
        montos.add(etiqAjuste);   montos.add(lblAjuste);
        montos.add(etiqTotal);    montos.add(lblTotalFinal);

        btnConfirmar = ComponentesUI.crearBoton("Confirmar Pago", EstiloApp.VERDE_ACCION);
        btnConfirmar.setPreferredSize(new Dimension(0, EstiloApp.ALTO_BOTON));

        // Al confirmar, se ejecuta el comando que avanza automaticamente a Preparacion
        btnConfirmar.addActionListener(e -> {
            new ConfirmarPagoCommand(contexto).ejecutar();
        });

        resumen.add(montos, BorderLayout.CENTER);
        resumen.add(btnConfirmar, BorderLayout.SOUTH);
        return resumen;
    }

    /**
      Metodo del Patron Observer: se llama cuando el carrito
      cambia (por ejemplo, si el cliente vuelve a personalizar
      y regresa a pago). Vuelve a calcular los montos mostrados.
     */
    @Override
    public void onCarritoActualizado() {
        actualizarMontos();
    }

    // Recalcula y refresca subtotal, ajuste y total final en pantalla.
    private void actualizarMontos() {
        double subtotal = carrito.getSubtotal();
        double totalFinal = calculadora.calcularTotalFinal(subtotal);
        double ajuste = totalFinal - subtotal;

        lblSubtotal.setText("S/" + String.format("%.2f", subtotal));
        lblTotalFinal.setText("S/" + String.format("%.2f", totalFinal));

        if (ajuste < 0) {
            lblAjuste.setText("-S/" + String.format("%.2f", Math.abs(ajuste)) + " (descuento)");
            lblAjuste.setForeground(EstiloApp.VERDE_ACCION);
        } else if (ajuste > 0) {
            lblAjuste.setText("+S/" + String.format("%.2f", ajuste) + " (comision)");
            lblAjuste.setForeground(EstiloApp.ROJO_PRINCIPAL);
        } else {
            lblAjuste.setText("S/0.00");
            lblAjuste.setForeground(EstiloApp.GRIS_TEXTO);
        }
    }
}

package pizzahut.gui;

import pizzahut.state.ContextoPedido;

import javax.swing.*;
import java.awt.*;

/**
  PANEL: PanelNavegacion
  -----------------------------------------------------------
  Barra inferior fija con el boton "Atras" para retroceder en
  el flujo. El boton ejecuta directamente una operacion del
  ContextoPedido (Patron State), que internamente decide a
  que pantalla corresponde volver segun el estado actual.
  -----------------------------------------------------------
 */
public class PanelNavegacion extends JPanel {

    private final ContextoPedido contexto;
    private final JButton btnAtras;

    public PanelNavegacion(ContextoPedido contexto) {
        this.contexto = contexto;

        setLayout(new BorderLayout());
        setBackground(EstiloApp.BLANCO);
        setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        btnAtras = ComponentesUI.crearBotonOutline("Atras", EstiloApp.GRIS_TEXTO);
        btnAtras.setPreferredSize(new Dimension(140, EstiloApp.ALTO_BOTON));
        btnAtras.addActionListener(e -> contexto.volverAtras());

        add(btnAtras, BorderLayout.WEST);
    }

    /**
      Habilita o deshabilita el boton Atras segun el estado
      actual, en NUEVO_PEDIDO y PREPARACION no hay a donde
      retroceder, asi que se oculta.
     */
    public void actualizar() {
        String estado = contexto.getNombreEstado();
        boolean mostrarAtras = estado.equals("PERSONALIZACION") || estado.equals("PAGO");
        btnAtras.setVisible(mostrarAtras);
    }
}

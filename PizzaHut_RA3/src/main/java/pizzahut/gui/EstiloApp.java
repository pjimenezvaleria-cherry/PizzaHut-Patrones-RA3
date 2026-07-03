package pizzahut.gui;

import java.awt.Color;
import java.awt.Font;

/**
  CLASE DE UTILIDAD: EstiloApp
 */
public class EstiloApp {

    // ---- Paleta de colores principal ----------------------
    public static final Color ROJO_PRINCIPAL   = new Color(0xE3, 0x18, 0x37); // #E31837
    public static final Color ROJO_OSCURO       = new Color(0xB8, 0x12, 0x2C);
    public static final Color BLANCO            = Color.WHITE;
    public static final Color GRIS_CLARO        = new Color(0xF5, 0xF5, 0xF5); // #F5F5F5
    public static final Color GRIS_BORDE        = new Color(0xE0, 0xE0, 0xE0);
    public static final Color GRIS_TEXTO        = new Color(0x6B, 0x6B, 0x6B);
    public static final Color NEGRO_TEXTO       = new Color(0x1A, 0x1A, 0x1A);

    // Colores de acento para acciones y estados
    public static final Color VERDE_ACCION      = new Color(0x21, 0xA8, 0x4A); // botones principales
    public static final Color VERDE_OSCURO      = new Color(0x18, 0x86, 0x3A);
    public static final Color NARANJA_TIEMPO    = new Color(0xF5, 0x9E, 0x0B);
    public static final Color AZUL_INFO         = new Color(0x2E, 0x75, 0xB6);

    // ---- Tipografia ------------
    public static final String FAMILIA = "Segoe UI";

    public static final Font FUENTE_TITULO     = new Font(FAMILIA, Font.BOLD, 24);
    public static final Font FUENTE_SUBTITULO  = new Font(FAMILIA, Font.BOLD, 18);
    public static final Font FUENTE_TEXTO      = new Font(FAMILIA, Font.PLAIN, 14);
    public static final Font FUENTE_TEXTO_BOLD = new Font(FAMILIA, Font.BOLD, 14);
    public static final Font FUENTE_PRECIO     = new Font(FAMILIA, Font.BOLD, 16);
    public static final Font FUENTE_BOTON      = new Font(FAMILIA, Font.BOLD, 14);
    public static final Font FUENTE_PEQUENA    = new Font(FAMILIA, Font.PLAIN, 12);

    // ---- Medidas estandar -----------------------------------
    public static final int PADDING_SECCION = 24;  // 20-30px entre secciones
    public static final int PADDING_TARJETA = 15;  // margen interno en tarjetas
    public static final int ALTO_BOTON      = 50;  // botones grandes
    public static final int RADIO_BORDE     = 10;  // esquinas redondeadas

    private EstiloApp() {
        // Clase de utilidad: no se instancia
    }
}

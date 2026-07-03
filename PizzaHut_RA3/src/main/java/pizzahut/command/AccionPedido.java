package pizzahut.command;

/*
 * PATRON COMMAND - Interfaz Command
 * -----------------------------------------------------------
 * Define el contrato que deben cumplir todas las acciones que
 * el usuario dispara desde un boton de la interfaz: Agregar
 * pizza, Personalizar, Guardar personalizacion, Pagar,
 * Confirmar pago, etc. Encapsular cada accion como un objeto
 * permite desacoplar el boton de la logica que ejecuta, y
 * deja abierta la puerta a un historial de acciones si se
 * necesitara en el futuro.
 *
 * Rol en el patron: Command
 * -----------------------------------------------------------
 */
public interface AccionPedido {

    /* Ejecuta la accion encapsulada por este comando. */
    void ejecutar();
}

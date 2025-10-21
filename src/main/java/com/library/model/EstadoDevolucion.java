package com.library.model;

/**
 * Enumeración que representa el estado del libro al momento de la devolución.
 */
public enum EstadoDevolucion {
    /**
     * El libro fue devuelto en buenas condiciones.
     */
    BUENAS_CONDICIONES,

    /**
     * El libro fue devuelto con imperfecciones (requiere multa).
     */
    CON_IMPERFECCIONES
}

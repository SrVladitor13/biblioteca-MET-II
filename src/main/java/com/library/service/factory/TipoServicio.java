package com.library.service.factory;

/**
 * Enumeración de tipos de servicios disponibles en el sistema.
 * Utilizado por ServiceFactory para crear servicios.
 */
public enum TipoServicio {
    /**
     * Servicio de gestión de libros.
     */
    LIBRO,

    /**
     * Servicio de gestión de socios.
     */
    SOCIO,

    /**
     * Servicio de gestión de préstamos.
     */
    PRESTAMO
}

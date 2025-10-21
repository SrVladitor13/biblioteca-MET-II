package com.library.service.factory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.library.service.LibroService;
import com.library.service.PrestamoService;
import com.library.service.SocioService;

/**
 * Factory para crear instancias de servicios.
 * Implementa el patrón Factory Method para la creación de servicios.
 * Centraliza la creación de objetos de servicio.
 */
@Component
public class ServiceFactory {

    @Autowired
    private LibroService libroService;

    @Autowired
    private SocioService socioService;

    @Autowired
    private PrestamoService prestamoService;

    /**
     * Crea y retorna una instancia del servicio solicitado.
     *
     * @param tipoServicio Tipo de servicio a crear
     * @return Instancia del servicio solicitado
     * @throws IllegalArgumentException Si el tipo de servicio no es válido
     */
    public Object crearServicio(TipoServicio tipoServicio) {
        switch (tipoServicio) {
            case LIBRO:
                return libroService;
            case SOCIO:
                return socioService;
            case PRESTAMO:
                return prestamoService;
            default:
                throw new IllegalArgumentException("Tipo de servicio no válido: " + tipoServicio);
        }
    }

    /**
     * Obtiene el servicio de libros.
     *
     * @return LibroService
     */
    public LibroService getLibroService() {
        return libroService;
    }

    /**
     * Obtiene el servicio de socios.
     *
     * @return SocioService
     */
    public SocioService getSocioService() {
        return socioService;
    }

    /**
     * Obtiene el servicio de préstamos.
     *
     * @return PrestamoService
     */
    public PrestamoService getPrestamoService() {
        return prestamoService;
    }
}

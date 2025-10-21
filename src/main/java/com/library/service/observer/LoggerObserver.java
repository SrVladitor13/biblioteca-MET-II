package com.library.service.observer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.library.model.Prestamo;
import com.library.model.Socio;

/**
 * Implementación concreta de BibliotecaObserver que registra eventos en logs.
 * Implementa el patrón Observer para logging de eventos.
 */
@Component
public class LoggerObserver implements BibliotecaObserver {

    private static final Logger logger = LoggerFactory.getLogger(LoggerObserver.class);

    @Override
    public void onPrestamoRealizado(Prestamo prestamo) {
        logger.info("PRÉSTAMO REALIZADO - Libro: {} | Socio: {} | Fecha: {}",
            prestamo.getLibro().getTitulo(),
            prestamo.getSocio().getNombre(),
            prestamo.getFechaInicio());
    }

    @Override
    public void onDevolucionRealizada(Prestamo prestamo) {
        logger.info("DEVOLUCIÓN REALIZADA - Libro: {} | Socio: {} | Estado: {} | Multa: ${}",
            prestamo.getLibro().getTitulo(),
            prestamo.getSocio().getNombre(),
            prestamo.getEstadoDevolucion(),
            prestamo.getMulta());
    }

    @Override
    public void onSocioRegistrado(Socio socio) {
        logger.info("SOCIO REGISTRADO - Nombre: {} | DNI: {} | Nro Socio: {}",
            socio.getNombre(),
            socio.getDni(),
            socio.getNroSocio());
    }

    @Override
    public void onMultaAplicada(Prestamo prestamo, Double monto) {
        logger.warn("MULTA APLICADA - Socio: {} | Libro: {} | Monto: ${}",
            prestamo.getSocio().getNombre(),
            prestamo.getLibro().getTitulo(),
            monto);
    }
}

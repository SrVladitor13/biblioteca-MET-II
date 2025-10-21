package com.library.service.observer;

import com.library.model.Prestamo;
import com.library.model.Socio;

/**
 * Interfaz Observer para el patrón Observer.
 * Define los métodos que deben implementar los observadores de eventos de la biblioteca.
 */
public interface BibliotecaObserver {

    /**
     * Notifica cuando se realiza un nuevo préstamo.
     *
     * @param prestamo Préstamo realizado
     */
    void onPrestamoRealizado(Prestamo prestamo);

    /**
     * Notifica cuando se realiza una devolución.
     *
     * @param prestamo Préstamo devuelto
     */
    void onDevolucionRealizada(Prestamo prestamo);

    /**
     * Notifica cuando se registra un nuevo socio.
     *
     * @param socio Socio registrado
     */
    void onSocioRegistrado(Socio socio);

    /**
     * Notifica cuando se aplica una multa.
     *
     * @param prestamo Préstamo con multa
     * @param monto Monto de la multa
     */
    void onMultaAplicada(Prestamo prestamo, Double monto);
}

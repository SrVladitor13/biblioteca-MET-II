package com.library.service.observer;

import java.util.ArrayList;
import java.util.List;

import com.library.model.Prestamo;
import com.library.model.Socio;

/**
 * Clase Subject para el patrón Observer.
 * Mantiene una lista de observadores y notifica eventos de la biblioteca.
 */
public class BibliotecaSubject {

    private final List<BibliotecaObserver> observers = new ArrayList<>();

    /**
     * Agrega un observador a la lista.
     *
     * @param observer Observador a agregar
     */
    public void agregarObservador(BibliotecaObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    /**
     * Remueve un observador de la lista.
     *
     * @param observer Observador a remover
     */
    public void removerObservador(BibliotecaObserver observer) {
        observers.remove(observer);
    }

    /**
     * Notifica a todos los observadores sobre un nuevo préstamo.
     *
     * @param prestamo Préstamo realizado
     */
    public void notificarPrestamoRealizado(Prestamo prestamo) {
        for (BibliotecaObserver observer : observers) {
            observer.onPrestamoRealizado(prestamo);
        }
    }

    /**
     * Notifica a todos los observadores sobre una devolución.
     *
     * @param prestamo Préstamo devuelto
     */
    public void notificarDevolucionRealizada(Prestamo prestamo) {
        for (BibliotecaObserver observer : observers) {
            observer.onDevolucionRealizada(prestamo);
        }
    }

    /**
     * Notifica a todos los observadores sobre un nuevo socio.
     *
     * @param socio Socio registrado
     */
    public void notificarSocioRegistrado(Socio socio) {
        for (BibliotecaObserver observer : observers) {
            observer.onSocioRegistrado(socio);
        }
    }

    /**
     * Notifica a todos los observadores sobre una multa aplicada.
     *
     * @param prestamo Préstamo con multa
     * @param monto Monto de la multa
     */
    public void notificarMultaAplicada(Prestamo prestamo, Double monto) {
        for (BibliotecaObserver observer : observers) {
            observer.onMultaAplicada(prestamo, monto);
        }
    }
}

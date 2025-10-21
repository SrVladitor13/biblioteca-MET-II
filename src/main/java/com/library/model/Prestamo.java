package com.library.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

/**
 * Entidad que representa un préstamo de libro a un socio.
 * Representa la relación entre Libro y Socio.
 */
@Entity
@Table(name = "prestamo")
public class Prestamo {

    /**
     * ID del préstamo (clave primaria, generada automáticamente).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prestamo")
    private Long idPrestamo;

    /**
     * Libro prestado.
     * Relación muchos a uno con Libro.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "isbn_libro", nullable = false)
    @NotNull(message = "El libro no puede ser nulo")
    private Libro libro;

    /**
     * Socio que recibe el préstamo.
     * Relación muchos a uno con Socio.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nro_socio", nullable = false)
    @NotNull(message = "El socio no puede ser nulo")
    private Socio socio;

    /**
     * Fecha de inicio del préstamo.
     */
    @NotNull(message = "La fecha de inicio no puede ser nula")
    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    /**
     * Fecha de devolución del préstamo.
     * Puede ser null si el libro aún no ha sido devuelto.
     */
    @Column(name = "fecha_devolucion")
    private LocalDate fechaDevolucion;

    /**
     * Estado del libro al momento de la devolución.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_devolucion", length = 20)
    private EstadoDevolucion estadoDevolucion;

    /**
     * Monto de multa aplicada (si corresponde).
     */
    @Column(name = "multa")
    private Double multa = 0.0;

    /**
     * Constructor sin parámetros.
     */
    public Prestamo() {
    }

    /**
     * Constructor con todos los parámetros.
     *
     * @param idPrestamo ID del préstamo
     * @param libro Libro prestado
     * @param socio Socio que recibe el préstamo
     * @param fechaInicio Fecha de inicio
     * @param fechaDevolucion Fecha de devolución
     * @param estadoDevolucion Estado de devolución
     * @param multa Monto de multa
     */
    public Prestamo(Long idPrestamo, Libro libro, Socio socio, LocalDate fechaInicio,
                    LocalDate fechaDevolucion, EstadoDevolucion estadoDevolucion, Double multa) {
        this.idPrestamo = idPrestamo;
        this.libro = libro;
        this.socio = socio;
        this.fechaInicio = fechaInicio;
        this.fechaDevolucion = fechaDevolucion;
        this.estadoDevolucion = estadoDevolucion;
        this.multa = multa;
    }

    /**
     * Constructor para crear un nuevo préstamo.
     *
     * @param libro Libro a prestar
     * @param socio Socio que recibe el préstamo
     * @param fechaInicio Fecha de inicio del préstamo
     */
    public Prestamo(Libro libro, Socio socio, LocalDate fechaInicio) {
        this.libro = libro;
        this.socio = socio;
        this.fechaInicio = fechaInicio;
        this.multa = 0.0;
    }

    // Getters and Setters
    public Long getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(Long idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Socio getSocio() {
        return socio;
    }

    public void setSocio(Socio socio) {
        this.socio = socio;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public EstadoDevolucion getEstadoDevolucion() {
        return estadoDevolucion;
    }

    public void setEstadoDevolucion(EstadoDevolucion estadoDevolucion) {
        this.estadoDevolucion = estadoDevolucion;
    }

    public Double getMulta() {
        return multa;
    }

    public void setMulta(Double multa) {
        this.multa = multa;
    }

    /**
     * Verifica si el préstamo está activo (no devuelto).
     *
     * @return true si el préstamo está activo, false en caso contrario
     */
    public boolean estaActivo() {
        return this.fechaDevolucion == null;
    }

    /**
     * Registra la devolución del libro.
     *
     * @param fechaDevolucion Fecha de devolución
     * @param estadoDevolucion Estado del libro devuelto
     * @param multa Monto de multa (si corresponde)
     */
    public void registrarDevolucion(LocalDate fechaDevolucion, EstadoDevolucion estadoDevolucion, Double multa) {
        this.fechaDevolucion = fechaDevolucion;
        this.estadoDevolucion = estadoDevolucion;
        this.multa = multa;
    }
}

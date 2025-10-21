package com.library.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Entidad que representa un libro en la biblioteca.
 * Implementa el patrón de diseño Entity del patrón MVC.
 */
@Entity
@Table(name = "libro")
public class Libro {

    /**
     * ISBN del libro
     */
    @Id
    @NotBlank(message = "El ISBN no puede estar vacío")
    @Size(min = 10, max = 13, message = "El ISBN debe tener entre 10 y 13 caracteres")
    @Column(name = "isbn", nullable = false, unique = true, length = 13)
    private String isbn;

    /**
     * Autor del libro.
     */
    @NotBlank(message = "El autor no puede estar vacío")
    @Size(max = 200, message = "El autor no puede exceder 200 caracteres")
    @Column(name = "autor", nullable = false, length = 200)
    private String autor;

    /**
     * Título del libro.
     */
    @NotBlank(message = "El título no puede estar vacío")
    @Size(max = 300, message = "El título no puede exceder 300 caracteres")
    @Column(name = "titulo", nullable = false, length = 300)
    private String titulo;

    /**
     * Estado del libro (DISPONIBLE, PRESTADO).
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 20)
    private EstadoLibro estado = EstadoLibro.DISPONIBLE;

    /**
     * Lista de préstamos asociados a este libro.
     * Relación uno a muchos con Prestamo.
     */
    @OneToMany(mappedBy = "libro", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Prestamo> prestamos = new ArrayList<>();

    /**
     * Constructor sin parámetros.
     */
    public Libro() {
    }

    /**
     * Constructor con todos los parámetros.
     *
     * @param isbn ISBN del libro
     * @param autor Autor del libro
     * @param titulo Título del libro
     * @param estado Estado del libro
     * @param prestamos Lista de préstamos
     */
    public Libro(String isbn, String autor, String titulo, EstadoLibro estado, List<Prestamo> prestamos) {
        this.isbn = isbn;
        this.autor = autor;
        this.titulo = titulo;
        this.estado = estado;
        this.prestamos = prestamos;
    }

    /**
     * Constructor con parámetros principales.
     *
     * @param isbn ISBN del libro
     * @param autor Autor del libro
     * @param titulo Título del libro
     */
    public Libro(String isbn, String autor, String titulo) {
        this.isbn = isbn;
        this.autor = autor;
        this.titulo = titulo;
        this.estado = EstadoLibro.DISPONIBLE;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public EstadoLibro getEstado() {
        return estado;
    }

    public void setEstado(EstadoLibro estado) {
        this.estado = estado;
    }

    public List<Prestamo> getPrestamos() {
        return prestamos;
    }

    public void setPrestamos(List<Prestamo> prestamos) {
        this.prestamos = prestamos;
    }

    /**
     * Verifica si el libro está disponible para préstamo.
     *
     * @return true si el libro está disponible, false en caso contrario
     */
    public boolean estaDisponible() {
        return this.estado == EstadoLibro.DISPONIBLE;
    }

    /**
     * Marca el libro como prestado.
     */
    public void marcarComoPrestado() {
        this.estado = EstadoLibro.PRESTADO;
    }

    /**
     * Marca el libro como disponible.
     */
    public void marcarComoDisponible() {
        this.estado = EstadoLibro.DISPONIBLE;
    }
}

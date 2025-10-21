package com.library.controller.dto;

import com.library.model.EstadoLibro;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO (Data Transfer Object) para transferir datos de Libro.
 * Utilizado en las peticiones y respuestas de la API REST.
 * 
 * @author Sistema de Biblioteca
 * @version 1.0
 */
public class LibroDTO {

    @NotBlank(message = "El ISBN no puede estar vacío")
    @Size(min = 10, max = 13, message = "El ISBN debe tener entre 10 y 13 caracteres")
    private String isbn;

    @NotBlank(message = "El autor no puede estar vacío")
    @Size(max = 200, message = "El autor no puede exceder 200 caracteres")
    private String autor;

    @NotBlank(message = "El título no puede estar vacío")
    @Size(max = 300, message = "El título no puede exceder 300 caracteres")
    private String titulo;

    private EstadoLibro estado;

    public LibroDTO() {
    }

    public LibroDTO(String isbn, String autor, String titulo, EstadoLibro estado) {
        this.isbn = isbn;
        this.autor = autor;
        this.titulo = titulo;
        this.estado = estado;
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
}

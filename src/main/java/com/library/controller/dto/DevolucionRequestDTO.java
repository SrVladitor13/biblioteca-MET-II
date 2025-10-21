package com.library.controller.dto;

import com.library.model.EstadoDevolucion;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO para solicitudes de devolución.
 * 
 * @author Sistema de Biblioteca
 * @version 1.0
 */
public class DevolucionRequestDTO {

    @NotBlank(message = "El ISBN del libro no puede estar vacío")
    private String isbnLibro;

    @NotNull(message = "El estado de devolución no puede ser nulo")
    private EstadoDevolucion estadoDevolucion;

    public DevolucionRequestDTO() {
    }

    public DevolucionRequestDTO(String isbnLibro, EstadoDevolucion estadoDevolucion) {
        this.isbnLibro = isbnLibro;
        this.estadoDevolucion = estadoDevolucion;
    }

    public String getIsbnLibro() {
        return isbnLibro;
    }

    public void setIsbnLibro(String isbnLibro) {
        this.isbnLibro = isbnLibro;
    }

    public EstadoDevolucion getEstadoDevolucion() {
        return estadoDevolucion;
    }

    public void setEstadoDevolucion(EstadoDevolucion estadoDevolucion) {
        this.estadoDevolucion = estadoDevolucion;
    }
}

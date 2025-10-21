package com.library.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO para solicitudes de préstamo.
 * 
 * @author Sistema de Biblioteca
 * @version 1.0
 */
public class PrestamoRequestDTO {

    @NotBlank(message = "El ISBN del libro no puede estar vacío")
    private String isbnLibro;

    @NotNull(message = "El número de socio no puede ser nulo")
    private Long nroSocio;

    public PrestamoRequestDTO() {
    }

    public PrestamoRequestDTO(String isbnLibro, Long nroSocio) {
        this.isbnLibro = isbnLibro;
        this.nroSocio = nroSocio;
    }

    public String getIsbnLibro() {
        return isbnLibro;
    }

    public void setIsbnLibro(String isbnLibro) {
        this.isbnLibro = isbnLibro;
    }

    public Long getNroSocio() {
        return nroSocio;
    }

    public void setNroSocio(Long nroSocio) {
        this.nroSocio = nroSocio;
    }
}

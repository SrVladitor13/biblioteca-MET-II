package com.library.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Entidad que representa un socio de la biblioteca.
 * Implementa el patrón de diseño Entity del patrón MVC.
 */
@Entity
@Table(name = "socio")
public class Socio {

    /**
     * Número de socio (clave primaria, generada automáticamente).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nro_socio")
    private Long nroSocio;

    /**
     * Nombre completo del socio.
     */
    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 3, max = 200, message = "El nombre debe tener entre 3 y 200 caracteres")
    @Column(name = "nombre", nullable = false, length = 200)
    private String nombre;

    /**
     * DNI del socio (único).
     */
    @NotBlank(message = "El DNI no puede estar vacío")
    @Pattern(regexp = "\\d{7,8}", message = "El DNI debe tener 7 u 8 dígitos")
    @Column(name = "dni", nullable = false, unique = true, length = 8)
    private String dni;

    /**
     * Email del socio.
     */
    @Size(max = 100, message = "El email no puede exceder 100 caracteres")
    @Column(name = "email", length = 100)
    private String email;

    /**
     * Teléfono del socio.
     */
    @Size(max = 20, message = "El teléfono no puede exceder 20 caracteres")
    @Column(name = "telefono", length = 20)
    private String telefono;

    /**
     * Lista de préstamos asociados a este socio.
     * Relación uno a muchos con Prestamo.
     */
    @OneToMany(mappedBy = "socio", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Prestamo> prestamos = new ArrayList<>();

    /**
     * Constructor sin parámetros.
     */
    public Socio() {
    }

    /**
     * Constructor con todos los parámetros.
     *
     * @param nroSocio Número de socio
     * @param nombre Nombre del socio
     * @param dni DNI del socio
     * @param email Email del socio
     * @param telefono Teléfono del socio
     * @param prestamos Lista de préstamos
     */
    public Socio(Long nroSocio, String nombre, String dni, String email, String telefono, List<Prestamo> prestamos) {
        this.nroSocio = nroSocio;
        this.nombre = nombre;
        this.dni = dni;
        this.email = email;
        this.telefono = telefono;
        this.prestamos = prestamos;
    }

    /**
     * Constructor con parámetros principales.
     *
     * @param nombre Nombre del socio
     * @param dni DNI del socio
     */
    public Socio(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    /**
     * Constructor con todos los datos del socio.
     *
     * @param nombre Nombre del socio
     * @param dni DNI del socio
     * @param email Email del socio
     * @param telefono Teléfono del socio
     */
    public Socio(String nombre, String dni, String email, String telefono) {
        this.nombre = nombre;
        this.dni = dni;
        this.email = email;
        this.telefono = telefono;
    }

    public Long getNroSocio() {
        return nroSocio;
    }

    public void setNroSocio(Long nroSocio) {
        this.nroSocio = nroSocio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<Prestamo> getPrestamos() {
        return prestamos;
    }

    public void setPrestamos(List<Prestamo> prestamos) {
        this.prestamos = prestamos;
    }
}

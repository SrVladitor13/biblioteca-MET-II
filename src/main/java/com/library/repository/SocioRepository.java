package com.library.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.library.model.Socio;

/**
 * Repositorio para la entidad Socio.
 * Proporciona métodos de acceso a datos para socios.
 * Implementa el patrón Repository de la arquitectura en capas.
 */
@Repository
public interface SocioRepository extends JpaRepository<Socio, Long> {

    /**
     * Busca un socio por DNI.
     *
     * @param dni DNI del socio
     * @return Optional con el socio si existe
     */
    Optional<Socio> findByDni(String dni);

    /**
     * Verifica si existe un socio con el DNI especificado.
     *
     * @param dni DNI a verificar
     * @return true si existe un socio con ese DNI, false en caso contrario
     */
    boolean existsByDni(String dni);

    /**
     * Busca socios por nombre (búsqueda parcial, case-insensitive).
     *
     * @param nombre Nombre o parte del nombre a buscar
     * @return Lista de socios que coinciden con el nombre
     */
    List<Socio> findByNombreContainingIgnoreCase(String nombre);

    /**
     * Busca un socio por número de socio.
     *
     * @param nroSocio Número de socio
     * @return Optional con el socio si existe
     */
    Optional<Socio> findByNroSocio(Long nroSocio);
}

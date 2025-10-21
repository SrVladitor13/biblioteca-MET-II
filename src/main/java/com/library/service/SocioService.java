package com.library.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.library.model.Socio;
import com.library.repository.SocioRepository;
import com.library.service.observer.BibliotecaSubject;

import jakarta.validation.Valid;

/**
 * Servicio para la gestión de socios.
 * Implementa la lógica de negocio relacionada con socios.
 * Sigue el principio SRP (Single Responsibility Principle).
 */
@Service
@Validated
@Transactional
public class SocioService {

    @Autowired
    private SocioRepository socioRepository;

    @Autowired
    private BibliotecaSubject bibliotecaSubject;

    /**
     * Registra un nuevo socio en la biblioteca.
     * Valida que no exista un socio con el mismo DNI.
     *
     * @param socio Socio a registrar
     * @return Socio registrado
     * @throws IllegalArgumentException Si ya existe un socio con el mismo DNI
     */
    public Socio registrarSocio(@Valid Socio socio) {
        // Validar que no exista un socio con el mismo DNI
        if (socioRepository.existsByDni(socio.getDni())) {
            throw new IllegalArgumentException("Ya existe un socio registrado con el DNI: " + socio.getDni());
        }

        Socio socioGuardado = socioRepository.save(socio);

        // Notificar a los observadores
        bibliotecaSubject.notificarSocioRegistrado(socioGuardado);

        return socioGuardado;
    }

    /**
     * Busca un socio por DNI.
     *
     * @param dni DNI del socio
     * @return Optional con el socio si existe
     */
    public Optional<Socio> buscarPorDni(String dni) {
        return socioRepository.findByDni(dni);
    }

    /**
     * Busca un socio por número de socio.
     *
     * @param nroSocio Número de socio
     * @return Optional con el socio si existe
     */
    public Optional<Socio> buscarPorNroSocio(Long nroSocio) {
        return socioRepository.findByNroSocio(nroSocio);
    }

    /**
     * Busca socios por nombre.
     *
     * @param nombre Nombre o parte del nombre
     * @return Lista de socios que coinciden con el nombre
     */
    public List<Socio> buscarPorNombre(String nombre) {
        return socioRepository.findByNombreContainingIgnoreCase(nombre);
    }

    /**
     * Obtiene todos los socios.
     *
     * @return Lista de todos los socios
     */
    public List<Socio> obtenerTodosLosSocios() {
        return socioRepository.findAll();
    }

    /**
     * Actualiza los datos de un socio.
     *
     * @param socio Socio con datos actualizados
     * @return Socio actualizado
     */
    public Socio actualizarSocio(@Valid Socio socio) {
        return socioRepository.save(socio);
    }

    /**
     * Elimina un socio de la base de datos.
     *
     * @param nroSocio Número de socio a eliminar
     */
    public void eliminarSocio(Long nroSocio) {
        socioRepository.deleteById(nroSocio);
    }

    /**
     * Verifica si existe un socio con el DNI especificado.
     *
     * @param dni DNI a verificar
     * @return true si existe, false en caso contrario
     */
    public boolean existePorDni(String dni) {
        return socioRepository.existsByDni(dni);
    }
}

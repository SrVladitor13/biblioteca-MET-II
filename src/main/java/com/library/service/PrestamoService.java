package com.library.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.library.model.EstadoDevolucion;
import com.library.model.Libro;
import com.library.model.Prestamo;
import com.library.model.Socio;
import com.library.repository.PrestamoRepository;
import com.library.service.observer.BibliotecaSubject;

import jakarta.validation.Valid;

/**
 * Servicio para la gestión de préstamos.
 * Implementa la lógica de negocio relacionada con préstamos y devoluciones.
 * Sigue el principio SRP (Single Responsibility Principle).
 */
@Service
@Validated
@Transactional
public class PrestamoService {

    @Autowired
    private PrestamoRepository prestamoRepository;

    @Autowired
    private LibroService libroService;

    @Autowired
    private BibliotecaSubject bibliotecaSubject;

    private static final double MULTA_POR_IMPERFECCION = 500.0;

    /**
     * Realiza un préstamo de libro a un socio.
     * Valida que el libro esté disponible antes de realizar el préstamo.
     *
     * @param libro Libro a prestar
     * @param socio Socio que recibe el préstamo
     * @return Préstamo creado
     * @throws IllegalStateException Si el libro no está disponible
     */
    public Prestamo realizarPrestamo(@Valid Libro libro, @Valid Socio socio) {
        // Validar que el libro esté disponible
        if (!libro.estaDisponible()) {
            throw new IllegalStateException("El libro no está disponible para préstamo");
        }

        // Crear el préstamo
        Prestamo prestamo = new Prestamo(libro, socio, LocalDate.now());
        Prestamo prestamoGuardado = prestamoRepository.save(prestamo);

        // Marcar el libro como prestado
        libroService.marcarComoPrestado(libro.getIsbn());

        // Notificar a los observadores
        bibliotecaSubject.notificarPrestamoRealizado(prestamoGuardado);

        return prestamoGuardado;
    }

    /**
     * Realiza la devolución de un libro.
     * Aplica multa si el libro tiene imperfecciones.
     *
     * @param isbn ISBN del libro a devolver
     * @param estadoDevolucion Estado del libro devuelto
     * @return Préstamo actualizado con la devolución
     * @throws IllegalArgumentException Si no existe un préstamo activo para el libro
     */
    public Prestamo realizarDevolucion(String isbn, EstadoDevolucion estadoDevolucion) {
        // Buscar el préstamo activo del libro
        Prestamo prestamo = prestamoRepository.findPrestamoActivoByLibroIsbn(isbn)
            .orElseThrow(() -> new IllegalArgumentException("No existe un préstamo activo para el libro con ISBN: " + isbn));

        // Calcular multa si corresponde
        double multa = 0.0;
        if (estadoDevolucion == EstadoDevolucion.CON_IMPERFECCIONES) {
            multa = MULTA_POR_IMPERFECCION;
            bibliotecaSubject.notificarMultaAplicada(prestamo, multa);
        }

        // Registrar la devolución
        prestamo.registrarDevolucion(LocalDate.now(), estadoDevolucion, multa);
        Prestamo prestamoActualizado = prestamoRepository.save(prestamo);

        // Marcar el libro como disponible
        libroService.marcarComoDisponible(isbn);

        // Notificar a los observadores
        bibliotecaSubject.notificarDevolucionRealizada(prestamoActualizado);

        return prestamoActualizado;
    }

    /**
     * Obtiene todos los préstamos.
     *
     * @return Lista de todos los préstamos
     */
    public List<Prestamo> obtenerTodosLosPrestamos() {
        return prestamoRepository.findAll();
    }

    /**
     * Obtiene préstamos activos de un socio.
     *
     * @param socio Socio del cual obtener préstamos activos
     * @return Lista de préstamos activos
     */
    public List<Prestamo> obtenerPrestamosActivosDeSocio(Socio socio) {
        return prestamoRepository.findBySocioAndFechaDevolucionIsNull(socio);
    }

    /**
     * Obtiene préstamos activos de un libro.
     *
     * @param libro Libro del cual obtener préstamos activos
     * @return Lista de préstamos activos
     */
    public List<Prestamo> obtenerPrestamosActivosDeLibro(Libro libro) {
        return prestamoRepository.findByLibroAndFechaDevolucionIsNull(libro);
    }

    /**
     * Busca un préstamo por ID.
     *
     * @param id ID del préstamo
     * @return Optional con el préstamo si existe
     */
    public Optional<Prestamo> buscarPorId(Long id) {
        return prestamoRepository.findById(id);
    }

    /**
     * Obtiene el préstamo activo de un libro.
     *
     * @param isbn ISBN del libro
     * @return Optional con el préstamo activo si existe
     */
    public Optional<Prestamo> obtenerPrestamoActivo(String isbn) {
        return prestamoRepository.findPrestamoActivoByLibroIsbn(isbn);
    }
}

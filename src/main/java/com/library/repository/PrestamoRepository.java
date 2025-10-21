package com.library.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.library.model.Libro;
import com.library.model.Prestamo;
import com.library.model.Socio;

/**
 * Repositorio para la entidad Prestamo.
 * Proporciona métodos de acceso a datos para préstamos.
 * Implementa el patrón Repository de la arquitectura en capas.
 */
@Repository
public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {

    /**
     * Busca préstamos activos (no devueltos) de un socio.
     *
     * @param socio Socio del cual buscar préstamos activos
     * @return Lista de préstamos activos del socio
     */
    List<Prestamo> findBySocioAndFechaDevolucionIsNull(Socio socio);

    /**
     * Busca préstamos activos (no devueltos) de un libro.
     *
     * @param libro Libro del cual buscar préstamos activos
     * @return Lista de préstamos activos del libro
     */
    List<Prestamo> findByLibroAndFechaDevolucionIsNull(Libro libro);

    /**
     * Busca el préstamo activo de un libro específico.
     *
     * @param isbn ISBN del libro
     * @return Optional con el préstamo activo si existe
     */
    @Query("SELECT p FROM Prestamo p WHERE p.libro.isbn = :isbn AND p.fechaDevolucion IS NULL")
    Optional<Prestamo> findPrestamoActivoByLibroIsbn(@Param("isbn") String isbn);

    /**
     * Busca todos los préstamos de un socio.
     *
     * @param socio Socio del cual buscar préstamos
     * @return Lista de todos los préstamos del socio
     */
    List<Prestamo> findBySocio(Socio socio);

    /**
     * Busca todos los préstamos de un libro.
     *
     * @param libro Libro del cual buscar préstamos
     * @return Lista de todos los préstamos del libro
     */
    List<Prestamo> findByLibro(Libro libro);

    /**
     * Cuenta préstamos activos de un socio.
     *
     * @param socio Socio del cual contar préstamos activos
     * @return Cantidad de préstamos activos
     */
    long countBySocioAndFechaDevolucionIsNull(Socio socio);
}

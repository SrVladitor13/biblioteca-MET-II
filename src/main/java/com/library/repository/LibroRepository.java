package com.library.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.library.model.EstadoLibro;
import com.library.model.Libro;

/**
 * Repositorio para la entidad Libro.
 * Proporciona métodos de acceso a datos para libros.
 * Implementa el patrón Repository de la arquitectura en capas.
 */
@Repository
public interface LibroRepository extends JpaRepository<Libro, String> {

    /**
     * Busca libros por título (búsqueda parcial, case-insensitive).
     *
     * @param titulo Título o parte del título a buscar
     * @return Lista de libros que coinciden con el título
     */
    List<Libro> findByTituloContainingIgnoreCase(String titulo);

    /**
     * Busca libros por autor (búsqueda parcial, case-insensitive).
     *
     * @param autor Autor o parte del autor a buscar
     * @return Lista de libros que coinciden con el autor
     */
    List<Libro> findByAutorContainingIgnoreCase(String autor);

    /**
     * Busca libros por estado.
     *
     * @param estado Estado del libro (DISPONIBLE o PRESTADO)
     * @return Lista de libros con el estado especificado
     */
    List<Libro> findByEstado(EstadoLibro estado);

    /**
     * Busca un libro por ISBN.
     *
     * @param isbn ISBN del libro
     * @return Optional con el libro si existe
     */
    Optional<Libro> findByIsbn(String isbn);

    /**
     * Busca libros por título o autor (búsqueda combinada).
     *
     * @param titulo Título a buscar
     * @param autor Autor a buscar
     * @return Lista de libros que coinciden con título o autor
     */
    @Query("SELECT l FROM Libro l WHERE LOWER(l.titulo) LIKE LOWER(CONCAT('%', :titulo, '%')) " +
           "OR LOWER(l.autor) LIKE LOWER(CONCAT('%', :autor, '%'))")
    List<Libro> buscarPorTituloOAutor(@Param("titulo") String titulo, @Param("autor") String autor);

    /**
     * Cuenta libros por estado.
     *
     * @param estado Estado del libro
     * @return Cantidad de libros con el estado especificado
     */
    long countByEstado(EstadoLibro estado);
}

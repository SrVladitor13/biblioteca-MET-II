package com.library.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.library.model.EstadoLibro;
import com.library.model.Libro;
import com.library.repository.LibroRepository;

import jakarta.validation.Valid;

/**
 * Servicio para la gestión de libros.
 * Implementa la lógica de negocio relacionada con libros.
 * Sigue el principio SRP (Single Responsibility Principle).
 */
@Service
@Validated
@Transactional
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    /**
     * Busca libros por título, autor o ISBN.
     *
     * @param criterio Criterio de búsqueda
     * @return Lista de libros que coinciden con el criterio
     */
    public List<Libro> buscarLibros(String criterio) {
        if (criterio == null || criterio.trim().isEmpty()) {
            return libroRepository.findAll();
        }

        // Buscar por ISBN exacto primero
        Optional<Libro> libroPorIsbn = libroRepository.findByIsbn(criterio.trim());
        if (libroPorIsbn.isPresent()) {
            return List.of(libroPorIsbn.get());
        }

        // Buscar por título o autor
        return libroRepository.buscarPorTituloOAutor(criterio, criterio);
    }

    /**
     * Busca un libro por ISBN.
     *
     * @param isbn ISBN del libro
     * @return Optional con el libro si existe
     */
    public Optional<Libro> buscarPorIsbn(String isbn) {
        return libroRepository.findByIsbn(isbn);
    }

    /**
     * Obtiene todos los libros.
     *
     * @return Lista de todos los libros
     */
    public List<Libro> obtenerTodosLosLibros() {
        return libroRepository.findAll();
    }

    /**
     * Obtiene libros disponibles para préstamo.
     *
     * @return Lista de libros disponibles
     */
    public List<Libro> obtenerLibrosDisponibles() {
        return libroRepository.findByEstado(EstadoLibro.DISPONIBLE);
    }

    /**
     * Guarda un nuevo libro en la base de datos.
     *
     * @param libro Libro a guardar
     * @return Libro guardado
     */
    public Libro guardarLibro(@Valid Libro libro) {
        return libroRepository.save(libro);
    }

    /**
     * Verifica si un libro está disponible para préstamo.
     *
     * @param isbn ISBN del libro
     * @return true si está disponible, false en caso contrario
     */
    public boolean estaDisponible(String isbn) {
        Optional<Libro> libro = libroRepository.findByIsbn(isbn);
        return libro.isPresent() && libro.get().estaDisponible();
    }

    /**
     * Marca un libro como prestado.
     *
     * @param isbn ISBN del libro
     * @throws IllegalArgumentException Si el libro no existe o no está disponible
     */
    public void marcarComoPrestado(String isbn) {
        Libro libro = libroRepository.findByIsbn(isbn)
            .orElseThrow(() -> new IllegalArgumentException("Libro no encontrado con ISBN: " + isbn));

        if (!libro.estaDisponible()) {
            throw new IllegalStateException("El libro no está disponible para préstamo");
        }

        libro.marcarComoPrestado();
        libroRepository.save(libro);
    }

    /**
     * Marca un libro como disponible.
     *
     * @param isbn ISBN del libro
     * @throws IllegalArgumentException Si el libro no existe
     */
    public void marcarComoDisponible(String isbn) {
        Libro libro = libroRepository.findByIsbn(isbn)
            .orElseThrow(() -> new IllegalArgumentException("Libro no encontrado con ISBN: " + isbn));

        libro.marcarComoDisponible();
        libroRepository.save(libro);
    }

    /**
     * Elimina un libro de la base de datos.
     *
     * @param isbn ISBN del libro a eliminar
     */
    public void eliminarLibro(String isbn) {
        libroRepository.deleteById(isbn);
    }
}

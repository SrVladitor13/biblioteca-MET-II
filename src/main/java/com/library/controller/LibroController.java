package com.library.controller;

import com.library.controller.dto.ApiResponse;
import com.library.controller.dto.LibroDTO;
import com.library.model.Libro;
import com.library.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador REST para la gestión de libros.
 * Maneja las peticiones HTTP relacionadas con libros.
 * Implementa el patrón MVC (Controller).
 * 
 * @author Sistema de Biblioteca
 * @version 1.0
 */
@RestController
@RequestMapping("/libros")
@CrossOrigin(origins = "*")
public class LibroController {

    @Autowired
    private LibroService libroService;

    /**
     * Busca libros por criterio (título, autor o ISBN).
     * 
     * @param criterio Criterio de búsqueda
     * @return ResponseEntity con lista de libros encontrados
     */
    @GetMapping("/buscar")
    public ResponseEntity<ApiResponse<List<LibroDTO>>> buscarLibros(
            @RequestParam(required = false) String criterio) {
        try {
            List<Libro> libros = libroService.buscarLibros(criterio);
            List<LibroDTO> librosDTO = libros.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
            
            return ResponseEntity.ok(ApiResponse.success(
                "Libros encontrados: " + librosDTO.size(), 
                librosDTO
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("Error al buscar libros: " + e.getMessage()));
        }
    }

    /**
     * Obtiene todos los libros.
     * 
     * @return ResponseEntity con lista de todos los libros
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<LibroDTO>>> obtenerTodosLosLibros() {
        try {
            List<Libro> libros = libroService.obtenerTodosLosLibros();
            List<LibroDTO> librosDTO = libros.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
            
            return ResponseEntity.ok(ApiResponse.success(
                "Libros obtenidos exitosamente", 
                librosDTO
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("Error al obtener libros: " + e.getMessage()));
        }
    }

    /**
     * Obtiene un libro por ISBN.
     * 
     * @param isbn ISBN del libro
     * @return ResponseEntity con el libro encontrado
     */
    @GetMapping("/{isbn}")
    public ResponseEntity<ApiResponse<LibroDTO>> obtenerLibroPorIsbn(@PathVariable String isbn) {
        try {
            Libro libro = libroService.buscarPorIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Libro no encontrado"));
            
            return ResponseEntity.ok(ApiResponse.success(
                "Libro encontrado", 
                convertirADTO(libro)
            ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("Error al obtener libro: " + e.getMessage()));
        }
    }

    /**
     * Crea un nuevo libro.
     * 
     * @param libroDTO Datos del libro a crear
     * @return ResponseEntity con el libro creado
     */
    @PostMapping
    public ResponseEntity<ApiResponse<LibroDTO>> crearLibro(@Valid @RequestBody LibroDTO libroDTO) {
        try {
            Libro libro = convertirAEntidad(libroDTO);
            Libro libroGuardado = libroService.guardarLibro(libro);
            
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                    "Libro creado exitosamente", 
                    convertirADTO(libroGuardado)
                ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error("Error al crear libro: " + e.getMessage()));
        }
    }

    /**
     * Convierte una entidad Libro a DTO.
     * 
     * @param libro Entidad Libro
     * @return LibroDTO
     */
    private LibroDTO convertirADTO(Libro libro) {
        return new LibroDTO(
            libro.getIsbn(),
            libro.getAutor(),
            libro.getTitulo(),
            libro.getEstado()
        );
    }

    /**
     * Convierte un DTO a entidad Libro.
     * 
     * @param dto LibroDTO
     * @return Entidad Libro
     */
    private Libro convertirAEntidad(LibroDTO dto) {
        return new Libro(
            dto.getIsbn(),
            dto.getAutor(),
            dto.getTitulo()
        );
    }
}

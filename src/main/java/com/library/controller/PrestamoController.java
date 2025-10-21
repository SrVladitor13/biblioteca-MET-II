package com.library.controller;

import com.library.controller.dto.ApiResponse;
import com.library.controller.dto.DevolucionRequestDTO;
import com.library.controller.dto.PrestamoRequestDTO;
import com.library.model.Libro;
import com.library.model.Prestamo;
import com.library.model.Socio;
import com.library.service.LibroService;
import com.library.service.PrestamoService;
import com.library.service.SocioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Controlador REST para la gestión de préstamos y devoluciones.
 * Maneja las peticiones HTTP relacionadas con préstamos.
 * Implementa el patrón MVC (Controller).
 * 
 * @author Sistema de Biblioteca
 * @version 1.0
 */
@RestController
@RequestMapping("/prestamos")
@CrossOrigin(origins = "*")
public class PrestamoController {

    @Autowired
    private PrestamoService prestamoService;

    @Autowired
    private LibroService libroService;

    @Autowired
    private SocioService socioService;

    /**
     * Realiza un préstamo de libro a un socio.
     * Valida que el libro esté disponible y que el socio exista.
     * 
     * @param request Datos del préstamo (ISBN del libro y número de socio)
     * @return ResponseEntity con el resultado del préstamo
     */
    @PostMapping
    public ResponseEntity<ApiResponse<Map<String, Object>>> realizarPrestamo(
            @Valid @RequestBody PrestamoRequestDTO request) {
        try {
            // Buscar el libro
            Libro libro = libroService.buscarPorIsbn(request.getIsbnLibro())
                .orElseThrow(() -> new IllegalArgumentException("Libro no encontrado con ISBN: " + request.getIsbnLibro()));

            // Verificar disponibilidad
            if (!libro.estaDisponible()) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(ApiResponse.error("El libro no está disponible. Estado actual: " + libro.getEstado()));
            }

            // Buscar el socio
            Socio socio = socioService.buscarPorNroSocio(request.getNroSocio())
                .orElseThrow(() -> new IllegalArgumentException("Socio no encontrado con número: " + request.getNroSocio()));

            // Realizar el préstamo
            Prestamo prestamo = prestamoService.realizarPrestamo(libro, socio);

            // Preparar respuesta
            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("idPrestamo", prestamo.getIdPrestamo());
            respuesta.put("libro", libro.getTitulo());
            respuesta.put("socio", socio.getNombre());
            respuesta.put("fechaInicio", prestamo.getFechaInicio());

            return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Préstamo realizado exitosamente", respuesta));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(e.getMessage()));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("Error al realizar préstamo: " + e.getMessage()));
        }
    }

    /**
     * Realiza la devolución de un libro.
     * Aplica multa si el libro tiene imperfecciones.
     * 
     * @param request Datos de la devolución (ISBN del libro y estado)
     * @return ResponseEntity con el resultado de la devolución
     */
    @PostMapping("/devolucion")
    public ResponseEntity<ApiResponse<Map<String, Object>>> realizarDevolucion(
            @Valid @RequestBody DevolucionRequestDTO request) {
        try {
            // Realizar la devolución
            Prestamo prestamo = prestamoService.realizarDevolucion(
                request.getIsbnLibro(), 
                request.getEstadoDevolucion()
            );

            // Preparar respuesta
            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("idPrestamo", prestamo.getIdPrestamo());
            respuesta.put("libro", prestamo.getLibro().getTitulo());
            respuesta.put("socio", prestamo.getSocio().getNombre());
            respuesta.put("fechaDevolucion", prestamo.getFechaDevolucion());
            respuesta.put("estadoDevolucion", prestamo.getEstadoDevolucion());
            respuesta.put("multa", prestamo.getMulta());

            String mensaje = prestamo.getMulta() > 0 
                ? "Devolución realizada con multa de $" + prestamo.getMulta()
                : "Devolución realizada exitosamente";

            return ResponseEntity.ok(ApiResponse.success(mensaje, respuesta));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("Error al realizar devolución: " + e.getMessage()));
        }
    }
}

package com.library.controller;

import com.library.controller.dto.ApiResponse;
import com.library.controller.dto.SocioDTO;
import com.library.model.Socio;
import com.library.service.SocioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador REST para la gestión de socios.
 * Maneja las peticiones HTTP relacionadas con socios.
 * Implementa el patrón MVC (Controller).
 * 
 * @author Sistema de Biblioteca
 * @version 1.0
 */
@RestController
@RequestMapping("/socios")
@CrossOrigin(origins = "*")
public class SocioController {

    @Autowired
    private SocioService socioService;

    /**
     * Registra un nuevo socio.
     * Valida que no exista un socio con el mismo DNI.
     * 
     * @param socioDTO Datos del socio a registrar
     * @return ResponseEntity con el socio registrado
     */
    @PostMapping
    public ResponseEntity<ApiResponse<SocioDTO>> registrarSocio(@Valid @RequestBody SocioDTO socioDTO) {
        try {
            Socio socio = convertirAEntidad(socioDTO);
            Socio socioGuardado = socioService.registrarSocio(socio);
            
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                    "Socio registrado exitosamente", 
                    convertirADTO(socioGuardado)
                ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error("Error al registrar socio: " + e.getMessage()));
        }
    }

    /**
     * Obtiene todos los socios.
     * 
     * @return ResponseEntity con lista de todos los socios
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<SocioDTO>>> obtenerTodosLosSocios() {
        try {
            List<Socio> socios = socioService.obtenerTodosLosSocios();
            List<SocioDTO> sociosDTO = socios.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
            
            return ResponseEntity.ok(ApiResponse.success(
                "Socios obtenidos exitosamente", 
                sociosDTO
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("Error al obtener socios: " + e.getMessage()));
        }
    }

    /**
     * Busca un socio por DNI.
     * 
     * @param dni DNI del socio
     * @return ResponseEntity con el socio encontrado
     */
    @GetMapping("/dni/{dni}")
    public ResponseEntity<ApiResponse<SocioDTO>> buscarPorDni(@PathVariable String dni) {
        try {
            Socio socio = socioService.buscarPorDni(dni)
                .orElseThrow(() -> new IllegalArgumentException("Socio no encontrado con DNI: " + dni));
            
            return ResponseEntity.ok(ApiResponse.success(
                "Socio encontrado", 
                convertirADTO(socio)
            ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("Error al buscar socio: " + e.getMessage()));
        }
    }

    /**
     * Busca un socio por número de socio.
     * 
     * @param nroSocio Número de socio
     * @return ResponseEntity con el socio encontrado
     */
    @GetMapping("/{nroSocio}")
    public ResponseEntity<ApiResponse<SocioDTO>> buscarPorNroSocio(@PathVariable Long nroSocio) {
        try {
            Socio socio = socioService.buscarPorNroSocio(nroSocio)
                .orElseThrow(() -> new IllegalArgumentException("Socio no encontrado"));
            
            return ResponseEntity.ok(ApiResponse.success(
                "Socio encontrado", 
                convertirADTO(socio)
            ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("Error al buscar socio: " + e.getMessage()));
        }
    }

    /**
     * Convierte una entidad Socio a DTO.
     * 
     * @param socio Entidad Socio
     * @return SocioDTO
     */
    private SocioDTO convertirADTO(Socio socio) {
        return new SocioDTO(
            socio.getNroSocio(),
            socio.getNombre(),
            socio.getDni(),
            socio.getEmail(),
            socio.getTelefono()
        );
    }

    /**
     * Convierte un DTO a entidad Socio.
     * 
     * @param dto SocioDTO
     * @return Entidad Socio
     */
    private Socio convertirAEntidad(SocioDTO dto) {
        return new Socio(
            dto.getNombre(),
            dto.getDni(),
            dto.getEmail(),
            dto.getTelefono()
        );
    }
}

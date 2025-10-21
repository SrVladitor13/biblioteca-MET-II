package com.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación de gestión de biblioteca.
 * Utiliza Spring Boot para configuración automática y arranque de la aplicación.
 */
@SpringBootApplication
public class BibliotecaApplication {

    /**
     * Método principal que inicia la aplicación Spring Boot.
     *
     * @param args Argumentos de línea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(BibliotecaApplication.class, args);
        System.out.println("===========================================");
        System.out.println("Sistema de Biblioteca iniciado exitosamente");
        System.out.println("Servidor corriendo en: http://localhost:8080/api");
        System.out.println("===========================================");
    }
}

package com.library.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Configuración de la base de datos y JPA.
 * Habilita repositorios JPA y gestión de transacciones.
 */
@Configuration
@EnableJpaRepositories(basePackages = "com.library.repository")
@EnableTransactionManagement
public class DatabaseConfig {
}

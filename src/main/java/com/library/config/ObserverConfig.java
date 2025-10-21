package com.library.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.library.service.observer.BibliotecaSubject;
import com.library.service.observer.LoggerObserver;

@Configuration
public class ObserverConfig {

    /**
     * Crea y configura el subject de la biblioteca.
     * Registra el observador de logging.
     *
     * @param loggerObserver Observador de logging
     * @return BibliotecaSubject configurado
     */
    @Bean
    public BibliotecaSubject bibliotecaSubject(LoggerObserver loggerObserver) {
        BibliotecaSubject subject = new BibliotecaSubject();
        subject.agregarObservador(loggerObserver);
        return subject;
    }
}

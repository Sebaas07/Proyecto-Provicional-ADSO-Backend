package com.tareas.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

/**
 * Punto de entrada de la aplicación.
 * @EnableMongoAuditing habilita @CreatedDate / @LastModifiedDate en los documentos.
 */
@SpringBootApplication
@EnableMongoAuditing
public class TareasApplication {
    public static void main(String[] args) {
        SpringApplication.run(TareasApplication.class, args);
    }
}

package com.tareas.api.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Representa una tarea creada por un profesor.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "tareas")
public class Tarea {

    @Id
    private String id;

    private String titulo;

    private String descripcion;

    private LocalDate fechaEntrega;

    private EstadoTarea estado = EstadoTarea.PENDIENTE;

    /** Nombre de usuario del profesor que creó la tarea. */
    private String creadoPor;

    /**
     * Fecha de creación — la asigna automáticamente Spring Data al persistir.
     * Requiere @EnableMongoAuditing en TareasApplication.
     */
    @CreatedDate
    private LocalDateTime fechaCreacion;
}

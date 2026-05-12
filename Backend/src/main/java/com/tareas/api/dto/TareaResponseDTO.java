package com.tareas.api.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/** DTO de respuesta con los datos de una tarea. */
@Data
@Builder
public class TareaResponseDTO {
    private String id;
    private String titulo;
    private String descripcion;
    private LocalDate fechaEntrega;
    private String estado;
    private String creadoPor;
    private LocalDateTime fechaCreacion;
}

package com.tareas.api.dto;

import com.tareas.api.model.EstadoTarea;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * DTO para que un estudiante actualice el estado de su tarea.
 * Al usar el enum directamente, Jackson valida el valor automáticamente
 * y devuelve 400 si el valor no es válido, sin necesidad de try/catch.
 * Valores aceptados: PENDIENTE, EN_PROGRESO, COMPLETADA.
 */
@Data
public class ActualizarEstadoDTO {

    @NotNull(message = "El estado es obligatorio")
    private EstadoTarea estado;
}

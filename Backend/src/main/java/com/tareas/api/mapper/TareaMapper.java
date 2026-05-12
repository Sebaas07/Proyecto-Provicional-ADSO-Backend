package com.tareas.api.mapper;

import com.tareas.api.dto.TareaResponseDTO;
import com.tareas.api.model.Tarea;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Convierte entre la entidad Tarea y su DTO de respuesta.
 * MapStruct genera la implementación en tiempo de compilación.
 */
@Mapper(componentModel = "spring")
public interface TareaMapper {

    @Mapping(target = "estado", expression = "java(tarea.getEstado().name())")
    TareaResponseDTO toResponse(Tarea tarea);

    List<TareaResponseDTO> toResponseList(List<Tarea> tareas);
}

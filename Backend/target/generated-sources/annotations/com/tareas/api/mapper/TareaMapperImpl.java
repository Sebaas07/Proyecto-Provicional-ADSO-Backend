package com.tareas.api.mapper;

import com.tareas.api.dto.TareaResponseDTO;
import com.tareas.api.model.Tarea;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-07T20:42:55-0500",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class TareaMapperImpl implements TareaMapper {

    @Override
    public TareaResponseDTO toResponse(Tarea tarea) {
        if ( tarea == null ) {
            return null;
        }

        TareaResponseDTO.TareaResponseDTOBuilder tareaResponseDTO = TareaResponseDTO.builder();

        tareaResponseDTO.creadoPor( tarea.getCreadoPor() );
        tareaResponseDTO.descripcion( tarea.getDescripcion() );
        tareaResponseDTO.fechaCreacion( tarea.getFechaCreacion() );
        tareaResponseDTO.fechaEntrega( tarea.getFechaEntrega() );
        tareaResponseDTO.id( tarea.getId() );
        tareaResponseDTO.titulo( tarea.getTitulo() );

        tareaResponseDTO.estado( tarea.getEstado().name() );

        return tareaResponseDTO.build();
    }

    @Override
    public List<TareaResponseDTO> toResponseList(List<Tarea> tareas) {
        if ( tareas == null ) {
            return null;
        }

        List<TareaResponseDTO> list = new ArrayList<TareaResponseDTO>( tareas.size() );
        for ( Tarea tarea : tareas ) {
            list.add( toResponse( tarea ) );
        }

        return list;
    }
}

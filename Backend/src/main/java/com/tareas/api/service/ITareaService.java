package com.tareas.api.service;

import com.tareas.api.dto.ActualizarEstadoDTO;
import com.tareas.api.dto.TareaRequestDTO;
import com.tareas.api.dto.TareaResponseDTO;
import com.tareas.api.model.EstadoTarea;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ITareaService {
    TareaResponseDTO crear(TareaRequestDTO dto, String profesorUsername);
    Page<TareaResponseDTO> listarTodas(Pageable pageable);
    Page<TareaResponseDTO> listarPorEstado(EstadoTarea estado, Pageable pageable);
    TareaResponseDTO obtenerPorId(String id);
    TareaResponseDTO actualizar(String id, TareaRequestDTO dto, String profesorUsername);
    TareaResponseDTO actualizarEstado(String id, ActualizarEstadoDTO dto);
    void eliminar(String id, String profesorUsername);
}

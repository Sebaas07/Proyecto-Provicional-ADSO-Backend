package com.tareas.api.service;

import com.tareas.api.dto.ActualizarEstadoDTO;
import com.tareas.api.dto.TareaRequestDTO;
import com.tareas.api.dto.TareaResponseDTO;
import com.tareas.api.exception.ResourceNotFoundException;
import com.tareas.api.mapper.TareaMapper;
import com.tareas.api.model.EstadoTarea;
import com.tareas.api.model.Tarea;
import com.tareas.api.repository.TareaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

/**
 * Implementación del servicio de tareas.
 * Profesores crean, editan y eliminan.
 * Estudiantes consultan y actualizan el estado.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TareaServiceImpl implements ITareaService {

    private final TareaRepository tareaRepository;
    private final TareaMapper tareaMapper;

    @Override
    public TareaResponseDTO crear(TareaRequestDTO dto, String profesorUsername) {
        Tarea tarea = new Tarea();
        tarea.setTitulo(dto.getTitulo());
        tarea.setDescripcion(dto.getDescripcion());
        tarea.setFechaEntrega(dto.getFechaEntrega());
        tarea.setCreadoPor(profesorUsername);

        Tarea guardada = tareaRepository.save(tarea);
        log.info("Tarea '{}' creada por {}", guardada.getTitulo(), profesorUsername);
        return tareaMapper.toResponse(guardada);
    }

    @Override
    public Page<TareaResponseDTO> listarTodas(Pageable pageable) {
        return tareaRepository.findAll(pageable).map(tareaMapper::toResponse);
    }

    @Override
    public Page<TareaResponseDTO> listarPorEstado(EstadoTarea estado, Pageable pageable) {
        return tareaRepository.findByEstado(estado, pageable).map(tareaMapper::toResponse);
    }

    @Override
    public TareaResponseDTO obtenerPorId(String id) {
        return tareaMapper.toResponse(buscarOLanzar(id));
    }

    @Override
    public TareaResponseDTO actualizar(String id, TareaRequestDTO dto, String profesorUsername) {
        Tarea tarea = buscarOLanzar(id);
        if (!tarea.getCreadoPor().equals(profesorUsername)) {
            throw new AccessDeniedException("No tienes permiso para editar esta tarea");
        }
        tarea.setTitulo(dto.getTitulo());
        tarea.setDescripcion(dto.getDescripcion());
        tarea.setFechaEntrega(dto.getFechaEntrega());
        log.info("Tarea {} actualizada por {}", id, profesorUsername);
        return tareaMapper.toResponse(tareaRepository.save(tarea));
    }

    @Override
    public TareaResponseDTO actualizarEstado(String id, ActualizarEstadoDTO dto) {
        Tarea tarea = buscarOLanzar(id);
        // El enum ya fue validado por Jackson al deserializar el DTO.
        // Si el valor no existe en EstadoTarea, Spring lanza HttpMessageNotReadableException (400).
        tarea.setEstado(dto.getEstado());
        log.info("Estado de tarea {} cambiado a {}", id, dto.getEstado());
        return tareaMapper.toResponse(tareaRepository.save(tarea));
    }

    @Override
    public void eliminar(String id, String profesorUsername) {
        Tarea tarea = buscarOLanzar(id);
        if (!tarea.getCreadoPor().equals(profesorUsername)) {
            throw new AccessDeniedException("No tienes permiso para eliminar esta tarea");
        }
        tareaRepository.deleteById(id);
        log.info("Tarea {} eliminada por {}", id, profesorUsername);
    }

    private Tarea buscarOLanzar(String id) {
        return tareaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con id: " + id));
    }
}

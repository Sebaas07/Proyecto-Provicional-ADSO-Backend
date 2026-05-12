package com.tareas.api.controller;

import com.tareas.api.dto.ActualizarEstadoDTO;
import com.tareas.api.dto.TareaRequestDTO;
import com.tareas.api.dto.TareaResponseDTO;
import com.tareas.api.model.EstadoTarea;
import com.tareas.api.service.ITareaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

/**
 * Endpoints de gestión de tareas.
 * PROFESOR: crear, actualizar, eliminar.
 * ESTUDIANTE y PROFESOR: listar, obtener por id, cambiar estado.
 */
@Tag(name = "Tareas", description = "Gestión de tareas para estudiantes y profesores")
@RestController
@RequestMapping("/api/v1/tareas")
@RequiredArgsConstructor
public class TareaController {

    private final ITareaService tareaService;

    @Operation(summary = "Listar todas las tareas (paginado). Filtrar por estado con ?estado=PENDIENTE")
    @GetMapping
    public ResponseEntity<Page<TareaResponseDTO>> listar(
            @RequestParam(required = false) EstadoTarea estado,
            @PageableDefault(size = 20, sort = "fechaCreacion", direction = Sort.Direction.DESC) Pageable pageable) {

        Page<TareaResponseDTO> resultado = (estado != null)
                ? tareaService.listarPorEstado(estado, pageable)
                : tareaService.listarTodas(pageable);

        return ResponseEntity.ok(resultado);
    }

    @Operation(summary = "Obtener una tarea por su ID")
    @GetMapping("/{id}")
    public ResponseEntity<TareaResponseDTO> obtener(@PathVariable String id) {
        return ResponseEntity.ok(tareaService.obtenerPorId(id));
    }

    @Operation(summary = "Crear una tarea — solo PROFESOR")
    @PostMapping
    public ResponseEntity<TareaResponseDTO> crear(
            @Valid @RequestBody TareaRequestDTO dto,
            @AuthenticationPrincipal UserDetails userDetails) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(tareaService.crear(dto, userDetails.getUsername()));
    }

    @Operation(summary = "Actualizar una tarea completa — solo PROFESOR y solo si la creó él")
    @PutMapping("/{id}")
    public ResponseEntity<TareaResponseDTO> actualizar(
            @PathVariable String id,
            @Valid @RequestBody TareaRequestDTO dto,
            @AuthenticationPrincipal UserDetails userDetails) {

        return ResponseEntity.ok(tareaService.actualizar(id, dto, userDetails.getUsername()));
    }

    @Operation(summary = "Cambiar el estado de una tarea — ESTUDIANTE y PROFESOR")
    @PatchMapping("/{id}/estado")
    public ResponseEntity<TareaResponseDTO> actualizarEstado(
            @PathVariable String id,
            @Valid @RequestBody ActualizarEstadoDTO dto) {

        return ResponseEntity.ok(tareaService.actualizarEstado(id, dto));
    }

    @Operation(summary = "Eliminar una tarea — solo PROFESOR y solo si la creó él")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable String id,
            @AuthenticationPrincipal UserDetails userDetails) {

        tareaService.eliminar(id, userDetails.getUsername());
        return ResponseEntity.noContent().build();
    }
}

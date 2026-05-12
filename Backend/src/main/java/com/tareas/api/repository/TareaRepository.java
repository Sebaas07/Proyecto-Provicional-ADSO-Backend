package com.tareas.api.repository;

import com.tareas.api.model.EstadoTarea;
import com.tareas.api.model.Tarea;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TareaRepository extends MongoRepository<Tarea, String> {

    Page<Tarea> findByEstado(EstadoTarea estado, Pageable pageable);

    List<Tarea> findByCreadoPor(String nombreUsuario);
}

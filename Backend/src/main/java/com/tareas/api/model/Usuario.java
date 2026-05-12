package com.tareas.api.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/**
 * Perfil del usuario almacenado en la colección "usuarios".
 * Contiene datos personales, sin credenciales.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "usuarios")
public class Usuario {

    @Id
    private ObjectId id;

    private String nombresCompletos;

    private String fotoPerfil;

    private boolean activo = true;

    /**
     * Fecha de registro — la asigna automáticamente Spring Data al persistir.
     * Requiere @EnableMongoAuditing en TareasApplication.
     */
    @CreatedDate
    private LocalDateTime fechaRegistro;
}

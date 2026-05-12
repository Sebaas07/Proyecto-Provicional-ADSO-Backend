package com.tareas.api.model;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Credenciales del usuario en la colección "usuarios-auth".
 * Comparte el mismo ID que su perfil en "usuarios".
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "usuarios-auth")
public class UsuarioAuth {

    @Id
    private ObjectId id;

    @Indexed(unique = true)
    private String nombreUsuario;

    @Indexed(unique = true)
    private String email;

    private String contrasena;

    private Rol rol;
}

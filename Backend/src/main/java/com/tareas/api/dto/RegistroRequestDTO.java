package com.tareas.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * DTO para el registro de nuevos usuarios.
 * El rol no es configurable por el cliente: todos se registran como ESTUDIANTE.
 * Para crear un PROFESOR se requiere un endpoint admin separado (con autorización).
 */
@Data
public class RegistroRequestDTO {

    @NotBlank(message = "El nombre completo es obligatorio")
    private String nombresCompletos;

    @NotBlank(message = "El nombre de usuario es obligatorio")
    @Size(min = 3, max = 30, message = "El nombre de usuario debe tener entre 3 y 30 caracteres")
    private String nombreUsuario;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no tiene un formato válido")
    private String email;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
    private String contrasena;
}

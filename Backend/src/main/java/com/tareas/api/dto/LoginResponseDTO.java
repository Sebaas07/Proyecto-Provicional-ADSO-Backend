package com.tareas.api.dto;

import lombok.Builder;
import lombok.Data;

/** Respuesta del login con token JWT e información básica del usuario. */
@Data
@Builder
public class LoginResponseDTO {
    private String token;
    private String nombreUsuario;
    private String email;
    private String rol;
    private String nombresCompletos;
    private String mensaje;
}

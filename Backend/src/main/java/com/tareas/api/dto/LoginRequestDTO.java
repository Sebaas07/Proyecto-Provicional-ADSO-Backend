package com.tareas.api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** DTO para el login — acepta email o nombre de usuario. */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDTO {

    @NotBlank(message = "El login (email o nombre de usuario) es obligatorio")
    private String login;

    @NotBlank(message = "La contraseña es obligatoria")
    private String contrasena;
}

package com.tareas.api.controller;

import com.tareas.api.dto.LoginRequestDTO;
import com.tareas.api.dto.LoginResponseDTO;
import com.tareas.api.dto.RegistroRequestDTO;
import com.tareas.api.dto.RegistroResponseDTO;
import com.tareas.api.service.IAuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * FASE 3: Endpoints de autenticación.
 * FASE 7: Anotaciones Swagger.
 */
@Tag(name = "Autenticación", description = "Registro y login de usuarios")
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IAuthService authService;

    @Operation(summary = "Registrar un nuevo usuario (ESTUDIANTE o PROFESOR)")
    @PostMapping("/register")
    public ResponseEntity<RegistroResponseDTO> registrar(@Valid @RequestBody RegistroRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registrar(dto));
    }

    @Operation(summary = "Login — devuelve token JWT")
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO dto) {
        return ResponseEntity.ok(authService.login(dto));
    }
}

package com.tareas.api.service;

import com.tareas.api.dto.LoginRequestDTO;
import com.tareas.api.dto.LoginResponseDTO;
import com.tareas.api.dto.RegistroRequestDTO;
import com.tareas.api.dto.RegistroResponseDTO;

public interface IAuthService {
    RegistroResponseDTO registrar(RegistroRequestDTO dto);
    LoginResponseDTO login(LoginRequestDTO dto);
}

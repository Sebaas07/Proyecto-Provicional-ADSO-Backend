package com.tareas.api.service;

import com.tareas.api.config.JwtService;
import com.tareas.api.dto.LoginRequestDTO;
import com.tareas.api.dto.LoginResponseDTO;
import com.tareas.api.dto.RegistroRequestDTO;
import com.tareas.api.dto.RegistroResponseDTO;
import com.tareas.api.exception.EmailAlreadyExistsException;
import com.tareas.api.exception.InvalidCredentialsException;
import com.tareas.api.exception.UsernameAlreadyExistsException;
import com.tareas.api.model.Rol;
import com.tareas.api.model.Usuario;
import com.tareas.api.model.UsuarioAuth;
import com.tareas.api.repository.UsuarioAuthRepository;
import com.tareas.api.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

/**
 * Implementación del servicio de autenticación.
 *
 * Nota sobre @Transactional: MongoDB solo soporta transacciones multi-documento
 * con Replica Set (MongoDB Atlas lo proporciona por defecto). En un MongoDB local
 * sin replica set esta anotación se ignora. Si se usa un entorno local, considerar
 * inicializar un replica set de un solo nodo.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements IAuthService {

    private final UsuarioAuthRepository usuarioAuthRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    @Transactional
    public RegistroResponseDTO registrar(RegistroRequestDTO dto) {
        log.info("Registrando usuario: {}", dto.getEmail());

        if (usuarioAuthRepository.existsByEmail(dto.getEmail())) {
            throw new EmailAlreadyExistsException("El email " + dto.getEmail() + " ya está registrado");
        }
        if (usuarioAuthRepository.existsByNombreUsuario(dto.getNombreUsuario())) {
            throw new UsernameAlreadyExistsException("El nombre de usuario " + dto.getNombreUsuario() + " ya está en uso");
        }

        // ID compartido entre las dos colecciones
        ObjectId id = new ObjectId();

        /*
         * El rol se fija siempre como ESTUDIANTE en el registro público.
         * Para crear un PROFESOR se debe usar un endpoint admin protegido
         * (con rol ADMIN o similar), no expuesto aquí.
         */
        Rol rol = Rol.ESTUDIANTE;

        // Perfil (colección: usuarios)
        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario.setNombresCompletos(dto.getNombresCompletos());

        // Credenciales (colección: usuarios-auth)
        UsuarioAuth auth = UsuarioAuth.builder()
                .id(id)
                .nombreUsuario(dto.getNombreUsuario())
                .email(dto.getEmail())
                .contrasena(passwordEncoder.encode(dto.getContrasena()))
                .rol(rol)
                .build();

        usuarioRepository.save(usuario);
        usuarioAuthRepository.save(auth);

        log.info("Usuario registrado con ID {} y rol {}", id, rol);
        return RegistroResponseDTO.builder().mensaje("Usuario registrado exitosamente").build();
    }

    @Override
    public LoginResponseDTO login(LoginRequestDTO dto) {
        // Busca por email o por nombre de usuario
        UsuarioAuth auth = usuarioAuthRepository
                .findByEmailOrNombreUsuario(dto.getLogin(), dto.getLogin())
                .orElseThrow(() -> new InvalidCredentialsException("Credenciales inválidas"));

        if (!passwordEncoder.matches(dto.getContrasena(), auth.getContrasena())) {
            throw new InvalidCredentialsException("Credenciales inválidas");
        }

        Usuario perfil = usuarioRepository.findById(auth.getId())
                .orElseThrow(() -> new InvalidCredentialsException("Perfil de usuario no encontrado"));

        String token = jwtService.generarToken(
                Map.of("rol", auth.getRol().name(), "email", auth.getEmail()),
                auth.getNombreUsuario()
        );

        log.info("Login exitoso para: {}", auth.getNombreUsuario());

        return LoginResponseDTO.builder()
                .token(token)
                .nombreUsuario(auth.getNombreUsuario())
                .email(auth.getEmail())
                .rol(auth.getRol().name())
                .nombresCompletos(perfil.getNombresCompletos())
                .mensaje("Autenticación exitosa")
                .build();
    }
}

package com.tareas.api.repository;

import com.tareas.api.model.UsuarioAuth;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UsuarioAuthRepository extends MongoRepository<UsuarioAuth, ObjectId> {

    Optional<UsuarioAuth> findByEmail(String email);

    Optional<UsuarioAuth> findByNombreUsuario(String nombreUsuario);

    Optional<UsuarioAuth> findByEmailOrNombreUsuario(String email, String nombreUsuario);

    boolean existsByEmail(String email);

    boolean existsByNombreUsuario(String nombreUsuario);
}

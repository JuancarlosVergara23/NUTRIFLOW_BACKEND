package com.nutriflow.nutriflow_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutriflow.nutriflow_backend.model.Persona;
import com.nutriflow.nutriflow_backend.model.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Buscar perfil de usuario mediante la persona asociada
    Optional<Usuario> findByPersona(Persona persona);

    // Verificar si una persona ya tiene perfil de usuario
    boolean existsByPersona(Persona persona);

}
package com.nutriflow.nutriflow_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutriflow.nutriflow_backend.model.Persona;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {

    // Buscar persona por correo
    Optional<Persona> findByCorreo(String correo);

    // Verificar si ya existe un correo registrado
    boolean existsByCorreo(String correo);

}
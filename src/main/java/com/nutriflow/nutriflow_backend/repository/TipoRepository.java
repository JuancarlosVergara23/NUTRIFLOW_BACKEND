package com.nutriflow.nutriflow_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutriflow.nutriflow_backend.model.Tipo;

@Repository
public interface TipoRepository extends JpaRepository<Tipo, Long> {

    // Buscar tipo por nombre
    Optional<Tipo> findByNombre(String nombre);

}
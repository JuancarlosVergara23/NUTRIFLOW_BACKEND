package com.nutriflow.nutriflow_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutriflow.nutriflow_backend.model.PlanAlimenticio;
import com.nutriflow.nutriflow_backend.model.Usuario;

@Repository
public interface PlanAlimenticioRepository extends JpaRepository<PlanAlimenticio, Long> {

    // Buscar planes alimenticios por objetivo
    List<PlanAlimenticio> findByObjetivo(String objetivo);

    // Buscar planes creados por un usuario
    List<PlanAlimenticio> findByUsuario(Usuario usuario);

    // Buscar planes por estado
    List<PlanAlimenticio> findByEstado(String estado);

    // Buscar planes por título
    List<PlanAlimenticio> findByTituloContainingIgnoreCase(String titulo);

}
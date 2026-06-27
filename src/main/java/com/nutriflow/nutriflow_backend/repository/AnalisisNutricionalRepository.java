package com.nutriflow.nutriflow_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutriflow.nutriflow_backend.model.AnalisisNutricional;
import com.nutriflow.nutriflow_backend.model.Usuario;

@Repository
public interface AnalisisNutricionalRepository extends JpaRepository<AnalisisNutricional, Long> {

    // Buscar análisis realizados por un usuario
    List<AnalisisNutricional> findByUsuario(Usuario usuario);

    // Buscar análisis por estado de revisión
    List<AnalisisNutricional> findByEstadoRevision(String estadoRevision);

    // Buscar análisis por tipo de comida
    List<AnalisisNutricional> findByTipoComidaContainingIgnoreCase(String tipoComida);

}
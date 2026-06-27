package com.nutriflow.nutriflow_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutriflow.nutriflow_backend.model.Alimento;

@Repository
public interface AlimentoRepository extends JpaRepository<Alimento, Long> {

    // Buscar alimentos por nombre
    List<Alimento> findByNombreContainingIgnoreCase(String nombre);

}
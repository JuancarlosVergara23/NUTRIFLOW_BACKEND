package com.nutriflow.nutriflow_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutriflow.nutriflow_backend.model.DetalleRegistro;
import com.nutriflow.nutriflow_backend.model.RegistroDiario;

@Repository
public interface DetalleRegistroRepository extends JpaRepository<DetalleRegistro, Long> {

    // Buscar detalles pertenecientes a un registro diario
    List<DetalleRegistro> findByRegistroDiario(RegistroDiario registroDiario);

}
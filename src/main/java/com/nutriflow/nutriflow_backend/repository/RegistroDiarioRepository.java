package com.nutriflow.nutriflow_backend.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutriflow.nutriflow_backend.model.RegistroDiario;
import com.nutriflow.nutriflow_backend.model.Usuario;

@Repository
public interface RegistroDiarioRepository extends JpaRepository<RegistroDiario, Long> {

    // Buscar registros diarios de un usuario
    List<RegistroDiario> findByUsuario(Usuario usuario);

    // Buscar registros diarios por fecha
    List<RegistroDiario> findByFecha(LocalDate fecha);

    // Buscar registros de un usuario en una fecha específica
    List<RegistroDiario> findByUsuarioAndFecha(Usuario usuario, LocalDate fecha);

}
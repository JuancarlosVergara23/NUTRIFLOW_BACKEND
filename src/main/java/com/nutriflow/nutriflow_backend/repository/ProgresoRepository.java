package com.nutriflow.nutriflow_backend.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutriflow.nutriflow_backend.model.Progreso;
import com.nutriflow.nutriflow_backend.model.Usuario;

@Repository
public interface ProgresoRepository extends JpaRepository<Progreso, Long> {

    // Buscar registros de progreso de un usuario
    List<Progreso> findByUsuario(Usuario usuario);

    // Buscar progreso por fecha
    List<Progreso> findByFecha(LocalDate fecha);

    // Buscar progreso de un usuario en una fecha específica
    List<Progreso> findByUsuarioAndFecha(Usuario usuario, LocalDate fecha);

}
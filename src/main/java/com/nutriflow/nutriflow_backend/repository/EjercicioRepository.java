package com.nutriflow.nutriflow_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutriflow.nutriflow_backend.model.Ejercicio;
import com.nutriflow.nutriflow_backend.model.Rutina;

@Repository
public interface EjercicioRepository extends JpaRepository<Ejercicio, Long> {

    // Buscar ejercicios pertenecientes a una rutina
    List<Ejercicio> findByRutina(Rutina rutina);

    // Buscar ejercicios por nombre
    List<Ejercicio> findByNombreContainingIgnoreCase(String nombre);

}
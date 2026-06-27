package com.nutriflow.nutriflow_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutriflow.nutriflow_backend.model.Rutina;
import com.nutriflow.nutriflow_backend.model.Usuario;

@Repository
public interface RutinaRepository extends JpaRepository<Rutina, Long> {

    // Buscar rutinas por categoría
    List<Rutina> findByCategoria(String categoria);

    // Buscar rutinas creadas por un usuario
    List<Rutina> findByUsuario(Usuario usuario);

    // Buscar rutinas por estado
    List<Rutina> findByEstado(String estado);

    // Buscar rutinas por título
    List<Rutina> findByTituloContainingIgnoreCase(String titulo);

    // Buscar rutinas por usuario y estado
    List<Rutina> findByUsuarioIdUsuarioAndEstado(Long usuarioId, String estado);

    // Buscar todas las rutinas del usuario (sin filtrar por estado)
    List<Rutina> findByUsuarioIdUsuario(Long usuarioId);

    // Buscar rutinas públicas excluyendo las del usuario actual
    List<Rutina> findByEstadoAndUsuarioIdUsuarioNot(String estado, Long usuarioId);
}
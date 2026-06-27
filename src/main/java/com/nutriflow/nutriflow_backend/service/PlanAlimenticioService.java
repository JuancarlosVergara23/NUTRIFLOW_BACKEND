// PlanAlimenticioService.java

package com.nutriflow.nutriflow_backend.service;

import java.util.List;

import com.nutriflow.nutriflow_backend.dto.PlanAlimenticioDTO;

public interface PlanAlimenticioService {

    // Obtener todos los planes alimenticios
    List<PlanAlimenticioDTO> listarPlanes();

    // Buscar plan por ID
    PlanAlimenticioDTO buscarPorId(Long id);

    // Buscar planes por objetivo
    List<PlanAlimenticioDTO> buscarPorObjetivo(String objetivo);

    // Buscar planes por estado
    List<PlanAlimenticioDTO> buscarPorEstado(String estado);

    // Buscar planes por título
    List<PlanAlimenticioDTO> buscarPorTitulo(String titulo);

    // Registrar nuevo plan alimenticio
    PlanAlimenticioDTO registrarPlan(PlanAlimenticioDTO planDTO);

    // Actualizar plan alimenticio
    PlanAlimenticioDTO actualizarPlan(Long id, PlanAlimenticioDTO planDTO);

    // Eliminar plan alimenticio
    void eliminarPlan(Long id);
}
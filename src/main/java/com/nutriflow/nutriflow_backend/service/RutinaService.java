// RutinaService.java

package com.nutriflow.nutriflow_backend.service;

import java.util.List;

import com.nutriflow.nutriflow_backend.dto.RutinaDTO;

public interface RutinaService {

    // Obtener todas las rutinas
    List<RutinaDTO> listarRutinas();

    // Buscar rutina por ID
    RutinaDTO buscarPorId(Long id);

    // Buscar rutinas por categoría
    List<RutinaDTO> buscarPorCategoria(String categoria);

    // Buscar rutinas por estado
    List<RutinaDTO> buscarPorEstado(String estado);

    // Buscar rutinas por título
    List<RutinaDTO> buscarPorTitulo(String titulo);

    // Obtener mis rutinas (del usuario autenticado)
    List<RutinaDTO> obtenerMisRutinas(Long userId);

    // Obtener rutinas públicas de otros usuarios
    List<RutinaDTO> obtenerRutinasPublicas(Long userId);

    // Registrar nueva rutina
    RutinaDTO registrarRutina(RutinaDTO rutinaDTO, Long userId);

    // Actualizar rutina
    RutinaDTO actualizarRutina(Long id, RutinaDTO rutinaDTO);

    // Eliminar rutina
    void eliminarRutina(Long id);
}

package com.nutriflow.nutriflow_backend.service;

import java.util.List;

import com.nutriflow.nutriflow_backend.dto.PlanAlimenticioDTO;
import com.nutriflow.nutriflow_backend.dto.RutinaDTO;

public interface FavoritoService {

    // =========================
    // FAVORITOS DE RUTINAS
    // =========================

    // Obtener rutinas favoritas de un usuario
    List<RutinaDTO> listarRutinasFavoritas(Long idUsuario);

    // Guardar rutina favorita
    void guardarRutinaFavorita(Long idUsuario, Long idRutina);

    // Eliminar rutina favorita
    void eliminarRutinaFavorita(Long idFavorito);

    // =========================
    // FAVORITOS DE PLANES
    // =========================

    // Obtener planes favoritos de un usuario
    List<PlanAlimenticioDTO> listarPlanesFavoritos(Long idUsuario);

    // Guardar plan favorito
    void guardarPlanFavorito(Long idUsuario, Long idPlan);

    // Eliminar plan favorito
    void eliminarPlanFavorito(Long idFavorito);
}
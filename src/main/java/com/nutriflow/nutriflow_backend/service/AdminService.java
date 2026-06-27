// AdminService.java

package com.nutriflow.nutriflow_backend.service;

import java.util.List;

import com.nutriflow.nutriflow_backend.dto.AnalisisNutricionalDTO;
import com.nutriflow.nutriflow_backend.dto.PersonaDTO;
import com.nutriflow.nutriflow_backend.dto.PlanAlimenticioDTO;
import com.nutriflow.nutriflow_backend.dto.RutinaDTO;

public interface AdminService {

    // =========================
    // GESTIÓN DE USUARIOS
    // =========================

    // Obtener todos los usuarios/personas
    List<PersonaDTO> listarUsuarios();

    // Cambiar estado de usuario
    PersonaDTO actualizarEstadoUsuario(Long idPersona,
                                       String nuevoEstado);

    // Eliminar usuario
    void eliminarUsuario(Long idPersona);

    // =========================
    // GESTIÓN DE RUTINAS
    // =========================

    // Obtener rutinas pendientes
    List<RutinaDTO> listarRutinasPendientes();

    // Aprobar rutina
    RutinaDTO aprobarRutina(Long idRutina);

    // Rechazar rutina
    RutinaDTO rechazarRutina(Long idRutina);

    // =========================
    // GESTIÓN DE PLANES
    // =========================

    // Obtener planes pendientes
    List<PlanAlimenticioDTO> listarPlanesPendientes();

    // Aprobar plan
    PlanAlimenticioDTO aprobarPlan(Long idPlan);

    // Rechazar plan
    PlanAlimenticioDTO rechazarPlan(Long idPlan);

    // =========================
    // GESTIÓN IA
    // =========================

    // Obtener análisis pendientes
    List<AnalisisNutricionalDTO> listarAnalisisPendientes();

    // Revisar análisis IA
    AnalisisNutricionalDTO revisarAnalisis(Long idAnalisis,
                                           String estadoRevision);
}
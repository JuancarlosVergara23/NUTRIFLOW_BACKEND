
package com.nutriflow.nutriflow_backend.service;

import java.util.List;

import com.nutriflow.nutriflow_backend.dto.AnalisisNutricionalDTO;

public interface AnalisisNutricionalService {

    // Obtener todos los análisis nutricionales
    List<AnalisisNutricionalDTO> listarAnalisis();

    // Buscar análisis por ID
    AnalisisNutricionalDTO buscarPorId(Long id);

    // Buscar análisis por estado de revisión
    List<AnalisisNutricionalDTO> buscarPorEstadoRevision(String estadoRevision);

    // Buscar análisis por tipo de comida
    List<AnalisisNutricionalDTO> buscarPorTipoComida(String tipoComida);

    // Registrar análisis nutricional
    AnalisisNutricionalDTO registrarAnalisis(AnalisisNutricionalDTO analisisDTO);

    // Actualizar análisis nutricional
    AnalisisNutricionalDTO actualizarAnalisis(Long id,
                                              AnalisisNutricionalDTO analisisDTO);

    // Eliminar análisis nutricional
    void eliminarAnalisis(Long id);
}
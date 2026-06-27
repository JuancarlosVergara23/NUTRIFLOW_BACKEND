// RegistroDiarioService.java

package com.nutriflow.nutriflow_backend.service;

import java.time.LocalDate;
import java.util.List;

import com.nutriflow.nutriflow_backend.dto.RegistroDiarioDTO;

public interface RegistroDiarioService {

    // Obtener todos los registros diarios
    List<RegistroDiarioDTO> listarRegistros();

    // Buscar registro por ID
    RegistroDiarioDTO buscarPorId(Long id);

    // Buscar registros por fecha
    List<RegistroDiarioDTO> buscarPorFecha(LocalDate fecha);

    // Registrar consumo diario
    RegistroDiarioDTO registrarRegistro(RegistroDiarioDTO registroDTO);

    // Actualizar registro diario
    RegistroDiarioDTO actualizarRegistro(Long id,
                                         RegistroDiarioDTO registroDTO);

    // Eliminar registro diario
    void eliminarRegistro(Long id);
}
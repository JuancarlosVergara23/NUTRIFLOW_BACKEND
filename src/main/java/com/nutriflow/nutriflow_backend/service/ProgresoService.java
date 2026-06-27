

package com.nutriflow.nutriflow_backend.service;

import java.time.LocalDate;
import java.util.List;

import com.nutriflow.nutriflow_backend.dto.ProgresoDTO;

public interface ProgresoService {

    // Obtener todos los registros de progreso
    List<ProgresoDTO> listarProgresos();

    // Buscar progreso por ID
    ProgresoDTO buscarPorId(Long id);

    // Buscar progresos por fecha
    List<ProgresoDTO> buscarPorFecha(LocalDate fecha);

    // Registrar progreso
    ProgresoDTO registrarProgreso(ProgresoDTO progresoDTO);

    // Actualizar progreso
    ProgresoDTO actualizarProgreso(Long id,
                                   ProgresoDTO progresoDTO);

    // Eliminar progreso
    void eliminarProgreso(Long id);
}
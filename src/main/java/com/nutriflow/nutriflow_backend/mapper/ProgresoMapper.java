// ProgresoMapper.java

package com.nutriflow.nutriflow_backend.mapper;

import org.springframework.stereotype.Component;

import com.nutriflow.nutriflow_backend.dto.ProgresoDTO;
import com.nutriflow.nutriflow_backend.model.Progreso;
import com.nutriflow.nutriflow_backend.model.Usuario;

@Component
public class ProgresoMapper {

    // Convertir Entity -> DTO
    public ProgresoDTO toDTO(Progreso progreso) {

        if (progreso == null) {
            return null;
        }

        ProgresoDTO dto = new ProgresoDTO();

        dto.setIdProgreso(progreso.getIdProgreso());
        dto.setFecha(progreso.getFecha());
        dto.setPesoActual(progreso.getPesoActual());
        dto.setCaloriasDia(progreso.getCaloriasDia());
        dto.setMeta(progreso.getMeta());

        // Usuario propietario
        if (progreso.getUsuario() != null) {
            dto.setIdUsuario(progreso.getUsuario().getIdUsuario());
        }

        return dto;
    }

    // Convertir DTO -> Entity
    public Progreso toEntity(ProgresoDTO dto) {

        if (dto == null) {
            return null;
        }

        Progreso progreso = new Progreso();

        progreso.setIdProgreso(dto.getIdProgreso());
        progreso.setFecha(dto.getFecha());
        progreso.setPesoActual(dto.getPesoActual());
        progreso.setCaloriasDia(dto.getCaloriasDia());
        progreso.setMeta(dto.getMeta());

        // Usuario
        if (dto.getIdUsuario() != null) {

            Usuario usuario = new Usuario();
            usuario.setIdUsuario(dto.getIdUsuario());

            progreso.setUsuario(usuario);
        }

        return progreso;
    }
}
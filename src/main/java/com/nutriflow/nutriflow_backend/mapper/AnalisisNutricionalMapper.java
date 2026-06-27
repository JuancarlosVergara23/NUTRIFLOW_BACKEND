
package com.nutriflow.nutriflow_backend.mapper;

import org.springframework.stereotype.Component;

import com.nutriflow.nutriflow_backend.dto.AnalisisNutricionalDTO;
import com.nutriflow.nutriflow_backend.model.AnalisisNutricional;
import com.nutriflow.nutriflow_backend.model.Usuario;

@Component
public class AnalisisNutricionalMapper {

    // Convertir Entity -> DTO
    public AnalisisNutricionalDTO toDTO(AnalisisNutricional analisis) {

        if (analisis == null) {
            return null;
        }

        AnalisisNutricionalDTO dto = new AnalisisNutricionalDTO();

        dto.setIdAnalisis(analisis.getIdAnalisis());
        dto.setImagenUrl(analisis.getImagenUrl());
        dto.setTipoComida(analisis.getTipoComida());
        dto.setCaloriasEstimadas(analisis.getCaloriasEstimadas());
        dto.setProteinas(analisis.getProteinas());
        dto.setCarbohidratos(analisis.getCarbohidratos());
        dto.setGrasas(analisis.getGrasas());
        dto.setFechaAnalisis(analisis.getFechaAnalisis());
        dto.setEstadoRevision(analisis.getEstadoRevision());

        // Usuario propietario
        if (analisis.getUsuario() != null) {
            dto.setIdUsuario(analisis.getUsuario().getIdUsuario());
        }

        return dto;
    }

    // Convertir DTO -> Entity
    public AnalisisNutricional toEntity(AnalisisNutricionalDTO dto) {

        if (dto == null) {
            return null;
        }

        AnalisisNutricional analisis = new AnalisisNutricional();

        analisis.setIdAnalisis(dto.getIdAnalisis());
        analisis.setImagenUrl(dto.getImagenUrl());
        analisis.setTipoComida(dto.getTipoComida());
        analisis.setCaloriasEstimadas(dto.getCaloriasEstimadas());
        analisis.setProteinas(dto.getProteinas());
        analisis.setCarbohidratos(dto.getCarbohidratos());
        analisis.setGrasas(dto.getGrasas());
        analisis.setFechaAnalisis(dto.getFechaAnalisis());
        analisis.setEstadoRevision(dto.getEstadoRevision());

        // Usuario
        if (dto.getIdUsuario() != null) {

            Usuario usuario = new Usuario();
            usuario.setIdUsuario(dto.getIdUsuario());

            analisis.setUsuario(usuario);
        }

        return analisis;
    }
}
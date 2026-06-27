// RegistroDiarioMapper.java

package com.nutriflow.nutriflow_backend.mapper;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.nutriflow.nutriflow_backend.dto.DetalleRegistroDTO;
import com.nutriflow.nutriflow_backend.dto.RegistroDiarioDTO;
import com.nutriflow.nutriflow_backend.model.Alimento;
import com.nutriflow.nutriflow_backend.model.DetalleRegistro;
import com.nutriflow.nutriflow_backend.model.RegistroDiario;
import com.nutriflow.nutriflow_backend.model.Usuario;

@Component
public class RegistroDiarioMapper {

    // Convertir Entity -> DTO
    public RegistroDiarioDTO toDTO(RegistroDiario registro) {

        if (registro == null) {
            return null;
        }

        RegistroDiarioDTO dto = new RegistroDiarioDTO();

        dto.setIdRegistro(registro.getIdRegistro());
        dto.setFecha(registro.getFecha());
        dto.setTotalCalorias(registro.getTotalCalorias());

        // Usuario propietario
        if (registro.getUsuario() != null) {
            dto.setIdUsuario(registro.getUsuario().getIdUsuario());
        }

        // Detalles del registro
        if (registro.getDetallesRegistro() != null) {

            dto.setDetallesRegistro(
                    registro.getDetallesRegistro()
                            .stream()
                            .map(this::toDetalleRegistroDTO)
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }

    // Convertir DTO -> Entity
    public RegistroDiario toEntity(RegistroDiarioDTO dto) {

        if (dto == null) {
            return null;
        }

        RegistroDiario registro = new RegistroDiario();

        registro.setIdRegistro(dto.getIdRegistro());
        registro.setFecha(dto.getFecha());
        registro.setTotalCalorias(dto.getTotalCalorias());

        // Usuario
        if (dto.getIdUsuario() != null) {

            Usuario usuario = new Usuario();
            usuario.setIdUsuario(dto.getIdUsuario());

            registro.setUsuario(usuario);
        }

        // Detalles del registro
        if (dto.getDetallesRegistro() != null) {

            registro.setDetallesRegistro(
                    dto.getDetallesRegistro()
                            .stream()
                            .map(this::toDetalleRegistroEntity)
                            .collect(Collectors.toList())
            );
        }

        return registro;
    }

    // =========================
    // MÉTODOS AUXILIARES
    // =========================

    private DetalleRegistroDTO toDetalleRegistroDTO(DetalleRegistro detalle) {

        DetalleRegistroDTO dto = new DetalleRegistroDTO();

        dto.setIdDetalle(detalle.getIdDetalle());
        dto.setCantidad(detalle.getCantidad());
        dto.setCalorias(detalle.getCalorias());

        if (detalle.getAlimento() != null) {

            dto.setIdAlimento(detalle.getAlimento().getIdAlimento());
            dto.setNombreAlimento(detalle.getAlimento().getNombre());
        }

        return dto;
    }

    private DetalleRegistro toDetalleRegistroEntity(DetalleRegistroDTO dto) {

        DetalleRegistro detalle = new DetalleRegistro();

        detalle.setIdDetalle(dto.getIdDetalle());
        detalle.setCantidad(dto.getCantidad());
        detalle.setCalorias(dto.getCalorias());

        if (dto.getIdAlimento() != null) {

            Alimento alimento = new Alimento();
            alimento.setIdAlimento(dto.getIdAlimento());

            detalle.setAlimento(alimento);
        }

        return detalle;
    }
}
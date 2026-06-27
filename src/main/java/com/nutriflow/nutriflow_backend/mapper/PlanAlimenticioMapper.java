

package com.nutriflow.nutriflow_backend.mapper;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.nutriflow.nutriflow_backend.dto.DetallePlanDTO;
import com.nutriflow.nutriflow_backend.dto.PlanAlimenticioDTO;
import com.nutriflow.nutriflow_backend.model.Alimento;
import com.nutriflow.nutriflow_backend.model.DetallePlan;
import com.nutriflow.nutriflow_backend.model.PlanAlimenticio;
import com.nutriflow.nutriflow_backend.model.Usuario;

@Component
public class PlanAlimenticioMapper {

    // Convertir Entity -> DTO
    public PlanAlimenticioDTO toDTO(PlanAlimenticio plan) {

        if (plan == null) {
            return null;
        }

        PlanAlimenticioDTO dto = new PlanAlimenticioDTO();

        dto.setIdPlan(plan.getIdPlan());
        dto.setTitulo(plan.getTitulo());
        dto.setDescripcion(plan.getDescripcion());
        dto.setObjetivo(plan.getObjetivo());
        dto.setEstado(plan.getEstado());
        dto.setFechaPublicacion(plan.getFechaPublicacion());

        // Usuario creador
        if (plan.getUsuario() != null) {
            dto.setIdUsuario(plan.getUsuario().getIdUsuario());
        }

        // Detalles del plan
        if (plan.getDetallesPlan() != null) {

            dto.setDetallesPlan(
                    plan.getDetallesPlan()
                            .stream()
                            .map(this::toDetallePlanDTO)
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }

    // Convertir DTO -> Entity
    public PlanAlimenticio toEntity(PlanAlimenticioDTO dto) {

        if (dto == null) {
            return null;
        }

        PlanAlimenticio plan = new PlanAlimenticio();

        plan.setIdPlan(dto.getIdPlan());
        plan.setTitulo(dto.getTitulo());
        plan.setDescripcion(dto.getDescripcion());
        plan.setObjetivo(dto.getObjetivo());
        plan.setEstado(dto.getEstado());
        plan.setFechaPublicacion(dto.getFechaPublicacion());

        // Usuario
        if (dto.getIdUsuario() != null) {

            Usuario usuario = new Usuario();
            usuario.setIdUsuario(dto.getIdUsuario());

            plan.setUsuario(usuario);
        }

        // Detalles del plan
        if (dto.getDetallesPlan() != null) {

            plan.setDetallesPlan(
                    dto.getDetallesPlan()
                            .stream()
                            .map(this::toDetallePlanEntity)
                            .collect(Collectors.toList())
            );
        }

        return plan;
    }

    // =========================
    // MÉTODOS AUXILIARES
    // =========================

    private DetallePlanDTO toDetallePlanDTO(DetallePlan detalle) {

        DetallePlanDTO dto = new DetallePlanDTO();

        dto.setIdDetalle(detalle.getIdDetalle());
        dto.setCantidad(detalle.getCantidad());
        dto.setHorario(detalle.getHorario());

        if (detalle.getAlimento() != null) {

            dto.setIdAlimento(detalle.getAlimento().getIdAlimento());
            dto.setNombreAlimento(detalle.getAlimento().getNombre());
        }

        return dto;
    }

    private DetallePlan toDetallePlanEntity(DetallePlanDTO dto) {

        DetallePlan detalle = new DetallePlan();

        detalle.setIdDetalle(dto.getIdDetalle());
        detalle.setCantidad(dto.getCantidad());
        detalle.setHorario(dto.getHorario());

        if (dto.getIdAlimento() != null) {

            Alimento alimento = new Alimento();
            alimento.setIdAlimento(dto.getIdAlimento());

            detalle.setAlimento(alimento);
        }

        return detalle;
    }
}
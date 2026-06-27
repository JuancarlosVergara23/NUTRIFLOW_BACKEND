

package com.nutriflow.nutriflow_backend.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlanAlimenticioDTO {

    private Long idPlan;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 100, message = "El título no puede superar los 100 caracteres")
    private String titulo;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    @NotBlank(message = "El objetivo es obligatorio")
    private String objetivo;

    @NotBlank(message = "El estado es obligatorio")
    private String estado;

    private LocalDate fechaPublicacion;

    // Usuario creador del plan
    private Long idUsuario;

    // Lista de alimentos/detalles del plan
    private List<DetallePlanDTO> detallesPlan;
}
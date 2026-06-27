
package com.nutriflow.nutriflow_backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetallePlanDTO {

    private Long idDetalle;

    @Positive(message = "La cantidad debe ser positiva")
    private Double cantidad;

    @NotBlank(message = "El horario es obligatorio")
    private String horario;

    // Información del alimento asociado
    private Long idAlimento;

    private String nombreAlimento;
}
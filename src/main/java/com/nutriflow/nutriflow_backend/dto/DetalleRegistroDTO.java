
package com.nutriflow.nutriflow_backend.dto;

import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetalleRegistroDTO {

    private Long idDetalle;

    @Positive(message = "La cantidad debe ser positiva")
    private Double cantidad;

    @Positive(message = "Las calorías deben ser positivas")
    private Double calorias;

    // Información del alimento consumido
    private Long idAlimento;

    private String nombreAlimento;
}
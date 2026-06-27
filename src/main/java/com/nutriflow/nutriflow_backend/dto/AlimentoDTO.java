
package com.nutriflow.nutriflow_backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlimentoDTO {

    private Long idAlimento;

    @NotBlank(message = "El nombre del alimento es obligatorio")
    private String nombre;

    @Positive(message = "Las calorías deben ser positivas")
    private Double calorias;

    @Positive(message = "Las proteínas deben ser positivas")
    private Double proteinas;

    @Positive(message = "Los carbohidratos deben ser positivos")
    private Double carbohidratos;

    @Positive(message = "Las grasas deben ser positivas")
    private Double grasas;

    @NotBlank(message = "La porción es obligatoria")
    private String porcion;
}
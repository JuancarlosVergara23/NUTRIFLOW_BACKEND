
package com.nutriflow.nutriflow_backend.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnalisisNutricionalDTO {

    private Long idAnalisis;

    @NotBlank(message = "La URL de la imagen es obligatoria")
    private String imagenUrl;

    @NotBlank(message = "El tipo de comida es obligatorio")
    private String tipoComida;

    @Positive(message = "Las calorías estimadas deben ser positivas")
    private Double caloriasEstimadas;

    @Positive(message = "Las proteínas deben ser positivas")
    private Double proteinas;

    @Positive(message = "Los carbohidratos deben ser positivos")
    private Double carbohidratos;

    @Positive(message = "Las grasas deben ser positivas")
    private Double grasas;

    private LocalDate fechaAnalisis;

    @NotBlank(message = "El estado de revisión es obligatorio")
    private String estadoRevision;

    // Usuario propietario del análisis
    private Long idUsuario;
}
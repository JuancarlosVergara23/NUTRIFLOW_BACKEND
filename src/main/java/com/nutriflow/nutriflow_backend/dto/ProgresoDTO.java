// ProgresoDTO.java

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
public class ProgresoDTO {

    private Long idProgreso;

    private LocalDate fecha;

    @Positive(message = "El peso actual debe ser positivo")
    private Double pesoActual;

    @Positive(message = "Las calorías del día deben ser positivas")
    private Double caloriasDia;

    @NotBlank(message = "La meta es obligatoria")
    private String meta;

    // Usuario propietario del progreso
    private Long idUsuario;
}
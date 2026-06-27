
package com.nutriflow.nutriflow_backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EjercicioDTO {

    private Long idEjercicio;

    @NotBlank(message = "El nombre del ejercicio es obligatorio")
    private String nombre;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    @Min(value = 1, message = "Las series deben ser mínimo 1")
    private Integer series;

    @Min(value = 1, message = "Las repeticiones deben ser mínimo 1")
    private Integer repeticiones;

    @Positive(message = "La duración debe ser positiva")
    private Double duracion;
}
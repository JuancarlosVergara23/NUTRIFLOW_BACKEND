
package com.nutriflow.nutriflow_backend.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistroDiarioDTO {

    private Long idRegistro;

    private LocalDate fecha;

    @Positive(message = "El total de calorías debe ser positivo")
    private Double totalCalorias;

    // Usuario propietario del registro
    private Long idUsuario;

    // Lista de alimentos consumidos
    private List<DetalleRegistroDTO> detallesRegistro;
}
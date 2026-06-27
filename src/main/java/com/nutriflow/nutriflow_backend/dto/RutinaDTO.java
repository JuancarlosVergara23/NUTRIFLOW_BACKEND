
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
public class RutinaDTO {

    private Long idRutina;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 100, message = "El título no puede superar los 100 caracteres")
    private String titulo;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    @NotBlank(message = "La categoría es obligatoria")
    private String categoria;

    // Estado asignado automáticamente por el backend (PENDIENTE por defecto)
    private String estado;

    private LocalDate fechaPublicacion;

    // Nombre del usuario creador
    private Long idUsuario;

    // Lista de ejercicios asociados
    private List<EjercicioDTO> ejercicios;
}
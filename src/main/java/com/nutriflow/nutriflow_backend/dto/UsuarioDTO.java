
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
public class UsuarioDTO {

    private Long idUsuario;

    @Positive(message = "El peso debe ser positivo")
    private Double peso;

    @Positive(message = "La altura debe ser positiva")
    private Double altura;

    @NotBlank(message = "El objetivo fitness es obligatorio")
    private String objetivoFitness;

    private LocalDate fechaRegistro;

    @NotBlank(message = "El estado es obligatorio")
    private String estado;

    // Relación con Persona
    private Long idPersona;

    private String nombre;

    private String correo;

    private String telefono;

    // Tipo de usuario (ADMIN / USUARIO)
    private String tipo;
}
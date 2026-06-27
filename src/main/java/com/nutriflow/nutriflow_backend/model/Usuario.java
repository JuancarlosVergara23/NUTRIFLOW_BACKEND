package com.nutriflow.nutriflow_backend.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;

    @Positive(message = "El peso debe ser un valor positivo")
    @Column(name = "peso")
    private Double peso;

    @Positive(message = "La altura debe ser un valor positivo")
    @Column(name = "altura")
    private Double altura;

    @NotBlank(message = "El objetivo fitness es obligatorio")
    @Column(name = "objetivo_fitness", nullable = false, length = 100)
    private String objetivoFitness;

    @Column(name = "fecha_registro", nullable = false)
    private LocalDate fechaRegistro;

    @NotBlank(message = "El estado es obligatorio")
    @Column(name = "estado", nullable = false, length = 20)
    private String estado;

    // Relación uno a uno con Persona
    @OneToOne
    @JoinColumn(name = "id_persona", nullable = false, unique = true)
    private Persona persona;
}
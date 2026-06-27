package com.nutriflow.nutriflow_backend.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Progreso")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Progreso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_progreso")
    private Long idProgreso;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @Positive(message = "El peso actual debe ser positivo")
    @Column(name = "peso_actual", nullable = false)
    private Double pesoActual;

    @Positive(message = "Las calorías del día deben ser positivas")
    @Column(name = "calorias_dia", nullable = false)
    private Double caloriasDia;

    @NotBlank(message = "La meta es obligatoria")
    @Column(name = "meta", nullable = false, length = 100)
    private String meta;

    // Relación muchos a uno con Usuario
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;
}
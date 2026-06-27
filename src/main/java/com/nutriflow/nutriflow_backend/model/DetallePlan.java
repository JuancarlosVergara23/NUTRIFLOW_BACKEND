package com.nutriflow.nutriflow_backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "DetallePlan")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetallePlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle")
    private Long idDetalle;

    @Positive(message = "La cantidad debe ser positiva")
    @Column(name = "cantidad", nullable = false)
    private Double cantidad;

    @NotNull(message = "El horario es obligatorio")
    @Column(name = "horario", nullable = false, length = 50)
    private String horario;

    // Relación muchos a uno con PlanAlimenticio
    @ManyToOne
    @JoinColumn(name = "id_plan", nullable = false)
    private PlanAlimenticio planAlimenticio;

    // Relación muchos a uno con Alimento
    @ManyToOne
    @JoinColumn(name = "id_alimento", nullable = false)
    private Alimento alimento;
}
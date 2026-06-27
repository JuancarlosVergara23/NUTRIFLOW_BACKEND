package com.nutriflow.nutriflow_backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Ejercicio")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ejercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ejercicio")
    private Long idEjercicio;

    @NotBlank(message = "El nombre del ejercicio es obligatorio")
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "La descripción es obligatoria")
    @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @Min(value = 1, message = "Las series deben ser mínimo 1")
    @Column(name = "series", nullable = false)
    private Integer series;

    @Min(value = 1, message = "Las repeticiones deben ser mínimo 1")
    @Column(name = "repeticiones", nullable = false)
    private Integer repeticiones;

    @Positive(message = "La duración debe ser positiva")
    @Column(name = "duracion", nullable = false)
    private Double duracion;

    // Relación muchos a uno con Rutina
    @ManyToOne
    @JoinColumn(name = "id_rutina", nullable = false)
    private Rutina rutina;
}
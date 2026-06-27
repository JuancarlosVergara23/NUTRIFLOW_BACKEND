package com.nutriflow.nutriflow_backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Alimento")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Alimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_alimento")
    private Long idAlimento;

    @NotBlank(message = "El nombre del alimento es obligatorio")
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Positive(message = "Las calorías deben ser positivas")
    @Column(name = "calorias", nullable = false)
    private Double calorias;

    @Positive(message = "Las proteínas deben ser positivas")
    @Column(name = "proteinas", nullable = false)
    private Double proteinas;

    @Positive(message = "Los carbohidratos deben ser positivos")
    @Column(name = "carbohidratos", nullable = false)
    private Double carbohidratos;

    @Positive(message = "Las grasas deben ser positivas")
    @Column(name = "grasas", nullable = false)
    private Double grasas;

    @NotBlank(message = "La porción es obligatoria")
    @Column(name = "porcion", nullable = false, length = 50)
    private String porcion;
}
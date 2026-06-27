package com.nutriflow.nutriflow_backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "DetalleRegistro")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetalleRegistro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle")
    private Long idDetalle;

    @Positive(message = "La cantidad debe ser positiva")
    @Column(name = "cantidad", nullable = false)
    private Double cantidad;

    @Positive(message = "Las calorías deben ser positivas")
    @Column(name = "calorias", nullable = false)
    private Double calorias;

    // Relación muchos a uno con RegistroDiario
    @ManyToOne
    @JoinColumn(name = "id_registro", nullable = false)
    private RegistroDiario registroDiario;

    // Relación muchos a uno con Alimento
    @ManyToOne
    @JoinColumn(name = "id_alimento", nullable = false)
    private Alimento alimento;
}
package com.nutriflow.nutriflow_backend.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "RegistroDiario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistroDiario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_registro")
    private Long idRegistro;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @Positive(message = "El total de calorías debe ser positivo")
    @Column(name = "total_calorias", nullable = false)
    private Double totalCalorias;

    // Relación muchos a uno con Usuario
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    // Relación uno a muchos con DetalleRegistro
    @OneToMany(mappedBy = "registroDiario",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<DetalleRegistro> detallesRegistro;
}
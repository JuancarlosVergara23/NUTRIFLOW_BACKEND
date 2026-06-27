package com.nutriflow.nutriflow_backend.model;

import java.time.LocalDate;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "FavoritoPlan")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FavoritoPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_favorito")
    private Long idFavorito;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    // Relación muchos a uno con Usuario
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    // Relación muchos a uno con PlanAlimenticio
    @ManyToOne
    @JoinColumn(name = "id_plan", nullable = false)
    private PlanAlimenticio planAlimenticio;
}
package com.nutriflow.nutriflow_backend.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PlanAlimenticio")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlanAlimenticio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_plan")
    private Long idPlan;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 100, message = "El título no puede superar los 100 caracteres")
    @Column(name = "titulo", nullable = false, length = 100)
    private String titulo;

    @NotBlank(message = "La descripción es obligatoria")
    @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @NotBlank(message = "El objetivo es obligatorio")
    @Column(name = "objetivo", nullable = false, length = 100)
    private String objetivo;

    @NotBlank(message = "El estado es obligatorio")
    @Column(name = "estado", nullable = false, length = 20)
    private String estado;

    @Column(name = "fecha_publicacion", nullable = false)
    private LocalDate fechaPublicacion;

    // Relación muchos a uno con Usuario
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    // Relación uno a muchos con DetallePlan
    @OneToMany(mappedBy = "planAlimenticio",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<DetallePlan> detallesPlan;
}
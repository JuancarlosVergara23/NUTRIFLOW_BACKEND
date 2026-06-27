package com.nutriflow.nutriflow_backend.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "AnalisisNutricional")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnalisisNutricional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_analisis")
    private Long idAnalisis;

    @NotBlank(message = "La URL de la imagen es obligatoria")
    @Column(name = "imagen_url", nullable = false)
    private String imagenUrl;

    @NotBlank(message = "El tipo de comida es obligatorio")
    @Column(name = "tipo_comida", nullable = false, length = 100)
    private String tipoComida;

    @Positive(message = "Las calorías estimadas deben ser positivas")
    @Column(name = "calorias_estimadas", nullable = false)
    private Double caloriasEstimadas;

    @Positive(message = "Las proteínas deben ser positivas")
    @Column(name = "proteinas", nullable = false)
    private Double proteinas;

    @Positive(message = "Los carbohidratos deben ser positivos")
    @Column(name = "carbohidratos", nullable = false)
    private Double carbohidratos;

    @Positive(message = "Las grasas deben ser positivas")
    @Column(name = "grasas", nullable = false)
    private Double grasas;

    @Column(name = "fecha_analisis", nullable = false)
    private LocalDate fechaAnalisis;

    @NotBlank(message = "El estado de revisión es obligatorio")
    @Column(name = "estado_revision", nullable = false, length = 30)
    private String estadoRevision;

    // Relación muchos a uno con Usuario
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;
}
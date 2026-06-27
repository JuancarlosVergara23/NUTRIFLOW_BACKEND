// PlanAlimenticioController.java

package com.nutriflow.nutriflow_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.nutriflow.nutriflow_backend.dto.PlanAlimenticioDTO;
import com.nutriflow.nutriflow_backend.service.PlanAlimenticioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/planes")
@Validated
public class PlanAlimenticioController {

    @Autowired
    private PlanAlimenticioService planAlimenticioService;

    // =========================
    // OBTENER TODOS LOS PLANES
    // =========================
    @GetMapping
    public ResponseEntity<List<PlanAlimenticioDTO>> listarPlanes() {

        List<PlanAlimenticioDTO> planes =
                planAlimenticioService.listarPlanes();

        return ResponseEntity.ok(planes);
    }

    // =========================
    // OBTENER PLAN POR ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<PlanAlimenticioDTO> buscarPorId(
            @PathVariable Long id) {

        PlanAlimenticioDTO plan =
                planAlimenticioService.buscarPorId(id);

        return ResponseEntity.ok(plan);
    }

    // =========================
    // BUSCAR PLANES POR OBJETIVO
    // =========================
    @GetMapping("/objetivo/{objetivo}")
    public ResponseEntity<List<PlanAlimenticioDTO>> buscarPorObjetivo(
            @PathVariable String objetivo) {

        List<PlanAlimenticioDTO> planes =
                planAlimenticioService.buscarPorObjetivo(objetivo);

        return ResponseEntity.ok(planes);
    }

    // =========================
    // BUSCAR PLANES POR ESTADO
    // =========================
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<PlanAlimenticioDTO>> buscarPorEstado(
            @PathVariable String estado) {

        List<PlanAlimenticioDTO> planes =
                planAlimenticioService.buscarPorEstado(estado);

        return ResponseEntity.ok(planes);
    }

    // =========================
    // BUSCAR PLANES POR TÍTULO
    // =========================
    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<List<PlanAlimenticioDTO>> buscarPorTitulo(
            @PathVariable String titulo) {

        List<PlanAlimenticioDTO> planes =
                planAlimenticioService.buscarPorTitulo(titulo);

        return ResponseEntity.ok(planes);
    }

    // =========================
    // REGISTRAR PLAN ALIMENTICIO
    // =========================
    @PostMapping
    public ResponseEntity<PlanAlimenticioDTO> registrarPlan(
            @Valid @RequestBody PlanAlimenticioDTO planDTO) {

        PlanAlimenticioDTO nuevoPlan =
                planAlimenticioService.registrarPlan(planDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(nuevoPlan);
    }

    // =========================
    // ACTUALIZAR PLAN ALIMENTICIO
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<PlanAlimenticioDTO> actualizarPlan(
            @PathVariable Long id,
            @Valid @RequestBody PlanAlimenticioDTO planDTO) {

        PlanAlimenticioDTO planActualizado =
                planAlimenticioService.actualizarPlan(id, planDTO);

        return ResponseEntity.ok(planActualizado);
    }

    // =========================
    // ELIMINAR PLAN ALIMENTICIO
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPlan(
            @PathVariable Long id) {

        planAlimenticioService.eliminarPlan(id);

        return ResponseEntity.noContent().build();
    }
}

package com.nutriflow.nutriflow_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.nutriflow.nutriflow_backend.dto.AnalisisNutricionalDTO;
import com.nutriflow.nutriflow_backend.service.AnalisisNutricionalService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/analisis")
@Validated
public class AnalisisNutricionalController {

    @Autowired
    private AnalisisNutricionalService analisisNutricionalService;

    // =========================
    // OBTENER TODOS LOS ANÁLISIS
    // =========================
    @GetMapping
    public ResponseEntity<List<AnalisisNutricionalDTO>> listarAnalisis() {

        List<AnalisisNutricionalDTO> analisis =
                analisisNutricionalService.listarAnalisis();

        return ResponseEntity.ok(analisis);
    }

    // =========================
    // OBTENER ANÁLISIS POR ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<AnalisisNutricionalDTO> buscarPorId(
            @PathVariable Long id) {

        AnalisisNutricionalDTO analisis =
                analisisNutricionalService.buscarPorId(id);

        return ResponseEntity.ok(analisis);
    }

    // =========================
    // BUSCAR ANÁLISIS POR ESTADO
    // =========================
    @GetMapping("/estado/{estadoRevision}")
    public ResponseEntity<List<AnalisisNutricionalDTO>>
    buscarPorEstadoRevision(
            @PathVariable String estadoRevision) {

        List<AnalisisNutricionalDTO> analisis =
                analisisNutricionalService
                        .buscarPorEstadoRevision(estadoRevision);

        return ResponseEntity.ok(analisis);
    }

    // =========================
    // BUSCAR ANÁLISIS POR TIPO DE COMIDA
    // =========================
    @GetMapping("/tipo/{tipoComida}")
    public ResponseEntity<List<AnalisisNutricionalDTO>>
    buscarPorTipoComida(
            @PathVariable String tipoComida) {

        List<AnalisisNutricionalDTO> analisis =
                analisisNutricionalService
                        .buscarPorTipoComida(tipoComida);

        return ResponseEntity.ok(analisis);
    }

    // =========================
    // REGISTRAR ANÁLISIS
    // =========================
    @PostMapping
    public ResponseEntity<AnalisisNutricionalDTO> registrarAnalisis(
            @Valid @RequestBody AnalisisNutricionalDTO analisisDTO) {

        AnalisisNutricionalDTO nuevoAnalisis =
                analisisNutricionalService
                        .registrarAnalisis(analisisDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(nuevoAnalisis);
    }

    // =========================
    // ACTUALIZAR ANÁLISIS
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<AnalisisNutricionalDTO> actualizarAnalisis(
            @PathVariable Long id,
            @Valid @RequestBody AnalisisNutricionalDTO analisisDTO) {

        AnalisisNutricionalDTO analisisActualizado =
                analisisNutricionalService
                        .actualizarAnalisis(id, analisisDTO);

        return ResponseEntity.ok(analisisActualizado);
    }

    // =========================
    // ELIMINAR ANÁLISIS
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAnalisis(
            @PathVariable Long id) {

        analisisNutricionalService.eliminarAnalisis(id);

        return ResponseEntity.noContent().build();
    }
}
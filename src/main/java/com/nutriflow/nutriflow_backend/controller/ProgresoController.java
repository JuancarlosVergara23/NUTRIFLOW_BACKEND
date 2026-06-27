
package com.nutriflow.nutriflow_backend.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.nutriflow.nutriflow_backend.dto.ProgresoDTO;
import com.nutriflow.nutriflow_backend.service.ProgresoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/progresos")
@Validated
public class ProgresoController {

    @Autowired
    private ProgresoService progresoService;

    // =========================
    // OBTENER TODOS LOS PROGRESOS
    // =========================
    @GetMapping
    public ResponseEntity<List<ProgresoDTO>> listarProgresos() {

        List<ProgresoDTO> progresos =
                progresoService.listarProgresos();

        return ResponseEntity.ok(progresos);
    }

    // =========================
    // OBTENER PROGRESO POR ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<ProgresoDTO> buscarPorId(
            @PathVariable Long id) {

        ProgresoDTO progreso =
                progresoService.buscarPorId(id);

        return ResponseEntity.ok(progreso);
    }

    // =========================
    // BUSCAR PROGRESOS POR FECHA
    // =========================
    @GetMapping("/fecha/{fecha}")
    public ResponseEntity<List<ProgresoDTO>> buscarPorFecha(
            @PathVariable
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fecha) {

        List<ProgresoDTO> progresos =
                progresoService.buscarPorFecha(fecha);

        return ResponseEntity.ok(progresos);
    }

    // =========================
    // REGISTRAR PROGRESO
    // =========================
    @PostMapping
    public ResponseEntity<ProgresoDTO> registrarProgreso(
            @Valid @RequestBody ProgresoDTO progresoDTO) {

        ProgresoDTO nuevoProgreso =
                progresoService.registrarProgreso(progresoDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(nuevoProgreso);
    }

    // =========================
    // ACTUALIZAR PROGRESO
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<ProgresoDTO> actualizarProgreso(
            @PathVariable Long id,
            @Valid @RequestBody ProgresoDTO progresoDTO) {

        ProgresoDTO progresoActualizado =
                progresoService.actualizarProgreso(id, progresoDTO);

        return ResponseEntity.ok(progresoActualizado);
    }

    // =========================
    // ELIMINAR PROGRESO
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProgreso(
            @PathVariable Long id) {

        progresoService.eliminarProgreso(id);

        return ResponseEntity.noContent().build();
    }
}
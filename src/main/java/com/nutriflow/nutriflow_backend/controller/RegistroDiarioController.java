// RegistroDiarioController.java

package com.nutriflow.nutriflow_backend.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.nutriflow.nutriflow_backend.dto.RegistroDiarioDTO;
import com.nutriflow.nutriflow_backend.service.RegistroDiarioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/registros")
@Validated
public class RegistroDiarioController {

    @Autowired
    private RegistroDiarioService registroDiarioService;

    // =========================
    // OBTENER TODOS LOS REGISTROS
    // =========================
    @GetMapping
    public ResponseEntity<List<RegistroDiarioDTO>> listarRegistros() {

        List<RegistroDiarioDTO> registros =
                registroDiarioService.listarRegistros();

        return ResponseEntity.ok(registros);
    }

    // =========================
    // OBTENER REGISTRO POR ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<RegistroDiarioDTO> buscarPorId(
            @PathVariable Long id) {

        RegistroDiarioDTO registro =
                registroDiarioService.buscarPorId(id);

        return ResponseEntity.ok(registro);
    }

    // =========================
    // BUSCAR REGISTROS POR FECHA
    // =========================
    @GetMapping("/fecha/{fecha}")
    public ResponseEntity<List<RegistroDiarioDTO>> buscarPorFecha(
            @PathVariable
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fecha) {

        List<RegistroDiarioDTO> registros =
                registroDiarioService.buscarPorFecha(fecha);

        return ResponseEntity.ok(registros);
    }

    // =========================
    // REGISTRAR CONSUMO DIARIO
    // =========================
    @PostMapping
    public ResponseEntity<RegistroDiarioDTO> registrarRegistro(
            @Valid @RequestBody RegistroDiarioDTO registroDTO) {

        RegistroDiarioDTO nuevoRegistro =
                registroDiarioService.registrarRegistro(registroDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(nuevoRegistro);
    }

    // =========================
    // ACTUALIZAR REGISTRO DIARIO
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<RegistroDiarioDTO> actualizarRegistro(
            @PathVariable Long id,
            @Valid @RequestBody RegistroDiarioDTO registroDTO) {

        RegistroDiarioDTO registroActualizado =
                registroDiarioService.actualizarRegistro(id, registroDTO);

        return ResponseEntity.ok(registroActualizado);
    }

    // =========================
    // ELIMINAR REGISTRO DIARIO
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarRegistro(
            @PathVariable Long id) {

        registroDiarioService.eliminarRegistro(id);

        return ResponseEntity.noContent().build();
    }
}
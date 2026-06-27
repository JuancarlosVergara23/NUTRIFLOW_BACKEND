
package com.nutriflow.nutriflow_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.nutriflow.nutriflow_backend.dto.RutinaDTO;
import com.nutriflow.nutriflow_backend.service.RutinaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/rutinas")
@Validated
public class RutinaController {

    @Autowired
    private RutinaService rutinaService;

    // =========================
    // OBTENER TODAS LAS RUTINAS
    // =========================
    @GetMapping
    public ResponseEntity<List<RutinaDTO>> listarRutinas() {

        List<RutinaDTO> rutinas = rutinaService.listarRutinas();

        return ResponseEntity.ok(rutinas);
    }

    // =========================
    // OBTENER RUTINA POR ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<RutinaDTO> buscarPorId(
            @PathVariable Long id) {

        RutinaDTO rutina = rutinaService.buscarPorId(id);

        return ResponseEntity.ok(rutina);
    }

    // =========================
    // BUSCAR RUTINAS POR CATEGORÍA
    // =========================
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<RutinaDTO>> buscarPorCategoria(
            @PathVariable String categoria) {

        List<RutinaDTO> rutinas =
                rutinaService.buscarPorCategoria(categoria);

        return ResponseEntity.ok(rutinas);
    }

    // =========================
    // BUSCAR RUTINAS POR ESTADO
    // =========================
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<RutinaDTO>> buscarPorEstado(
            @PathVariable String estado) {

        List<RutinaDTO> rutinas =
                rutinaService.buscarPorEstado(estado);

        return ResponseEntity.ok(rutinas);
    }

    // =========================
    // BUSCAR RUTINAS POR TÍTULO
    // =========================
    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<List<RutinaDTO>> buscarPorTitulo(
            @PathVariable String titulo) {

        List<RutinaDTO> rutinas =
                rutinaService.buscarPorTitulo(titulo);

        return ResponseEntity.ok(rutinas);
    }

    // =========================
    // OBTENER MIS RUTINAS
    // =========================
    @GetMapping("/usuario/mis-rutinas")
    public ResponseEntity<List<RutinaDTO>> obtenerMisRutinas(
            @RequestHeader(value = "X-User-Id", required = false) Long userId) {

        List<RutinaDTO> rutinas =
                rutinaService.obtenerMisRutinas(userId);

        return ResponseEntity.ok(rutinas);
    }

    // =========================
    // OBTENER RUTINAS PÚBLICAS
    // =========================
    @GetMapping("/usuario/publicas")
    public ResponseEntity<List<RutinaDTO>> obtenerRutinasPublicas(
            @RequestHeader(value = "X-User-Id", required = false) Long userId) {

        List<RutinaDTO> rutinas =
                rutinaService.obtenerRutinasPublicas(userId);

        return ResponseEntity.ok(rutinas);
    }

    // =========================
    // REGISTRAR RUTINA
    // =========================
    @PostMapping
    public ResponseEntity<RutinaDTO> registrarRutina(
            @Valid @RequestBody RutinaDTO rutinaDTO,
            @RequestHeader(value = "X-User-Id", required = false) Long userId) {

        RutinaDTO nuevaRutina =
                rutinaService.registrarRutina(rutinaDTO, userId);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(nuevaRutina);
    }

    // =========================
    // ACTUALIZAR RUTINA
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<RutinaDTO> actualizarRutina(
            @PathVariable Long id,
            @Valid @RequestBody RutinaDTO rutinaDTO) {

        RutinaDTO rutinaActualizada =
                rutinaService.actualizarRutina(id, rutinaDTO);

        return ResponseEntity.ok(rutinaActualizada);
    }

    // =========================
    // ELIMINAR RUTINA
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarRutina(
            @PathVariable Long id) {

        rutinaService.eliminarRutina(id);

        return ResponseEntity.noContent().build();
    }
}
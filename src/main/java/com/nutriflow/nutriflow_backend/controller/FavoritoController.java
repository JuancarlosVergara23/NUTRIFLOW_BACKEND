
package com.nutriflow.nutriflow_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.nutriflow.nutriflow_backend.dto.PlanAlimenticioDTO;
import com.nutriflow.nutriflow_backend.dto.RutinaDTO;
import com.nutriflow.nutriflow_backend.service.FavoritoService;

@RestController
@RequestMapping("/api/favoritos")
@Validated
public class FavoritoController {

    @Autowired
    private FavoritoService favoritoService;

    // =========================
    // FAVORITOS DE RUTINAS
    // =========================

    // Obtener rutinas favoritas de un usuario
    @GetMapping("/rutinas/{idUsuario}")
    public ResponseEntity<List<RutinaDTO>> listarRutinasFavoritas(
            @PathVariable Long idUsuario) {

        List<RutinaDTO> rutinas =
                favoritoService.listarRutinasFavoritas(idUsuario);

        return ResponseEntity.ok(rutinas);
    }

    // Guardar rutina favorita
    @PostMapping("/rutinas/{idUsuario}/{idRutina}")
    public ResponseEntity<String> guardarRutinaFavorita(
            @PathVariable Long idUsuario,
            @PathVariable Long idRutina) {

        favoritoService.guardarRutinaFavorita(idUsuario, idRutina);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Rutina agregada a favoritos");
    }

    // Eliminar rutina favorita
    @DeleteMapping("/rutinas/{idFavorito}")
    public ResponseEntity<Void> eliminarRutinaFavorita(
            @PathVariable Long idFavorito) {

        favoritoService.eliminarRutinaFavorita(idFavorito);

        return ResponseEntity.noContent().build();
    }

    // =========================
    // FAVORITOS DE PLANES
    // =========================

    // Obtener planes favoritos de un usuario
    @GetMapping("/planes/{idUsuario}")
    public ResponseEntity<List<PlanAlimenticioDTO>> listarPlanesFavoritos(
            @PathVariable Long idUsuario) {

        List<PlanAlimenticioDTO> planes =
                favoritoService.listarPlanesFavoritos(idUsuario);

        return ResponseEntity.ok(planes);
    }

    // Guardar plan favorito
    @PostMapping("/planes/{idUsuario}/{idPlan}")
    public ResponseEntity<String> guardarPlanFavorito(
            @PathVariable Long idUsuario,
            @PathVariable Long idPlan) {

        favoritoService.guardarPlanFavorito(idUsuario, idPlan);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Plan agregado a favoritos");
    }

    // Eliminar plan favorito
    @DeleteMapping("/planes/{idFavorito}")
    public ResponseEntity<Void> eliminarPlanFavorito(
            @PathVariable Long idFavorito) {

        favoritoService.eliminarPlanFavorito(idFavorito);

        return ResponseEntity.noContent().build();
    }
}
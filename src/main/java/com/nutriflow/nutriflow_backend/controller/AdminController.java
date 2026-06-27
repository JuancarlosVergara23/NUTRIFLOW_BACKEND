
package com.nutriflow.nutriflow_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.nutriflow.nutriflow_backend.dto.AnalisisNutricionalDTO;
import com.nutriflow.nutriflow_backend.dto.PersonaDTO;
import com.nutriflow.nutriflow_backend.dto.PlanAlimenticioDTO;
import com.nutriflow.nutriflow_backend.dto.RutinaDTO;
import com.nutriflow.nutriflow_backend.service.AdminService;

@RestController
@RequestMapping("/api/admin")
@Validated
public class AdminController {

    @Autowired
    private AdminService adminService;

    // =========================
    // GESTIÓN DE USUARIOS
    // =========================

    // Obtener todos los usuarios
    @GetMapping("/usuarios")
    public ResponseEntity<List<PersonaDTO>> listarUsuarios() {

        List<PersonaDTO> usuarios =
                adminService.listarUsuarios();

        return ResponseEntity.ok(usuarios);
    }

    // Actualizar estado de usuario
    @PutMapping("/usuarios/{id}/estado")
    public ResponseEntity<PersonaDTO> actualizarEstadoUsuario(
            @PathVariable Long id,
            @RequestParam String estado) {

        PersonaDTO usuarioActualizado =
                adminService.actualizarEstadoUsuario(id, estado);

        return ResponseEntity.ok(usuarioActualizado);
    }

    // Eliminar usuario
    @DeleteMapping("/usuarios/{id}")
    public ResponseEntity<Void> eliminarUsuario(
            @PathVariable Long id) {

        adminService.eliminarUsuario(id);

        return ResponseEntity.noContent().build();
    }

    // =========================
    // GESTIÓN DE RUTINAS
    // =========================

    // Obtener rutinas pendientes
    @GetMapping("/rutinas/pendientes")
    public ResponseEntity<List<RutinaDTO>> listarRutinasPendientes() {

        List<RutinaDTO> rutinas =
                adminService.listarRutinasPendientes();

        return ResponseEntity.ok(rutinas);
    }

    // Aprobar rutina
    @PutMapping("/rutinas/{id}/aprobar")
    public ResponseEntity<RutinaDTO> aprobarRutina(
            @PathVariable Long id) {

        RutinaDTO rutina =
                adminService.aprobarRutina(id);

        return ResponseEntity.ok(rutina);
    }

    // Rechazar rutina
    @PutMapping("/rutinas/{id}/rechazar")
    public ResponseEntity<RutinaDTO> rechazarRutina(
            @PathVariable Long id) {

        RutinaDTO rutina =
                adminService.rechazarRutina(id);

        return ResponseEntity.ok(rutina);
    }

    // =========================
    // GESTIÓN DE PLANES
    // =========================

    // Obtener planes pendientes
    @GetMapping("/planes/pendientes")
    public ResponseEntity<List<PlanAlimenticioDTO>> listarPlanesPendientes() {

        List<PlanAlimenticioDTO> planes =
                adminService.listarPlanesPendientes();

        return ResponseEntity.ok(planes);
    }

    // Aprobar plan alimenticio
    @PutMapping("/planes/{id}/aprobar")
    public ResponseEntity<PlanAlimenticioDTO> aprobarPlan(
            @PathVariable Long id) {

        PlanAlimenticioDTO plan =
                adminService.aprobarPlan(id);

        return ResponseEntity.ok(plan);
    }

    // Rechazar plan alimenticio
    @PutMapping("/planes/{id}/rechazar")
    public ResponseEntity<PlanAlimenticioDTO> rechazarPlan(
            @PathVariable Long id) {

        PlanAlimenticioDTO plan =
                adminService.rechazarPlan(id);

        return ResponseEntity.ok(plan);
    }

    // =========================
    // GESTIÓN DE IA
    // =========================

    // Obtener análisis pendientes
    @GetMapping("/analisis/pendientes")
    public ResponseEntity<List<AnalisisNutricionalDTO>>
    listarAnalisisPendientes() {

        List<AnalisisNutricionalDTO> analisis =
                adminService.listarAnalisisPendientes();

        return ResponseEntity.ok(analisis);
    }

    // Revisar análisis IA
    @PutMapping("/analisis/{id}/revision")
    public ResponseEntity<AnalisisNutricionalDTO> revisarAnalisis(
            @PathVariable Long id,
            @RequestParam String estadoRevision) {

        AnalisisNutricionalDTO analisis =
                adminService.revisarAnalisis(id, estadoRevision);

        return ResponseEntity.ok(analisis);
    }
}
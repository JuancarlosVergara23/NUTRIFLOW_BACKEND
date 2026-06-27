
package com.nutriflow.nutriflow_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.nutriflow.nutriflow_backend.dto.LoginDTO;
import com.nutriflow.nutriflow_backend.dto.PersonaDTO;
import com.nutriflow.nutriflow_backend.service.PersonaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/personas")
@Validated
public class PersonaController {

    @Autowired
    private PersonaService personaService;

    // =========================
    // OBTENER TODAS LAS PERSONAS
    // =========================
    @GetMapping
    public ResponseEntity<List<PersonaDTO>> listarPersonas() {

        List<PersonaDTO> personas = personaService.listarPersonas();

        return ResponseEntity.ok(personas);
    }

    // =========================
    // OBTENER PERSONA POR ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<PersonaDTO> buscarPorId(
            @PathVariable Long id) {

        PersonaDTO persona = personaService.buscarPorId(id);

        return ResponseEntity.ok(persona);
    }

    // =========================
    // BUSCAR PERSONA POR CORREO
    // =========================
    @GetMapping("/correo/{correo}")
    public ResponseEntity<PersonaDTO> buscarPorCorreo(
            @PathVariable String correo) {

        PersonaDTO persona = personaService.buscarPorCorreo(correo);

        return ResponseEntity.ok(persona);
    }

    // =========================
    // REGISTRAR PERSONA
    // =========================
    @PostMapping("/register")
    public ResponseEntity<PersonaDTO> registrarPersona(
            @Valid @RequestBody PersonaDTO personaDTO) {

        PersonaDTO nuevaPersona =
                personaService.registrarPersona(personaDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(nuevaPersona);
    }

    // =========================
    // INICIAR SESIÓN
    // =========================
    @PostMapping("/login")
    public ResponseEntity<PersonaDTO> iniciarSesion(
            @Valid @RequestBody LoginDTO loginDTO) {

        PersonaDTO persona =
                personaService.iniciarSesion(loginDTO);

        return ResponseEntity.ok(persona);
    }

    // =========================
    // ACTUALIZAR PERSONA
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<PersonaDTO> actualizarPersona(
            @PathVariable Long id,
            @Valid @RequestBody PersonaDTO personaDTO) {

        PersonaDTO personaActualizada =
                personaService.actualizarPersona(id, personaDTO);

        return ResponseEntity.ok(personaActualizada);
    }

    // =========================
    // ELIMINAR PERSONA
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPersona(
            @PathVariable Long id) {

        personaService.eliminarPersona(id);

        return ResponseEntity.noContent().build();
    }
}
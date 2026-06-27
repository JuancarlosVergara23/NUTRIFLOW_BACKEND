
package com.nutriflow.nutriflow_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.nutriflow.nutriflow_backend.dto.UsuarioDTO;
import com.nutriflow.nutriflow_backend.service.UsuarioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/usuarios")
@Validated
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // =========================
    // OBTENER TODOS LOS USUARIOS
    // =========================
    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> listarUsuarios() {

        List<UsuarioDTO> usuarios = usuarioService.listarUsuarios();

        return ResponseEntity.ok(usuarios);
    }

    // =========================
    // OBTENER USUARIO POR ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> buscarPorId(
            @PathVariable Long id) {

        UsuarioDTO usuario = usuarioService.buscarPorId(id);

        return ResponseEntity.ok(usuario);
    }

    // =========================
    // REGISTRAR USUARIO
    // =========================
    @PostMapping
    public ResponseEntity<UsuarioDTO> registrarUsuario(
            @Valid @RequestBody UsuarioDTO usuarioDTO) {

        UsuarioDTO nuevoUsuario =
                usuarioService.registrarUsuario(usuarioDTO);

        return ResponseEntity.ok(nuevoUsuario);
    }

    // =========================
    // ACTUALIZAR USUARIO
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTO> actualizarUsuario(
            @PathVariable Long id,
            @Valid @RequestBody UsuarioDTO usuarioDTO) {

        UsuarioDTO usuarioActualizado =
                usuarioService.actualizarUsuario(id, usuarioDTO);

        return ResponseEntity.ok(usuarioActualizado);
    }

    // =========================
    // ELIMINAR USUARIO
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(
            @PathVariable Long id) {

        usuarioService.eliminarUsuario(id);

        return ResponseEntity.noContent().build();
    }
}
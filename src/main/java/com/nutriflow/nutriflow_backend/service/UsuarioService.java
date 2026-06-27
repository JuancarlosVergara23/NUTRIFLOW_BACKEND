// UsuarioService.java

package com.nutriflow.nutriflow_backend.service;

import java.util.List;

import com.nutriflow.nutriflow_backend.dto.UsuarioDTO;

public interface UsuarioService {

    // Obtener todos los usuarios
    List<UsuarioDTO> listarUsuarios();

    // Buscar usuario por ID
    UsuarioDTO buscarPorId(Long id);

    // Registrar usuario
    UsuarioDTO registrarUsuario(UsuarioDTO usuarioDTO);

    // Actualizar usuario
    UsuarioDTO actualizarUsuario(Long id,
                                 UsuarioDTO usuarioDTO);

    // Eliminar usuario
    void eliminarUsuario(Long id);
}
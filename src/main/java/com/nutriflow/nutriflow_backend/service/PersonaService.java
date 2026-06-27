// PersonaService.java

package com.nutriflow.nutriflow_backend.service;

import java.util.List;

import com.nutriflow.nutriflow_backend.dto.LoginDTO;
import com.nutriflow.nutriflow_backend.dto.PersonaDTO;

public interface PersonaService {

    // Obtener todas las personas
    List<PersonaDTO> listarPersonas();

    // Buscar persona por ID
    PersonaDTO buscarPorId(Long id);

    // Buscar persona por correo
    PersonaDTO buscarPorCorreo(String correo);

    // Registrar nueva persona
    PersonaDTO registrarPersona(PersonaDTO personaDTO);

    // Actualizar datos de persona
    PersonaDTO actualizarPersona(Long id, PersonaDTO personaDTO);

    // Eliminar persona
    void eliminarPersona(Long id);

    // Validar inicio de sesión
    PersonaDTO iniciarSesion(LoginDTO loginDTO);
}
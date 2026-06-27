package com.nutriflow.nutriflow_backend.mapper;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.nutriflow.nutriflow_backend.dto.PersonaDTO;
import com.nutriflow.nutriflow_backend.model.Persona;
import com.nutriflow.nutriflow_backend.model.Tipo;
import com.nutriflow.nutriflow_backend.model.Usuario;
import com.nutriflow.nutriflow_backend.repository.UsuarioRepository;

@Component
public class PersonaMapper {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Entity -> DTO
    public PersonaDTO toDTO(Persona persona) {

        if (persona == null) {
            return null;
        }

        PersonaDTO dto = new PersonaDTO();

        dto.setIdPersona(persona.getIdPersona());
        dto.setNombre(persona.getNombre());
        dto.setCorreo(persona.getCorreo());
        dto.setTelefono(persona.getTelefono());

        if (persona.getTipo() != null) {
            dto.setIdTipo(persona.getTipo().getIdTipo());
            dto.setNombreTipo(persona.getTipo().getNombre());
        }

        // Agregar idUsuario
        Optional<Usuario> usuario = usuarioRepository.findByPersona(persona);
        usuario.ifPresent(u -> dto.setIdUsuario(u.getIdUsuario()));

        return dto;
    }

    // DTO -> Entity
    public Persona toEntity(PersonaDTO dto) {

        if (dto == null) {
            return null;
        }

        Persona persona = new Persona();

        persona.setIdPersona(dto.getIdPersona());
        persona.setNombre(dto.getNombre());
        persona.setCorreo(dto.getCorreo());
        persona.setPassword(dto.getPassword());
        persona.setTelefono(dto.getTelefono());

        if (dto.getIdTipo() != null) {
            Tipo tipo = new Tipo();
            tipo.setIdTipo(dto.getIdTipo());
            persona.setTipo(tipo);
        }

        return persona;
    }
}
// UsuarioMapper.java

package com.nutriflow.nutriflow_backend.mapper;

import org.springframework.stereotype.Component;

import com.nutriflow.nutriflow_backend.dto.UsuarioDTO;
import com.nutriflow.nutriflow_backend.model.Persona;
import com.nutriflow.nutriflow_backend.model.Usuario;

@Component
public class UsuarioMapper {

    // Convertir Entity -> DTO
    public UsuarioDTO toDTO(Usuario usuario) {

        if (usuario == null) {
            return null;
        }

        UsuarioDTO dto = new UsuarioDTO();

        dto.setIdUsuario(usuario.getIdUsuario());
        dto.setPeso(usuario.getPeso());
        dto.setAltura(usuario.getAltura());
        dto.setObjetivoFitness(usuario.getObjetivoFitness());
        dto.setFechaRegistro(usuario.getFechaRegistro());
        dto.setEstado(usuario.getEstado());

        // Datos de Persona
        if (usuario.getPersona() != null) {

            Persona persona = usuario.getPersona();

            dto.setIdPersona(persona.getIdPersona());
            dto.setNombre(persona.getNombre());
            dto.setCorreo(persona.getCorreo());
            dto.setTelefono(persona.getTelefono());

            // Tipo
            if (persona.getTipo() != null) {
                dto.setTipo(persona.getTipo().getNombre());
            }
        }

        return dto;
    }

    // Convertir DTO -> Entity
    public Usuario toEntity(UsuarioDTO dto) {

        if (dto == null) {
            return null;
        }

        Usuario usuario = new Usuario();

        usuario.setIdUsuario(dto.getIdUsuario());
        usuario.setPeso(dto.getPeso());
        usuario.setAltura(dto.getAltura());
        usuario.setObjetivoFitness(dto.getObjetivoFitness());
        usuario.setFechaRegistro(dto.getFechaRegistro());
        usuario.setEstado(dto.getEstado());

        // Persona asociada
        if (dto.getIdPersona() != null) {

            Persona persona = new Persona();
            persona.setIdPersona(dto.getIdPersona());

            usuario.setPersona(persona);
        }

        return usuario;
    }
}
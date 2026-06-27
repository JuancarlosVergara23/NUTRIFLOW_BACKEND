// PersonaServiceImpl.java

package com.nutriflow.nutriflow_backend.service;

import com.nutriflow.nutriflow_backend.model.Usuario;
import com.nutriflow.nutriflow_backend.repository.UsuarioRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nutriflow.nutriflow_backend.dto.LoginDTO;
import com.nutriflow.nutriflow_backend.dto.PersonaDTO;
import com.nutriflow.nutriflow_backend.mapper.PersonaMapper;
import com.nutriflow.nutriflow_backend.model.Persona;
import com.nutriflow.nutriflow_backend.repository.PersonaRepository;

@Service
public class PersonaServiceImpl implements PersonaService {

    @Autowired
    private PersonaRepository personaRepository;

    @Autowired
    private PersonaMapper personaMapper;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public List<PersonaDTO> listarPersonas() {

        return personaRepository.findAll()
                .stream()
                .map(personaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PersonaDTO buscarPorId(Long id) {

        Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada"));

        return personaMapper.toDTO(persona);
    }

    @Override
    public PersonaDTO buscarPorCorreo(String correo) {

        Persona persona = personaRepository.findByCorreo(correo)
                .orElseThrow(() -> new RuntimeException("Correo no encontrado"));

        return personaMapper.toDTO(persona);
    }

    @Override
    public PersonaDTO registrarPersona(PersonaDTO personaDTO) {

        // Validar correo duplicado
        if (personaRepository.existsByCorreo(personaDTO.getCorreo())) {
            throw new RuntimeException("El correo ya está registrado");
        }

        Persona persona = personaMapper.toEntity(personaDTO);
        Persona personaGuardada = personaRepository.save(persona);

        // Crear registro en tabla usuario automáticamente
        Usuario usuario = new Usuario();
        usuario.setPersona(personaGuardada);
        usuario.setObjetivoFitness("Sin definir");
        usuario.setFechaRegistro(LocalDate.now());
        usuario.setEstado("ACTIVO");
        usuarioRepository.save(usuario);

        return personaMapper.toDTO(personaGuardada);
    }

    @Override
    public PersonaDTO actualizarPersona(Long id,
                                        PersonaDTO personaDTO) {

        Persona persona = personaRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Persona no encontrada"));

        persona.setNombre(personaDTO.getNombre());
        persona.setCorreo(personaDTO.getCorreo());
        persona.setTelefono(personaDTO.getTelefono());

        if (personaDTO.getPassword() != null &&
                !personaDTO.getPassword().isBlank()) {

            persona.setPassword(personaDTO.getPassword());
        }

        Persona personaActualizada =
                personaRepository.save(persona);

        return personaMapper.toDTO(personaActualizada);
    }

    @Override
    public void eliminarPersona(Long id) {

        Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada"));

        personaRepository.delete(persona);
    }

    @Override
    public PersonaDTO iniciarSesion(LoginDTO loginDTO) {

        Persona persona = personaRepository.findByCorreo(loginDTO.getCorreo())
                .orElseThrow(() -> new RuntimeException("Correo incorrecto"));

        if (!persona.getPassword().equals(loginDTO.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        return personaMapper.toDTO(persona);
    }
}
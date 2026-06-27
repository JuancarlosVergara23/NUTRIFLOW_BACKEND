
package com.nutriflow.nutriflow_backend.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nutriflow.nutriflow_backend.dto.RutinaDTO;
import com.nutriflow.nutriflow_backend.mapper.RutinaMapper;
import com.nutriflow.nutriflow_backend.model.Rutina;
import com.nutriflow.nutriflow_backend.repository.RutinaRepository;

@Service
public class RutinaServiceImpl implements RutinaService {

    @Autowired
    private RutinaRepository rutinaRepository;

    @Autowired
    private RutinaMapper rutinaMapper;

    @Override
    public List<RutinaDTO> listarRutinas() {

        return rutinaRepository.findAll()
                .stream()
                .map(rutinaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RutinaDTO buscarPorId(Long id) {

        Rutina rutina = rutinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rutina no encontrada"));

        return rutinaMapper.toDTO(rutina);
    }

    @Override
    public List<RutinaDTO> buscarPorCategoria(String categoria) {

        return rutinaRepository.findByCategoria(categoria)
                .stream()
                .map(rutinaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<RutinaDTO> buscarPorEstado(String estado) {

        return rutinaRepository.findByEstado(estado)
                .stream()
                .map(rutinaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<RutinaDTO> buscarPorTitulo(String titulo) {

        return rutinaRepository.findByTituloContainingIgnoreCase(titulo)
                .stream()
                .map(rutinaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RutinaDTO registrarRutina(RutinaDTO rutinaDTO, Long userId) {

        if (rutinaDTO.getTitulo() == null || rutinaDTO.getTitulo().isBlank()) {
            throw new RuntimeException("El título es obligatorio");
        }

        if (userId == null) {
            throw new RuntimeException("No se pudo identificar al usuario autenticado");
        }

        // Asignar userId automáticamente
        rutinaDTO.setIdUsuario(userId);
        // Asignar valores por defecto
        rutinaDTO.setEstado("PRIVADO");
        if (rutinaDTO.getFechaPublicacion() == null) {
            rutinaDTO.setFechaPublicacion(LocalDate.now());
        }

        Rutina rutina = rutinaMapper.toEntity(rutinaDTO);

        Rutina rutinaGuardada = rutinaRepository.save(rutina);

        return rutinaMapper.toDTO(rutinaGuardada);
    }

    @Override
    public RutinaDTO actualizarRutina(Long id,
                                      RutinaDTO rutinaDTO) {

        Rutina rutina = rutinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rutina no encontrada"));

        rutina.setTitulo(rutinaDTO.getTitulo());
        rutina.setDescripcion(rutinaDTO.getDescripcion());
        rutina.setCategoria(rutinaDTO.getCategoria());
        rutina.setEstado(rutinaDTO.getEstado());
        rutina.setFechaPublicacion(rutinaDTO.getFechaPublicacion());

        Rutina rutinaActualizada = rutinaRepository.save(rutina);

        return rutinaMapper.toDTO(rutinaActualizada);
    }

    @Override
    public void eliminarRutina(Long id) {

        Rutina rutina = rutinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rutina no encontrada"));

        rutinaRepository.delete(rutina);
    }

    @Override
    public List<RutinaDTO> obtenerMisRutinas(Long userId) {

        if (userId == null) {
            throw new RuntimeException("No se pudo identificar al usuario autenticado");
        }

        // Obtener todas las rutinas del usuario (PRIVADO y PUBLICO)
        return rutinaRepository.findByUsuarioIdUsuario(userId)
                .stream()
                .map(rutinaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<RutinaDTO> obtenerRutinasPublicas(Long userId) {

        if (userId == null) {
            throw new RuntimeException("No se pudo identificar al usuario autenticado");
        }

        return rutinaRepository.findByEstadoAndUsuarioIdUsuarioNot("PUBLICO", userId)
                .stream()
                .map(rutinaMapper::toDTO)
                .collect(Collectors.toList());
    }
}
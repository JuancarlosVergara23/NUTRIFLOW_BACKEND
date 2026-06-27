// RutinaMapper.java

package com.nutriflow.nutriflow_backend.mapper;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.nutriflow.nutriflow_backend.dto.EjercicioDTO;
import com.nutriflow.nutriflow_backend.dto.RutinaDTO;
import com.nutriflow.nutriflow_backend.model.Ejercicio;
import com.nutriflow.nutriflow_backend.model.Rutina;
import com.nutriflow.nutriflow_backend.model.Usuario;

@Component
public class RutinaMapper {

    // Convertir Entity -> DTO
    public RutinaDTO toDTO(Rutina rutina) {

        if (rutina == null) {
            return null;
        }

        RutinaDTO dto = new RutinaDTO();

        dto.setIdRutina(rutina.getIdRutina());
        dto.setTitulo(rutina.getTitulo());
        dto.setDescripcion(rutina.getDescripcion());
        dto.setCategoria(rutina.getCategoria());
        dto.setEstado(rutina.getEstado());
        dto.setFechaPublicacion(rutina.getFechaPublicacion());

        // Usuario creador
        if (rutina.getUsuario() != null) {
            dto.setIdUsuario(rutina.getUsuario().getIdUsuario());
        }

        // Lista de ejercicios
        if (rutina.getEjercicios() != null) {

            dto.setEjercicios(
                    rutina.getEjercicios()
                            .stream()
                            .map(this::toEjercicioDTO)
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }

    // Convertir DTO -> Entity
    public Rutina toEntity(RutinaDTO dto) {

        if (dto == null) {
            return null;
        }

        Rutina rutina = new Rutina();

        rutina.setIdRutina(dto.getIdRutina());
        rutina.setTitulo(dto.getTitulo());
        rutina.setDescripcion(dto.getDescripcion());
        rutina.setCategoria(dto.getCategoria());
        rutina.setEstado(dto.getEstado());
        rutina.setFechaPublicacion(dto.getFechaPublicacion());

        // Usuario
        if (dto.getIdUsuario() != null) {

            Usuario usuario = new Usuario();
            usuario.setIdUsuario(dto.getIdUsuario());

            rutina.setUsuario(usuario);
        }

        // Ejercicios
        if (dto.getEjercicios() != null) {

            var ejercicios = dto.getEjercicios()
                    .stream()
                    .map(this::toEjercicioEntity)
                    .collect(Collectors.toList());

            // Vinculamos cada ejercicio a la rutina (relación bidireccional)
            ejercicios.forEach(ejercicio -> ejercicio.setRutina(rutina));

            rutina.setEjercicios(ejercicios);
        }

        return rutina;
    }

    // =========================
    // MÉTODOS AUXILIARES
    // =========================

    private EjercicioDTO toEjercicioDTO(Ejercicio ejercicio) {

        EjercicioDTO dto = new EjercicioDTO();

        dto.setIdEjercicio(ejercicio.getIdEjercicio());
        dto.setNombre(ejercicio.getNombre());
        dto.setDescripcion(ejercicio.getDescripcion());
        dto.setSeries(ejercicio.getSeries());
        dto.setRepeticiones(ejercicio.getRepeticiones());
        dto.setDuracion(ejercicio.getDuracion());

        return dto;
    }

    private Ejercicio toEjercicioEntity(EjercicioDTO dto) {

        Ejercicio ejercicio = new Ejercicio();

        ejercicio.setIdEjercicio(dto.getIdEjercicio());
        ejercicio.setNombre(dto.getNombre());
        ejercicio.setDescripcion(dto.getDescripcion());
        ejercicio.setSeries(dto.getSeries());
        ejercicio.setRepeticiones(dto.getRepeticiones());
        ejercicio.setDuracion(dto.getDuracion());

        return ejercicio;
    }
}
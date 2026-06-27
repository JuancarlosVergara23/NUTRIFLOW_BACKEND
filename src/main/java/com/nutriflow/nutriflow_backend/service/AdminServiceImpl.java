// AdminServiceImpl.java

package com.nutriflow.nutriflow_backend.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nutriflow.nutriflow_backend.dto.AnalisisNutricionalDTO;
import com.nutriflow.nutriflow_backend.dto.PersonaDTO;
import com.nutriflow.nutriflow_backend.dto.PlanAlimenticioDTO;
import com.nutriflow.nutriflow_backend.dto.RutinaDTO;
import com.nutriflow.nutriflow_backend.mapper.AnalisisNutricionalMapper;
import com.nutriflow.nutriflow_backend.mapper.PersonaMapper;
import com.nutriflow.nutriflow_backend.mapper.PlanAlimenticioMapper;
import com.nutriflow.nutriflow_backend.mapper.RutinaMapper;
import com.nutriflow.nutriflow_backend.model.AnalisisNutricional;
import com.nutriflow.nutriflow_backend.model.Persona;
import com.nutriflow.nutriflow_backend.model.PlanAlimenticio;
import com.nutriflow.nutriflow_backend.model.Rutina;
import com.nutriflow.nutriflow_backend.repository.AnalisisNutricionalRepository;
import com.nutriflow.nutriflow_backend.repository.PersonaRepository;
import com.nutriflow.nutriflow_backend.repository.PlanAlimenticioRepository;
import com.nutriflow.nutriflow_backend.repository.RutinaRepository;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private PersonaRepository personaRepository;

    @Autowired
    private RutinaRepository rutinaRepository;

    @Autowired
    private PlanAlimenticioRepository planAlimenticioRepository;

    @Autowired
    private AnalisisNutricionalRepository analisisNutricionalRepository;

    @Autowired
    private PersonaMapper personaMapper;

    @Autowired
    private RutinaMapper rutinaMapper;

    @Autowired
    private PlanAlimenticioMapper planAlimenticioMapper;

    @Autowired
    private AnalisisNutricionalMapper analisisNutricionalMapper;

    // =========================
    // GESTIÓN DE USUARIOS
    // =========================

    @Override
    public List<PersonaDTO> listarUsuarios() {

        return personaRepository.findAll()
                .stream()
                .map(personaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PersonaDTO actualizarEstadoUsuario(Long idPersona,
                                              String nuevoEstado) {

        Persona persona = personaRepository.findById(idPersona)
                .orElseThrow(() ->
                        new RuntimeException("Usuario no encontrado"));

        // Aquí podrías tener estado en Persona o Usuario
        // Dependiendo de tu modelo final

        Persona personaActualizada = personaRepository.save(persona);

        return personaMapper.toDTO(personaActualizada);
    }

    @Override
    public void eliminarUsuario(Long idPersona) {

        Persona persona = personaRepository.findById(idPersona)
                .orElseThrow(() ->
                        new RuntimeException("Usuario no encontrado"));

        personaRepository.delete(persona);
    }

    // =========================
    // GESTIÓN DE RUTINAS
    // =========================

    @Override
    public List<RutinaDTO> listarRutinasPendientes() {

        return rutinaRepository.findByEstado("PENDIENTE")
                .stream()
                .map(rutinaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RutinaDTO aprobarRutina(Long idRutina) {

        Rutina rutina = rutinaRepository.findById(idRutina)
                .orElseThrow(() ->
                        new RuntimeException("Rutina no encontrada"));

        rutina.setEstado("APROBADA");

        Rutina rutinaActualizada = rutinaRepository.save(rutina);

        return rutinaMapper.toDTO(rutinaActualizada);
    }

    @Override
    public RutinaDTO rechazarRutina(Long idRutina) {

        Rutina rutina = rutinaRepository.findById(idRutina)
                .orElseThrow(() ->
                        new RuntimeException("Rutina no encontrada"));

        rutina.setEstado("RECHAZADA");

        Rutina rutinaActualizada = rutinaRepository.save(rutina);

        return rutinaMapper.toDTO(rutinaActualizada);
    }

    // =========================
    // GESTIÓN DE PLANES
    // =========================

    @Override
    public List<PlanAlimenticioDTO> listarPlanesPendientes() {

        return planAlimenticioRepository.findByEstado("PENDIENTE")
                .stream()
                .map(planAlimenticioMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PlanAlimenticioDTO aprobarPlan(Long idPlan) {

        PlanAlimenticio plan =
                planAlimenticioRepository.findById(idPlan)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Plan alimenticio no encontrado"));

        plan.setEstado("APROBADO");

        PlanAlimenticio planActualizado =
                planAlimenticioRepository.save(plan);

        return planAlimenticioMapper.toDTO(planActualizado);
    }

    @Override
    public PlanAlimenticioDTO rechazarPlan(Long idPlan) {

        PlanAlimenticio plan =
                planAlimenticioRepository.findById(idPlan)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Plan alimenticio no encontrado"));

        plan.setEstado("RECHAZADO");

        PlanAlimenticio planActualizado =
                planAlimenticioRepository.save(plan);

        return planAlimenticioMapper.toDTO(planActualizado);
    }

    // =========================
    // GESTIÓN IA
    // =========================

    @Override
    public List<AnalisisNutricionalDTO> listarAnalisisPendientes() {

        return analisisNutricionalRepository
                .findByEstadoRevision("PENDIENTE")
                .stream()
                .map(analisisNutricionalMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AnalisisNutricionalDTO revisarAnalisis(Long idAnalisis,
                                                  String estadoRevision) {

        AnalisisNutricional analisis =
                analisisNutricionalRepository.findById(idAnalisis)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Análisis no encontrado"));

        analisis.setEstadoRevision(estadoRevision);

        AnalisisNutricional analisisActualizado =
                analisisNutricionalRepository.save(analisis);

        return analisisNutricionalMapper.toDTO(analisisActualizado);
    }
}
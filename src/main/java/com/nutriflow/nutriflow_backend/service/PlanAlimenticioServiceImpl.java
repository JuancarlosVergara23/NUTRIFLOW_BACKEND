
package com.nutriflow.nutriflow_backend.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nutriflow.nutriflow_backend.dto.PlanAlimenticioDTO;
import com.nutriflow.nutriflow_backend.mapper.PlanAlimenticioMapper;
import com.nutriflow.nutriflow_backend.model.PlanAlimenticio;
import com.nutriflow.nutriflow_backend.repository.PlanAlimenticioRepository;

@Service
public class PlanAlimenticioServiceImpl implements PlanAlimenticioService {

    @Autowired
    private PlanAlimenticioRepository planAlimenticioRepository;

    @Autowired
    private PlanAlimenticioMapper planAlimenticioMapper;

    @Override
    public List<PlanAlimenticioDTO> listarPlanes() {

        return planAlimenticioRepository.findAll()
                .stream()
                .map(planAlimenticioMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PlanAlimenticioDTO buscarPorId(Long id) {

        PlanAlimenticio plan = planAlimenticioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan alimenticio no encontrado"));

        return planAlimenticioMapper.toDTO(plan);
    }

    @Override
    public List<PlanAlimenticioDTO> buscarPorObjetivo(String objetivo) {

        return planAlimenticioRepository.findByObjetivo(objetivo)
                .stream()
                .map(planAlimenticioMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<PlanAlimenticioDTO> buscarPorEstado(String estado) {

        return planAlimenticioRepository.findByEstado(estado)
                .stream()
                .map(planAlimenticioMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<PlanAlimenticioDTO> buscarPorTitulo(String titulo) {

        return planAlimenticioRepository.findByTituloContainingIgnoreCase(titulo)
                .stream()
                .map(planAlimenticioMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PlanAlimenticioDTO registrarPlan(PlanAlimenticioDTO planDTO) {

        if (planDTO.getTitulo() == null || planDTO.getTitulo().isBlank()) {
            throw new RuntimeException("El título es obligatorio");
        }

        PlanAlimenticio plan = planAlimenticioMapper.toEntity(planDTO);

        PlanAlimenticio planGuardado = planAlimenticioRepository.save(plan);

        return planAlimenticioMapper.toDTO(planGuardado);
    }

    @Override
    public PlanAlimenticioDTO actualizarPlan(Long id,
                                             PlanAlimenticioDTO planDTO) {

        PlanAlimenticio plan = planAlimenticioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan alimenticio no encontrado"));

        plan.setTitulo(planDTO.getTitulo());
        plan.setDescripcion(planDTO.getDescripcion());
        plan.setObjetivo(planDTO.getObjetivo());
        plan.setEstado(planDTO.getEstado());
        plan.setFechaPublicacion(planDTO.getFechaPublicacion());

        PlanAlimenticio planActualizado = planAlimenticioRepository.save(plan);

        return planAlimenticioMapper.toDTO(planActualizado);
    }

    @Override
    public void eliminarPlan(Long id) {

        PlanAlimenticio plan = planAlimenticioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan alimenticio no encontrado"));

        planAlimenticioRepository.delete(plan);
    }
}
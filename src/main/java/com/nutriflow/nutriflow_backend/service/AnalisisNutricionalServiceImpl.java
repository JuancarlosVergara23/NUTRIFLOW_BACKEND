
package com.nutriflow.nutriflow_backend.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nutriflow.nutriflow_backend.dto.AnalisisNutricionalDTO;
import com.nutriflow.nutriflow_backend.mapper.AnalisisNutricionalMapper;
import com.nutriflow.nutriflow_backend.model.AnalisisNutricional;
import com.nutriflow.nutriflow_backend.repository.AnalisisNutricionalRepository;

@Service
public class AnalisisNutricionalServiceImpl
        implements AnalisisNutricionalService {

    @Autowired
    private AnalisisNutricionalRepository analisisNutricionalRepository;

    @Autowired
    private AnalisisNutricionalMapper analisisNutricionalMapper;

    @Override
    public List<AnalisisNutricionalDTO> listarAnalisis() {

        return analisisNutricionalRepository.findAll()
                .stream()
                .map(analisisNutricionalMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AnalisisNutricionalDTO buscarPorId(Long id) {

        AnalisisNutricional analisis =
                analisisNutricionalRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Análisis nutricional no encontrado"));

        return analisisNutricionalMapper.toDTO(analisis);
    }

    @Override
    public List<AnalisisNutricionalDTO> buscarPorEstadoRevision(
            String estadoRevision) {

        return analisisNutricionalRepository
                .findByEstadoRevision(estadoRevision)
                .stream()
                .map(analisisNutricionalMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AnalisisNutricionalDTO> buscarPorTipoComida(
            String tipoComida) {

        return analisisNutricionalRepository
                .findByTipoComidaContainingIgnoreCase(tipoComida)
                .stream()
                .map(analisisNutricionalMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AnalisisNutricionalDTO registrarAnalisis(
            AnalisisNutricionalDTO analisisDTO) {

        if (analisisDTO.getImagenUrl() == null
                || analisisDTO.getImagenUrl().isBlank()) {

            throw new RuntimeException("La imagen es obligatoria");
        }

        if (analisisDTO.getFechaAnalisis() == null) {
            analisisDTO.setFechaAnalisis(LocalDate.now());
        }

        AnalisisNutricional analisis =
                analisisNutricionalMapper.toEntity(analisisDTO);

        AnalisisNutricional analisisGuardado =
                analisisNutricionalRepository.save(analisis);

        return analisisNutricionalMapper.toDTO(analisisGuardado);
    }

    @Override
    public AnalisisNutricionalDTO actualizarAnalisis(
            Long id,
            AnalisisNutricionalDTO analisisDTO) {

        AnalisisNutricional analisis =
                analisisNutricionalRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Análisis nutricional no encontrado"));

        analisis.setImagenUrl(analisisDTO.getImagenUrl());
        analisis.setTipoComida(analisisDTO.getTipoComida());
        analisis.setCaloriasEstimadas(
                analisisDTO.getCaloriasEstimadas());
        analisis.setProteinas(analisisDTO.getProteinas());
        analisis.setCarbohidratos(analisisDTO.getCarbohidratos());
        analisis.setGrasas(analisisDTO.getGrasas());
        analisis.setFechaAnalisis(analisisDTO.getFechaAnalisis());
        analisis.setEstadoRevision(analisisDTO.getEstadoRevision());

        AnalisisNutricional analisisActualizado =
                analisisNutricionalRepository.save(analisis);

        return analisisNutricionalMapper.toDTO(analisisActualizado);
    }

    @Override
    public void eliminarAnalisis(Long id) {

        AnalisisNutricional analisis =
                analisisNutricionalRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Análisis nutricional no encontrado"));

        analisisNutricionalRepository.delete(analisis);
    }
}
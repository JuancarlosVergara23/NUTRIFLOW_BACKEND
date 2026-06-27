// ProgresoServiceImpl.java

package com.nutriflow.nutriflow_backend.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nutriflow.nutriflow_backend.dto.ProgresoDTO;
import com.nutriflow.nutriflow_backend.mapper.ProgresoMapper;
import com.nutriflow.nutriflow_backend.model.Progreso;
import com.nutriflow.nutriflow_backend.repository.ProgresoRepository;

@Service
public class ProgresoServiceImpl
        implements ProgresoService {

    @Autowired
    private ProgresoRepository progresoRepository;

    @Autowired
    private ProgresoMapper progresoMapper;

    @Override
    public List<ProgresoDTO> listarProgresos() {

        return progresoRepository.findAll()
                .stream()
                .map(progresoMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProgresoDTO buscarPorId(Long id) {

        Progreso progreso =
                progresoRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Registro de progreso no encontrado"));

        return progresoMapper.toDTO(progreso);
    }

    @Override
    public List<ProgresoDTO> buscarPorFecha(LocalDate fecha) {

        return progresoRepository.findByFecha(fecha)
                .stream()
                .map(progresoMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProgresoDTO registrarProgreso(
            ProgresoDTO progresoDTO) {

        if (progresoDTO.getFecha() == null) {
            throw new RuntimeException("La fecha es obligatoria");
        }

        Progreso progreso =
                progresoMapper.toEntity(progresoDTO);

        Progreso progresoGuardado =
                progresoRepository.save(progreso);

        return progresoMapper.toDTO(progresoGuardado);
    }

    @Override
    public ProgresoDTO actualizarProgreso(
            Long id,
            ProgresoDTO progresoDTO) {

        Progreso progreso =
                progresoRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Registro de progreso no encontrado"));

        progreso.setFecha(progresoDTO.getFecha());
        progreso.setPesoActual(progresoDTO.getPesoActual());
        progreso.setCaloriasDia(progresoDTO.getCaloriasDia());
        progreso.setMeta(progresoDTO.getMeta());

        Progreso progresoActualizado =
                progresoRepository.save(progreso);

        return progresoMapper.toDTO(progresoActualizado);
    }

    @Override
    public void eliminarProgreso(Long id) {

        Progreso progreso =
                progresoRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Registro de progreso no encontrado"));

        progresoRepository.delete(progreso);
    }
}
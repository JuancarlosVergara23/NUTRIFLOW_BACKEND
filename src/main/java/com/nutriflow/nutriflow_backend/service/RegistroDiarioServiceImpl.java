
package com.nutriflow.nutriflow_backend.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nutriflow.nutriflow_backend.dto.RegistroDiarioDTO;
import com.nutriflow.nutriflow_backend.mapper.RegistroDiarioMapper;
import com.nutriflow.nutriflow_backend.model.RegistroDiario;
import com.nutriflow.nutriflow_backend.repository.RegistroDiarioRepository;

@Service
public class RegistroDiarioServiceImpl
        implements RegistroDiarioService {

    @Autowired
    private RegistroDiarioRepository registroDiarioRepository;

    @Autowired
    private RegistroDiarioMapper registroDiarioMapper;

    @Override
    public List<RegistroDiarioDTO> listarRegistros() {

        return registroDiarioRepository.findAll()
                .stream()
                .map(registroDiarioMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RegistroDiarioDTO buscarPorId(Long id) {

        RegistroDiario registro =
                registroDiarioRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Registro diario no encontrado"));

        return registroDiarioMapper.toDTO(registro);
    }

    @Override
    public List<RegistroDiarioDTO> buscarPorFecha(LocalDate fecha) {

        return registroDiarioRepository.findByFecha(fecha)
                .stream()
                .map(registroDiarioMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RegistroDiarioDTO registrarRegistro(
            RegistroDiarioDTO registroDTO) {

        if (registroDTO.getFecha() == null) {
            throw new RuntimeException("La fecha es obligatoria");
        }

        RegistroDiario registro =
                registroDiarioMapper.toEntity(registroDTO);

        RegistroDiario registroGuardado =
                registroDiarioRepository.save(registro);

        return registroDiarioMapper.toDTO(registroGuardado);
    }

    @Override
    public RegistroDiarioDTO actualizarRegistro(
            Long id,
            RegistroDiarioDTO registroDTO) {

        RegistroDiario registro =
                registroDiarioRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Registro diario no encontrado"));

        registro.setFecha(registroDTO.getFecha());
        registro.setTotalCalorias(registroDTO.getTotalCalorias());

        RegistroDiario registroActualizado =
                registroDiarioRepository.save(registro);

        return registroDiarioMapper.toDTO(registroActualizado);
    }

    @Override
    public void eliminarRegistro(Long id) {

        RegistroDiario registro =
                registroDiarioRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Registro diario no encontrado"));

        registroDiarioRepository.delete(registro);
    }
}
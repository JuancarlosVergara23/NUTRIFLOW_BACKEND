
package com.nutriflow.nutriflow_backend.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nutriflow.nutriflow_backend.dto.UsuarioDTO;
import com.nutriflow.nutriflow_backend.mapper.UsuarioMapper;
import com.nutriflow.nutriflow_backend.model.Usuario;
import com.nutriflow.nutriflow_backend.repository.UsuarioRepository;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private UsuarioMapper usuarioMapper;

    @Override
    public List<UsuarioDTO> listarUsuarios() {

        return usuarioRepository.findAll()
                .stream()
                .map(usuarioMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UsuarioDTO buscarPorId(Long id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Usuario no encontrado"));

        return usuarioMapper.toDTO(usuario);
    }

    @Override
    public UsuarioDTO registrarUsuario(UsuarioDTO usuarioDTO) {

        Usuario usuario = usuarioMapper.toEntity(usuarioDTO);

        Usuario usuarioGuardado =
                usuarioRepository.save(usuario);

        return usuarioMapper.toDTO(usuarioGuardado);
    }

    @Override
    public UsuarioDTO actualizarUsuario(Long id,
                                        UsuarioDTO usuarioDTO) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Usuario no encontrado"));

        usuario.setPeso(usuarioDTO.getPeso());
        usuario.setAltura(usuarioDTO.getAltura());
        usuario.setObjetivoFitness(
                usuarioDTO.getObjetivoFitness());
        usuario.setFechaRegistro(
                usuarioDTO.getFechaRegistro());
        usuario.setEstado(usuarioDTO.getEstado());

        Usuario usuarioActualizado =
                usuarioRepository.save(usuario);

        return usuarioMapper.toDTO(usuarioActualizado);
    }

    @Override
    public void eliminarUsuario(Long id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Usuario no encontrado"));

        usuarioRepository.delete(usuario);
    }
}
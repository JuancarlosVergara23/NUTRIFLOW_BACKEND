// FavoritoServiceImpl.java

package com.nutriflow.nutriflow_backend.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nutriflow.nutriflow_backend.dto.PlanAlimenticioDTO;
import com.nutriflow.nutriflow_backend.dto.RutinaDTO;
import com.nutriflow.nutriflow_backend.mapper.PlanAlimenticioMapper;
import com.nutriflow.nutriflow_backend.mapper.RutinaMapper;
import com.nutriflow.nutriflow_backend.model.FavoritoPlan;
import com.nutriflow.nutriflow_backend.model.FavoritoRutina;
import com.nutriflow.nutriflow_backend.model.PlanAlimenticio;
import com.nutriflow.nutriflow_backend.model.Rutina;
import com.nutriflow.nutriflow_backend.model.Usuario;
import com.nutriflow.nutriflow_backend.repository.FavoritoPlanRepository;
import com.nutriflow.nutriflow_backend.repository.FavoritoRutinaRepository;
import com.nutriflow.nutriflow_backend.repository.PlanAlimenticioRepository;
import com.nutriflow.nutriflow_backend.repository.RutinaRepository;

@Service
public class FavoritoServiceImpl
        implements FavoritoService {

    @Autowired
    private FavoritoRutinaRepository favoritoRutinaRepository;

    @Autowired
    private FavoritoPlanRepository favoritoPlanRepository;

    @Autowired
    private RutinaRepository rutinaRepository;

    @Autowired
    private PlanAlimenticioRepository planAlimenticioRepository;

    @Autowired
    private RutinaMapper rutinaMapper;

    @Autowired
    private PlanAlimenticioMapper planAlimenticioMapper;

    // =========================
    // FAVORITOS DE RUTINAS
    // =========================

    @Override
    public List<RutinaDTO> listarRutinasFavoritas(Long idUsuario) {

        Usuario usuario = new Usuario();
        usuario.setIdUsuario(idUsuario);

        return favoritoRutinaRepository.findByUsuario(usuario)
                .stream()
                .map(FavoritoRutina::getRutina)
                .map(rutinaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void guardarRutinaFavorita(Long idUsuario,
                                      Long idRutina) {

        Rutina rutina = rutinaRepository.findById(idRutina)
                .orElseThrow(() ->
                        new RuntimeException("Rutina no encontrada"));

        Usuario usuario = new Usuario();
        usuario.setIdUsuario(idUsuario);

        FavoritoRutina favorito = new FavoritoRutina();

        favorito.setFecha(LocalDate.now());
        favorito.setUsuario(usuario);
        favorito.setRutina(rutina);

        favoritoRutinaRepository.save(favorito);
    }

    @Override
    public void eliminarRutinaFavorita(Long idFavorito) {

        FavoritoRutina favorito =
                favoritoRutinaRepository.findById(idFavorito)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Rutina favorita no encontrada"));

        favoritoRutinaRepository.delete(favorito);
    }

    // =========================
    // FAVORITOS DE PLANES
    // =========================

    @Override
    public List<PlanAlimenticioDTO> listarPlanesFavoritos(
            Long idUsuario) {

        Usuario usuario = new Usuario();
        usuario.setIdUsuario(idUsuario);

        return favoritoPlanRepository.findByUsuario(usuario)
                .stream()
                .map(FavoritoPlan::getPlanAlimenticio)
                .map(planAlimenticioMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void guardarPlanFavorito(Long idUsuario,
                                    Long idPlan) {

        PlanAlimenticio plan =
                planAlimenticioRepository.findById(idPlan)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Plan alimenticio no encontrado"));

        Usuario usuario = new Usuario();
        usuario.setIdUsuario(idUsuario);

        FavoritoPlan favorito = new FavoritoPlan();

        favorito.setFecha(LocalDate.now());
        favorito.setUsuario(usuario);
        favorito.setPlanAlimenticio(plan);

        favoritoPlanRepository.save(favorito);
    }

    @Override
    public void eliminarPlanFavorito(Long idFavorito) {

        FavoritoPlan favorito =
                favoritoPlanRepository.findById(idFavorito)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Plan favorito no encontrado"));

        favoritoPlanRepository.delete(favorito);
    }
}
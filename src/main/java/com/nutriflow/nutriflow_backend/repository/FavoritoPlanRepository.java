package com.nutriflow.nutriflow_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutriflow.nutriflow_backend.model.FavoritoPlan;
import com.nutriflow.nutriflow_backend.model.Usuario;

@Repository
public interface FavoritoPlanRepository extends JpaRepository<FavoritoPlan, Long> {

    // Buscar planes favoritos de un usuario
    List<FavoritoPlan> findByUsuario(Usuario usuario);

}
package com.nutriflow.nutriflow_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutriflow.nutriflow_backend.model.FavoritoRutina;
import com.nutriflow.nutriflow_backend.model.Usuario;

@Repository
public interface FavoritoRutinaRepository extends JpaRepository<FavoritoRutina, Long> {

    // Buscar rutinas favoritas de un usuario
    List<FavoritoRutina> findByUsuario(Usuario usuario);

}
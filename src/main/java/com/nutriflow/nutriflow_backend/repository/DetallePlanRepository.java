package com.nutriflow.nutriflow_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutriflow.nutriflow_backend.model.DetallePlan;
import com.nutriflow.nutriflow_backend.model.PlanAlimenticio;

@Repository
public interface DetallePlanRepository extends JpaRepository<DetallePlan, Long> {

    // Buscar detalles pertenecientes a un plan alimenticio
    List<DetallePlan> findByPlanAlimenticio(PlanAlimenticio planAlimenticio);

}
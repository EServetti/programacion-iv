package com.programacion4.unidad4ej5.feature.plan.repositories;

import com.programacion4.unidad4ej5.feature.plan.model.Plan;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlanRepository extends CrudRepository<Plan, Long> {
}



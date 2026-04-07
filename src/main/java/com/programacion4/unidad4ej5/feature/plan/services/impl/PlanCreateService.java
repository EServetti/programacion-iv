package com.programacion4.unidad4ej5.feature.plan.services.impl;

import com.programacion4.unidad4ej5.feature.plan.dtos.request.PlanCreateRequestDto;
import com.programacion4.unidad4ej5.feature.plan.dtos.response.PlanResponseDto;
import com.programacion4.unidad4ej5.feature.plan.mappers.PlanMapper;
import com.programacion4.unidad4ej5.feature.plan.model.Plan;
import com.programacion4.unidad4ej5.feature.plan.repositories.PlanRepository;
import com.programacion4.unidad4ej5.feature.plan.services.interfaces.IPlanCreateService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PlanCreateService implements IPlanCreateService {
    PlanRepository planRepository;
    PlanMapper planMapper;

    public PlanCreateService(PlanRepository planRepository, PlanMapper planMapper) {
        this.planRepository = planRepository;
        this.planMapper = planMapper;
    }

    @Override
    @Transactional
    public PlanResponseDto crear(PlanCreateRequestDto dto) {
        Plan plan = planMapper.toEntity(dto);
        Plan guardado = planRepository.save(plan);
        return planMapper.toResponseDto(guardado);
    }
}

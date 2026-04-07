package com.programacion4.unidad4ej5.feature.plan.mappers;

import com.programacion4.unidad4ej5.feature.plan.dtos.request.PlanCreateRequestDto;
import com.programacion4.unidad4ej5.feature.plan.dtos.response.PlanResponseDto;
import com.programacion4.unidad4ej5.feature.plan.model.Plan;
import org.springframework.stereotype.Component;

@Component
public class PlanMapper {

    public Plan toEntity(PlanCreateRequestDto dto) {
        Plan plan = new Plan();
        plan.setObjetivo(dto.getObjetivo());
        plan.setAlturaInicial(dto.getAlturaInicial());
        plan.setPesoInicial(dto.getPesoInicial());
        plan.setFrecuencia(dto.getFrecuencia());
        plan.setEjercicios(dto.getEjercicios());
        return plan;
    }

    public PlanResponseDto toResponseDto(Plan socio) {
        PlanResponseDto dto = new PlanResponseDto();
        dto.setAlturaInicial(socio.getAlturaInicial());
        dto.setEjercicios(socio.getEjercicios());
        dto.setFrecuencia(socio.getFrecuencia());
        dto.setPesoInicial(socio.getPesoInicial());
        dto.setObjetivo(socio.getObjetivo());
        return dto;
    }
}


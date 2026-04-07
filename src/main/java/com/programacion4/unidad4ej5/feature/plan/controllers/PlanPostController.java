package com.programacion4.unidad4ej5.feature.plan.controllers;

import com.programacion4.unidad4ej5.feature.plan.dtos.request.PlanCreateRequestDto;
import com.programacion4.unidad4ej5.feature.plan.dtos.response.PlanResponseDto;
import com.programacion4.unidad4ej5.feature.plan.services.interfaces.IPlanCreateService;
import com.programacion4.unidad4ej5.feature.socio.models.Socio;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/planes")
public class PlanPostController {
    IPlanCreateService planCreateService;

    public PlanPostController(IPlanCreateService service){
        this.planCreateService = service;
    }

    @PostMapping
    public ResponseEntity<PlanResponseDto> crearSocio(@Valid @RequestBody PlanCreateRequestDto dto){
        PlanResponseDto creado = planCreateService.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }
}

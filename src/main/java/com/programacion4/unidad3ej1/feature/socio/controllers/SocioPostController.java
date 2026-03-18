package com.programacion4.unidad3ej1.feature.socio.controllers;

import com.programacion4.unidad3ej1.feature.socio.dtos.request.SocioCreateRequestDto;
import com.programacion4.unidad3ej1.feature.socio.dtos.response.SocioResponseDto;
import com.programacion4.unidad3ej1.feature.socio.services.interfaces.ISocioCreateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/socios")
public class SocioPostController {

    private final ISocioCreateService socioCreateService;

    public SocioPostController(ISocioCreateService socioCreateService) {
        this.socioCreateService = socioCreateService;
    }

    @PostMapping
    public ResponseEntity<SocioResponseDto> crear(@Valid @RequestBody SocioCreateRequestDto dto) {
        SocioResponseDto creado = socioCreateService.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }
}


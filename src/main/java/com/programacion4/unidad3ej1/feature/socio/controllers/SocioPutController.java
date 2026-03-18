package com.programacion4.unidad3ej1.feature.socio.controllers;

import com.programacion4.unidad3ej1.feature.socio.dtos.request.SocioUpdateRequestDto;
import com.programacion4.unidad3ej1.feature.socio.dtos.response.SocioResponseDto;
import com.programacion4.unidad3ej1.feature.socio.services.interfaces.ISocioUpdateService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/socios")
public class SocioPutController {

    private final ISocioUpdateService socioUpdateService;

    public SocioPutController(ISocioUpdateService socioUpdateService) {
        this.socioUpdateService = socioUpdateService;
    }

    @PutMapping("/{id}")
    public ResponseEntity<SocioResponseDto> reemplazar(@PathVariable Long id,
                                                       @Valid @RequestBody SocioUpdateRequestDto dto) {
        return ResponseEntity.ok(socioUpdateService.reemplazar(id, dto));
    }
}


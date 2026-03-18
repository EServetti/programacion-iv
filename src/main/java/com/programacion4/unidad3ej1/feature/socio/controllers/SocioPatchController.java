package com.programacion4.unidad3ej1.feature.socio.controllers;

import com.programacion4.unidad3ej1.feature.socio.dtos.request.SocioPatchRequestDto;
import com.programacion4.unidad3ej1.feature.socio.dtos.response.SocioResponseDto;
import com.programacion4.unidad3ej1.feature.socio.services.interfaces.ISocioPatchService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/socios")
public class SocioPatchController {

    private final ISocioPatchService socioPatchService;

    public SocioPatchController(ISocioPatchService socioPatchService) {
        this.socioPatchService = socioPatchService;
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SocioResponseDto> actualizarParcialmente(@PathVariable Long id,
                                                                   @Valid @RequestBody SocioPatchRequestDto dto) {
        return ResponseEntity.ok(socioPatchService.actualizarParcialmente(id, dto));
    }
}


package com.programacion4.unidad3ej1.feature.socio.controllers;

import com.programacion4.unidad3ej1.feature.socio.dtos.response.SocioResponseDto;
import com.programacion4.unidad3ej1.feature.socio.services.interfaces.ISocioGetService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/socios")
public class SocioGetController {

    private final ISocioGetService socioGetService;

    public SocioGetController(ISocioGetService socioGetService) {
        this.socioGetService = socioGetService;
    }

    @GetMapping
    public ResponseEntity<List<SocioResponseDto>> obtenerTodos() {
        return ResponseEntity.ok(socioGetService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SocioResponseDto> obtenerPorIdPath(@PathVariable Long id) {
        return ResponseEntity.ok(socioGetService.obtenerPorId(id));
    }

    @GetMapping("/by-id")
    public ResponseEntity<SocioResponseDto> obtenerPorIdQuery(@RequestParam("id") Long id) {
        return ResponseEntity.ok(socioGetService.obtenerPorId(id));
    }
}


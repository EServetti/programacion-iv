package com.programacion4.unidad3ej1.feature.socio.controllers;

import com.programacion4.unidad3ej1.feature.socio.services.interfaces.ISocioDeleteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/socios")
public class SocioDeleteController {

    private final ISocioDeleteService socioDeleteService;

    public SocioDeleteController(ISocioDeleteService socioDeleteService) {
        this.socioDeleteService = socioDeleteService;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        socioDeleteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}


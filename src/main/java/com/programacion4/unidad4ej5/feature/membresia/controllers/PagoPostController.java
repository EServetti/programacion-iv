package com.programacion4.unidad4ej5.feature.membresia.controllers;

import com.programacion4.unidad4ej5.feature.membresia.dtos.request.PagoRequestDto;
import com.programacion4.unidad4ej5.feature.membresia.dtos.response.PagoResponseDto;
import com.programacion4.unidad4ej5.feature.membresia.services.interfaces.IPagoCreateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pagos")
public class PagoPostController {
    IPagoCreateService pagoCreateService;

    public PagoPostController(IPagoCreateService service){
        this.pagoCreateService = service;
    }

    @PostMapping
    public ResponseEntity<PagoResponseDto> crearPago(@Valid @RequestBody PagoRequestDto dto){
        PagoResponseDto creado = pagoCreateService.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }
}

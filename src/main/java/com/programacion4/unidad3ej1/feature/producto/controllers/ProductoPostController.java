package com.programacion4.unidad3ej1.feature.producto.controllers;

import com.programacion4.unidad3ej1.feature.producto.dtos.request.ProductoCreateRequestDto;
import com.programacion4.unidad3ej1.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej1.feature.producto.services.interfaces.IProductoCreateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/productos")
public class ProductoPostController {
    private final IProductoCreateService productoCreateService;

    public ProductoPostController(IProductoCreateService productoCreateService) {
        this.productoCreateService = productoCreateService;
    }

    @PostMapping
    public ResponseEntity<ProductoResponseDto> create(@Valid @RequestBody ProductoCreateRequestDto productoCreateRequestDto) {
        ProductoResponseDto creado = productoCreateService.crear(productoCreateRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }
}

package com.programacion4.unidad3ej1.feature.producto.controllers;

import com.programacion4.unidad3ej1.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej1.feature.producto.services.interfaces.IProductoDeleteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/productos")
public class ProductoDeleteController {
    private final IProductoDeleteService productoDeleteService;

    public ProductoDeleteController(IProductoDeleteService productoDeleteService) {
        this.productoDeleteService = productoDeleteService;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> eliminar(@PathVariable Long id) {
        productoDeleteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

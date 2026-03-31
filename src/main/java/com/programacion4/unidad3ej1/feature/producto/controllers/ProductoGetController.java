package com.programacion4.unidad3ej1.feature.producto.controllers;

import com.programacion4.unidad3ej1.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej1.feature.producto.models.Producto;
import com.programacion4.unidad3ej1.feature.producto.services.interfaces.IProductoGetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoGetController {
    private final IProductoGetService productoGetService;

    public ProductoGetController(IProductoGetService productoGetService) {
        this.productoGetService = productoGetService;
    }

    @GetMapping
    public ResponseEntity<List<ProductoResponseDto>> obtenerTodos() {
        return ResponseEntity.ok(productoGetService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoGetService.obtenerPorId(id));
    }
}

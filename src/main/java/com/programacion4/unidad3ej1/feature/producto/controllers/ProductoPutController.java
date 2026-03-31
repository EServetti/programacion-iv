package com.programacion4.unidad3ej1.feature.producto.controllers;

import com.programacion4.unidad3ej1.feature.producto.dtos.request.ProductoUpdateRequestDto;
import com.programacion4.unidad3ej1.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej1.feature.producto.services.interfaces.IProductUpdateService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoPutController {
    private final IProductUpdateService productUpdateService;

    public ProductoPutController(IProductUpdateService productUpdateService) {
        this.productUpdateService = productUpdateService;
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> reemplazar(@PathVariable Long id,
                                                          @Valid @RequestBody ProductoUpdateRequestDto dto) {
        return ResponseEntity.ok(productUpdateService.reemplazar(id, dto));
    }
}

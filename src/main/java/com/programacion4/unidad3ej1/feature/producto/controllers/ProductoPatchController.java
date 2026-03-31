package com.programacion4.unidad3ej1.feature.producto.controllers;

import com.programacion4.unidad3ej1.feature.producto.dtos.request.ProductoPatchRequestDto;
import com.programacion4.unidad3ej1.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej1.feature.producto.services.interfaces.IProductoPatchInterface;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoPatchController {
    IProductoPatchInterface productoPatch;
    public ProductoPatchController(IProductoPatchInterface productoPatch) {
        this.productoPatch = productoPatch;
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> actualizarParcialmente (@PathVariable Long id,
                                                                       @RequestBody ProductoPatchRequestDto dto) {
        return ResponseEntity.ok(productoPatch.actualizarParcialmente(id, dto));
    }
}

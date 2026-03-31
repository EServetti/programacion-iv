package com.programacion4.unidad3ej1.feature.producto.services.interfaces;

import com.programacion4.unidad3ej1.feature.producto.dtos.request.ProductoCreateRequestDto;
import com.programacion4.unidad3ej1.feature.producto.dtos.response.ProductoResponseDto;

public interface IProductoCreateService {
    ProductoResponseDto crear(ProductoCreateRequestDto dto);
}

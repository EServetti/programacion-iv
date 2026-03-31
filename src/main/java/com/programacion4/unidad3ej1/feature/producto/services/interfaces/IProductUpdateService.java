package com.programacion4.unidad3ej1.feature.producto.services.interfaces;

import com.programacion4.unidad3ej1.feature.producto.dtos.request.ProductoUpdateRequestDto;
import com.programacion4.unidad3ej1.feature.producto.dtos.response.ProductoResponseDto;

public interface IProductUpdateService {

    ProductoResponseDto reemplazar(Long id, ProductoUpdateRequestDto dto);
}

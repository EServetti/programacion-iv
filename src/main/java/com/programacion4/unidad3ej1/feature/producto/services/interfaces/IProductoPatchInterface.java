package com.programacion4.unidad3ej1.feature.producto.services.interfaces;

import com.programacion4.unidad3ej1.feature.producto.dtos.request.ProductoPatchRequestDto;
import com.programacion4.unidad3ej1.feature.producto.dtos.response.ProductoResponseDto;

public interface IProductoPatchInterface {

    ProductoResponseDto actualizarParcialmente(Long id, ProductoPatchRequestDto productoPatchRequestDto);
}

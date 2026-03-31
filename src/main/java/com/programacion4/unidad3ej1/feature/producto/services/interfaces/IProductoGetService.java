package com.programacion4.unidad3ej1.feature.producto.services.interfaces;

import com.programacion4.unidad3ej1.feature.producto.dtos.response.ProductoResponseDto;

import java.util.List;

public interface IProductoGetService {

    List<ProductoResponseDto> obtenerTodos();

    ProductoResponseDto obtenerPorId(Long  id);
}

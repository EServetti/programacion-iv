package com.programacion4.unidad3ej1.feature.categoria.services.interfaces;

import com.programacion4.unidad3ej1.feature.categoria.dtos.response.CategoriaResponseDto;
import com.programacion4.unidad3ej1.feature.categoria.models.Categoria;

import java.util.List;
public interface ICategoriaGetService {
    public List<CategoriaResponseDto> obtenerTodos();

    public CategoriaResponseDto obtenerPorId(Long id);
}

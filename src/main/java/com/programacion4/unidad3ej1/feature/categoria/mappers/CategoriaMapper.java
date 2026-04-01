package com.programacion4.unidad3ej1.feature.categoria.mappers;

import com.programacion4.unidad3ej1.feature.categoria.dtos.response.CategoriaResponseDto;
import com.programacion4.unidad3ej1.feature.categoria.models.Categoria;
import org.springframework.stereotype.Component;

@Component
public class CategoriaMapper {
    public Categoria toEntity(CategoriaResponseDto categoriaResponseDto) {
        Categoria categoria = new Categoria();
        categoria.setId( categoriaResponseDto.getId() );
        categoria.setNombre( categoriaResponseDto.getNombre() );

        return categoria;
    }

    public CategoriaResponseDto toResponse (Categoria producto) {
        CategoriaResponseDto categoriaResponseDto = new CategoriaResponseDto();
        categoriaResponseDto.setId(producto.getId());
        categoriaResponseDto.setNombre(producto.getNombre());

        return  categoriaResponseDto;
    }
}

package com.programacion4.unidad3ej1.feature.producto.mappers;

import com.programacion4.unidad3ej1.feature.categoria.dtos.response.CategoriaResponseDto;
import com.programacion4.unidad3ej1.feature.categoria.mappers.CategoriaMapper;
import com.programacion4.unidad3ej1.feature.categoria.models.Categoria;
import com.programacion4.unidad3ej1.feature.categoria.services.interfaces.ICategoriaGetService;
import com.programacion4.unidad3ej1.feature.producto.dtos.request.ProductoCreateRequestDto;
import com.programacion4.unidad3ej1.feature.producto.dtos.request.ProductoPatchRequestDto;
import com.programacion4.unidad3ej1.feature.producto.dtos.request.ProductoUpdateRequestDto;
import com.programacion4.unidad3ej1.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej1.feature.producto.models.Producto;
import com.programacion4.unidad3ej1.feature.socio.dtos.request.SocioPatchRequestDto;
import com.programacion4.unidad3ej1.feature.socio.dtos.request.SocioUpdateRequestDto;
import com.programacion4.unidad3ej1.feature.socio.models.Socio;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {
    CategoriaMapper categoriaMapper;
    ICategoriaGetService categoriaGetService;

    public ProductoMapper(CategoriaMapper categoriaMapper, ICategoriaGetService categoriaGetService) {
        this.categoriaMapper = categoriaMapper;
        this.categoriaGetService = categoriaGetService;
    }

    public Producto toEntity (ProductoCreateRequestDto dto) {
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        producto.setIdCategoria(dto.getIdCategoria());
        producto.setEstaEliminado(dto.isEstaEliminado());


        return producto;
    }

    public void updateEntityFromDto(ProductoUpdateRequestDto dto, Producto producto) {
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        producto.setIdCategoria(dto.getIdCategoria());
        producto.setEstaEliminado(dto.isEstaEliminado());
    }

    public void patchEntityFromDto(ProductoPatchRequestDto dto, Producto producto) {
        if (dto.getNombre() != null) {
            producto.setNombre(dto.getNombre());
        }
        if (dto.getDescripcion() != null) {
            producto.setDescripcion(dto.getDescripcion());
        }
        if (dto.getPrecio() != null) {
            producto.setPrecio(dto.getPrecio());
        }
        if (dto.getStock() != null) {
            producto.setStock(dto.getStock());
        }
        if (dto.isEstaEliminado() != null)  {
            producto.setEstaEliminado(dto.isEstaEliminado());
        }
        if (dto.getIdCategoria() != null) {
            producto.setIdCategoria(dto.getIdCategoria());
        }
    }

    public ProductoResponseDto toResponse (Producto producto) {
        ProductoResponseDto productoResponseDto = new ProductoResponseDto();
        productoResponseDto.setId(producto.getId());
        productoResponseDto.setNombre(producto.getNombre());
        productoResponseDto.setDescripcion(producto.getDescripcion());
        productoResponseDto.setPrecio(producto.getPrecio());
        productoResponseDto.setStock(producto.getStock());
        productoResponseDto.setEstaEliminado(producto.isEstaEliminado());

        CategoriaResponseDto cat = categoriaGetService.obtenerPorId(producto.getIdCategoria());
        Categoria categoria = categoriaMapper.toEntity(cat);
        productoResponseDto.setCategoria(categoria);

        return  productoResponseDto;
    }
}

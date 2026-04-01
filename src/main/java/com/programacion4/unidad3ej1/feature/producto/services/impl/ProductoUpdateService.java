package com.programacion4.unidad3ej1.feature.producto.services.impl;

import com.programacion4.unidad3ej1.feature.categoria.mappers.CategoriaMapper;
import com.programacion4.unidad3ej1.feature.categoria.models.Categoria;
import com.programacion4.unidad3ej1.feature.categoria.services.interfaces.ICategoriaGetService;
import com.programacion4.unidad3ej1.feature.producto.dtos.request.ProductoUpdateRequestDto;
import com.programacion4.unidad3ej1.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej1.feature.producto.mappers.ProductoMapper;
import com.programacion4.unidad3ej1.feature.producto.models.Producto;
import com.programacion4.unidad3ej1.feature.producto.repositories.ProductoRepository;
import com.programacion4.unidad3ej1.feature.producto.services.interfaces.IProductUpdateService;
import com.programacion4.unidad3ej1.shared.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductoUpdateService implements IProductUpdateService {
    CategoriaMapper categoriaMapper;
    ICategoriaGetService categoriaGetService;
    ProductoRepository productoRepository;
    ProductoMapper productoMapper;

    public ProductoUpdateService(ProductoRepository productoRepository, ProductoMapper productoMapper,  CategoriaMapper categoriaMapper, ICategoriaGetService categoriaGetService) {
        this.productoRepository = productoRepository;
        this.productoMapper = productoMapper;
        this.categoriaMapper = categoriaMapper;
        this.categoriaGetService = categoriaGetService;
    }

    @Override
    @Transactional
    public ProductoResponseDto reemplazar(Long id, ProductoUpdateRequestDto dto) {
        Categoria categoria = categoriaMapper.toEntity(categoriaGetService.obtenerPorId(dto.getIdCategoria()));
        if (categoria == null) {
            throw new NotFoundException("Categoria no encontrada");
        }
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        productoMapper.updateEntityFromDto(dto, producto);
        Producto guardado = productoRepository.save(producto);
        return productoMapper.toResponse(guardado);
    }
}

package com.programacion4.unidad3ej1.feature.producto.services.impl;

import com.programacion4.unidad3ej1.feature.categoria.mappers.CategoriaMapper;
import com.programacion4.unidad3ej1.feature.categoria.models.Categoria;
import com.programacion4.unidad3ej1.feature.categoria.services.interfaces.ICategoriaGetService;
import com.programacion4.unidad3ej1.feature.producto.dtos.request.ProductoPatchRequestDto;
import com.programacion4.unidad3ej1.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej1.feature.producto.mappers.ProductoMapper;
import com.programacion4.unidad3ej1.feature.producto.models.Producto;
import com.programacion4.unidad3ej1.feature.producto.repositories.ProductoRepository;
import com.programacion4.unidad3ej1.feature.producto.services.interfaces.IProductoPatchInterface;
import com.programacion4.unidad3ej1.shared.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductoPatchService implements IProductoPatchInterface {
    private final ICategoriaGetService categoriaGetService;
    private final CategoriaMapper categoriaMapper;
    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;

    public ProductoPatchService(ProductoRepository productoRepository, ProductoMapper productoMapper, ICategoriaGetService categoriaGetService, CategoriaMapper categoriaMapper) {
        this.productoRepository = productoRepository;
        this.productoMapper = productoMapper;
        this.categoriaGetService = categoriaGetService;
        this.categoriaMapper = categoriaMapper;
    }

    @Override
    @Transactional
    public ProductoResponseDto actualizarParcialmente(Long id, ProductoPatchRequestDto dto) {
        Categoria categoria = categoriaMapper.toEntity(categoriaGetService.obtenerPorId(dto.getIdCategoria()));
        if (categoria == null) {
            throw new NotFoundException("Categoria no encontrada");
        }
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        productoMapper.patchEntityFromDto(dto, producto);
        Producto guardado = productoRepository.save(producto);
        return productoMapper.toResponse(guardado);
    }
}

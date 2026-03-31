package com.programacion4.unidad3ej1.feature.producto.services.impl;

import com.programacion4.unidad3ej1.feature.producto.dtos.request.ProductoCreateRequestDto;
import com.programacion4.unidad3ej1.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej1.feature.producto.mappers.ProductoMapper;
import com.programacion4.unidad3ej1.feature.producto.models.Producto;
import com.programacion4.unidad3ej1.feature.producto.repositories.ProductoRepository;
import com.programacion4.unidad3ej1.feature.producto.services.interfaces.IProductoCreateService;
import com.programacion4.unidad3ej1.shared.exception.ConflictException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductoCreateService implements IProductoCreateService {
    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;

    public ProductoCreateService(ProductoRepository productoRepository, ProductoMapper productoMapper) {
        this.productoRepository = productoRepository;
        this.productoMapper = productoMapper;
    }

    private String capitalizar(String texto) {
        if (texto == null || texto.isBlank()) return texto;
        return texto.substring(0, 1).toUpperCase() + texto.substring(1).toLowerCase();
    }
    @Override
    @Transactional
    public ProductoResponseDto crear(ProductoCreateRequestDto dto) {
        Producto producto = productoMapper.toEntity(dto);
        Producto productoExistente = productoRepository.findByNombre(dto.getNombre());
        if (productoExistente != null) {
            throw new ConflictException("El producto ya existe");
        }
        // Capitalizar nombre y descripcion antes de guardar
        producto.setNombre(capitalizar(dto.getNombre()));
        producto.setDescripcion(capitalizar(dto.getDescripcion()));

        Producto guardado = productoRepository.save(producto);
        return productoMapper.toResponse(guardado);
    }
}

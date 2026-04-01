package com.programacion4.unidad3ej1.feature.producto.services.impl;

import com.programacion4.unidad3ej1.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej1.feature.producto.mappers.ProductoMapper;
import com.programacion4.unidad3ej1.feature.producto.models.Producto;
import com.programacion4.unidad3ej1.feature.producto.repositories.ProductoRepository;
import com.programacion4.unidad3ej1.feature.producto.services.interfaces.IProductoGetService;
import com.programacion4.unidad3ej1.feature.socio.models.Socio;
import com.programacion4.unidad3ej1.shared.exception.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.StreamSupport;

@Service
public class ProductoGetService implements IProductoGetService {
    private ProductoRepository productoRepository;
    private ProductoMapper productoMapper;

    public ProductoGetService(ProductoRepository productoRepository, ProductoMapper productoMapper) {
        this.productoRepository = productoRepository;
        this.productoMapper = productoMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponseDto> obtenerTodos() {
        return StreamSupport.stream(productoRepository.findAll().spliterator(), false)
                .map(productoMapper::toResponse)
                //Devolver solo productos no eliminados
                .filter(p -> p.isEstaEliminado() == false)
                .toList();
    }

    @Override
    @Transactional
    public ProductoResponseDto obtenerPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        if (producto.isEstaEliminado() == false) {
            return productoMapper.toResponse(producto);
        } else {
            throw new NotFoundException("Producto no encontrado");
        }
    }
}

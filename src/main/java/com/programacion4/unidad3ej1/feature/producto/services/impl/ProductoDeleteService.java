package com.programacion4.unidad3ej1.feature.producto.services.impl;

import com.programacion4.unidad3ej1.feature.producto.repositories.ProductoRepository;
import com.programacion4.unidad3ej1.feature.producto.services.interfaces.IProductoDeleteService;
import com.programacion4.unidad3ej1.shared.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductoDeleteService implements IProductoDeleteService {
    ProductoRepository productoRepository;

    public ProductoDeleteService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new NotFoundException("Producto no encontrado");
        }
        this.productoRepository.deleteById(id);
    }
}

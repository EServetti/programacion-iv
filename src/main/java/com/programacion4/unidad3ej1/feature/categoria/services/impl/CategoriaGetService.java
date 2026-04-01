package com.programacion4.unidad3ej1.feature.categoria.services.impl;

import com.programacion4.unidad3ej1.feature.categoria.dtos.response.CategoriaResponseDto;
import com.programacion4.unidad3ej1.feature.categoria.mappers.CategoriaMapper;
import com.programacion4.unidad3ej1.feature.categoria.models.Categoria;
import com.programacion4.unidad3ej1.feature.categoria.repositories.CategoriaRepository;
import com.programacion4.unidad3ej1.feature.categoria.services.interfaces.ICategoriaGetService;
import com.programacion4.unidad3ej1.feature.producto.models.Producto;
import com.programacion4.unidad3ej1.shared.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.StreamSupport;

@Service
public class CategoriaGetService implements ICategoriaGetService {
    CategoriaRepository categoriaRepository;
    CategoriaMapper categoriaMapper;

    public CategoriaGetService(CategoriaRepository categoriaRepository, CategoriaMapper categoriaMapper) {
        this.categoriaRepository = categoriaRepository;
        this.categoriaMapper = categoriaMapper;
    }

    @Override
    @Transactional
    public List<CategoriaResponseDto> obtenerTodos() {
        return StreamSupport.stream(categoriaRepository.findAll().spliterator(), false)
                .map(categoriaMapper::toResponse)
                .toList();
    }
    
    @Override
    @Transactional
    public CategoriaResponseDto obtenerPorId(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Categoria no encontrada"));
        return categoriaMapper.toResponse(categoria);
    }
}

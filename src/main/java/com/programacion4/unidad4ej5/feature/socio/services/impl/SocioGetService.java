package com.programacion4.unidad4ej5.feature.socio.services.impl;

import com.programacion4.unidad4ej5.feature.socio.dtos.response.SocioResponseDto;
import com.programacion4.unidad4ej5.feature.socio.mappers.SocioMapper;
import com.programacion4.unidad4ej5.feature.socio.models.Socio;
import com.programacion4.unidad4ej5.feature.socio.repositories.SocioRepository;
import com.programacion4.unidad4ej5.feature.socio.services.interfaces.ISocioGetService;
import com.programacion4.unidad4ej5.shared.exception.NotFoundException;
import java.util.List;
import java.util.stream.StreamSupport;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SocioGetService implements ISocioGetService {

    private final SocioRepository socioRepository;
    private final SocioMapper socioMapper;

    public SocioGetService(SocioRepository socioRepository, SocioMapper socioMapper) {
        this.socioRepository = socioRepository;
        this.socioMapper = socioMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<SocioResponseDto> obtenerTodos() {
        return StreamSupport.stream(socioRepository.findAll().spliterator(), false)
                .map(socioMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SocioResponseDto obtenerPorId(Long id) {
        Socio socio = socioRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Socio no encontrado"));
        return socioMapper.toResponseDto(socio);
    }
}


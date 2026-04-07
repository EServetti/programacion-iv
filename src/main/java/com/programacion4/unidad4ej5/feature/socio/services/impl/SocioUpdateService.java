package com.programacion4.unidad4ej5.feature.socio.services.impl;

import com.programacion4.unidad4ej5.feature.socio.dtos.request.SocioUpdateRequestDto;
import com.programacion4.unidad4ej5.feature.socio.dtos.response.SocioResponseDto;
import com.programacion4.unidad4ej5.feature.socio.mappers.SocioMapper;
import com.programacion4.unidad4ej5.feature.socio.models.Socio;
import com.programacion4.unidad4ej5.feature.socio.repositories.SocioRepository;
import com.programacion4.unidad4ej5.feature.socio.services.interfaces.ISocioUpdateService;
import com.programacion4.unidad4ej5.shared.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SocioUpdateService implements ISocioUpdateService {

    private final SocioRepository socioRepository;
    private final SocioMapper socioMapper;

    public SocioUpdateService(SocioRepository socioRepository, SocioMapper socioMapper) {
        this.socioRepository = socioRepository;
        this.socioMapper = socioMapper;
    }

    @Override
    @Transactional
    public SocioResponseDto reemplazar(Long id, SocioUpdateRequestDto dto) {
        Socio socio = socioRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Socio no encontrado"));
        socioMapper.updateEntityFromDto(dto, socio);
        Socio guardado = socioRepository.save(socio);
        return socioMapper.toResponseDto(guardado);
    }
}


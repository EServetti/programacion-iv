package com.programacion4.unidad3ej1.feature.socio.services.impl;

import com.programacion4.unidad3ej1.feature.socio.dtos.request.SocioPatchRequestDto;
import com.programacion4.unidad3ej1.feature.socio.dtos.response.SocioResponseDto;
import com.programacion4.unidad3ej1.feature.socio.mappers.SocioMapper;
import com.programacion4.unidad3ej1.feature.socio.models.Socio;
import com.programacion4.unidad3ej1.feature.socio.repositories.SocioRepository;
import com.programacion4.unidad3ej1.feature.socio.services.interfaces.ISocioPatchService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class SocioPatchService implements ISocioPatchService {

    private final SocioRepository socioRepository;
    private final SocioMapper socioMapper;

    public SocioPatchService(SocioRepository socioRepository, SocioMapper socioMapper) {
        this.socioRepository = socioRepository;
        this.socioMapper = socioMapper;
    }

    @Override
    @Transactional
    public SocioResponseDto actualizarParcialmente(Long id, SocioPatchRequestDto dto) {
        Socio socio = socioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Socio no encontrado"));
        socioMapper.patchEntityFromDto(dto, socio);
        Socio guardado = socioRepository.save(socio);
        return socioMapper.toResponseDto(guardado);
    }
}


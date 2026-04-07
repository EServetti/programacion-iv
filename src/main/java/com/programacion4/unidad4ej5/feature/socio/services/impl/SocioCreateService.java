package com.programacion4.unidad4ej5.feature.socio.services.impl;

import com.programacion4.unidad4ej5.feature.socio.dtos.request.SocioCreateRequestDto;
import com.programacion4.unidad4ej5.feature.socio.dtos.response.SocioResponseDto;
import com.programacion4.unidad4ej5.feature.socio.mappers.SocioMapper;
import com.programacion4.unidad4ej5.feature.socio.models.Socio;
import com.programacion4.unidad4ej5.feature.socio.repositories.SocioRepository;
import com.programacion4.unidad4ej5.feature.socio.services.interfaces.ISocioCreateService;
import com.programacion4.unidad4ej5.shared.exception.CustomException;
import com.programacion4.unidad4ej5.shared.utils.AgeCalculator;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SocioCreateService implements ISocioCreateService {

    private final SocioRepository socioRepository;
    private final SocioMapper socioMapper;

    public SocioCreateService(SocioRepository socioRepository, SocioMapper socioMapper) {
        this.socioRepository = socioRepository;
        this.socioMapper = socioMapper;
    }

    @Override
    @Transactional
    public SocioResponseDto crear(SocioCreateRequestDto dto) {
        if(AgeCalculator.calculateAge(dto.getFechaNacimiento()) < 18) {
            throw new CustomException("El usuario debe tener al menos 18 años", HttpStatus.BAD_REQUEST) {
            };
        }
        Socio socio = socioMapper.toEntity(dto);
        Socio guardado = socioRepository.save(socio);
        return socioMapper.toResponseDto(guardado);
    }
}


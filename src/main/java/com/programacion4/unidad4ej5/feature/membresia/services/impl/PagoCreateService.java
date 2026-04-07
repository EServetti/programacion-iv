package com.programacion4.unidad4ej5.feature.membresia.services.impl;

import com.programacion4.unidad4ej5.feature.membresia.dtos.request.PagoRequestDto;
import com.programacion4.unidad4ej5.feature.membresia.dtos.response.PagoResponseDto;
import com.programacion4.unidad4ej5.feature.membresia.mappers.PagoMapper;
import com.programacion4.unidad4ej5.feature.membresia.model.Pago;
import com.programacion4.unidad4ej5.feature.membresia.repositories.PagoRepository;
import com.programacion4.unidad4ej5.feature.membresia.services.interfaces.IPagoCreateService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PagoCreateService implements IPagoCreateService {
    PagoRepository pagoRepository;
    PagoMapper pagoMapper;

    public PagoCreateService(PagoRepository pagoRepository, PagoMapper pagoMapper) {
        this.pagoRepository = pagoRepository;
        this.pagoMapper = pagoMapper;
    }

    @Override
    @Transactional
    public PagoResponseDto crear(PagoRequestDto dto) {
        Pago pago = pagoMapper.toEntity(dto);
        Pago guardado = pagoRepository.save(pago);
        return pagoMapper.toResponseDto(guardado);
    }
}

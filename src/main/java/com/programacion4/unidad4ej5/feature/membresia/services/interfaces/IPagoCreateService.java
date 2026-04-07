package com.programacion4.unidad4ej5.feature.membresia.services.interfaces;

import com.programacion4.unidad4ej5.feature.membresia.dtos.request.PagoRequestDto;
import com.programacion4.unidad4ej5.feature.membresia.dtos.response.PagoResponseDto;

public interface IPagoCreateService {
    PagoResponseDto crear(PagoRequestDto dto);
}

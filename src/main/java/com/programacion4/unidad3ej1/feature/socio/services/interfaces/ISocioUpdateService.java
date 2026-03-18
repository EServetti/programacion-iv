package com.programacion4.unidad3ej1.feature.socio.services.interfaces;

import com.programacion4.unidad3ej1.feature.socio.dtos.request.SocioUpdateRequestDto;
import com.programacion4.unidad3ej1.feature.socio.dtos.response.SocioResponseDto;

public interface ISocioUpdateService {

    SocioResponseDto reemplazar(Long id, SocioUpdateRequestDto dto);
}


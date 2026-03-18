package com.programacion4.unidad3ej1.feature.socio.services.interfaces;

import com.programacion4.unidad3ej1.feature.socio.dtos.request.SocioCreateRequestDto;
import com.programacion4.unidad3ej1.feature.socio.dtos.response.SocioResponseDto;

public interface ISocioCreateService {

    SocioResponseDto crear(SocioCreateRequestDto dto);
}


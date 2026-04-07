package com.programacion4.unidad4ej5.feature.socio.services.interfaces;

import com.programacion4.unidad4ej5.feature.socio.dtos.request.SocioPatchRequestDto;
import com.programacion4.unidad4ej5.feature.socio.dtos.response.SocioResponseDto;

public interface ISocioPatchService {

    SocioResponseDto actualizarParcialmente(Long id, SocioPatchRequestDto dto);
}


package com.programacion4.unidad3ej1.feature.socio.services.interfaces;

import com.programacion4.unidad3ej1.feature.socio.dtos.response.SocioResponseDto;
import java.util.List;

public interface ISocioGetService {

    List<SocioResponseDto> obtenerTodos();

    SocioResponseDto obtenerPorId(Long id);
}


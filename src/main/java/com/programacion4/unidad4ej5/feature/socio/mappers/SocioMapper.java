package com.programacion4.unidad4ej5.feature.socio.mappers;

import com.programacion4.unidad4ej5.feature.socio.dtos.request.SocioCreateRequestDto;
import com.programacion4.unidad4ej5.feature.socio.dtos.request.SocioPatchRequestDto;
import com.programacion4.unidad4ej5.feature.socio.dtos.request.SocioUpdateRequestDto;
import com.programacion4.unidad4ej5.feature.socio.dtos.response.SocioResponseDto;
import com.programacion4.unidad4ej5.feature.socio.models.Socio;
import org.springframework.stereotype.Component;

@Component
public class SocioMapper {

    public Socio toEntity(SocioCreateRequestDto dto) {
        Socio socio = new Socio();
        socio.setNombre(dto.getNombre());
        socio.setApellido(dto.getApellido());
        socio.setEmail(dto.getEmail());
        socio.setEmail(dto.getEmail());
        socio.setFechaNacimiento(dto.getFechaNacimiento());
        return socio;
    }

    public void updateEntityFromDto(SocioUpdateRequestDto dto, Socio socio) {
        socio.setNombre(dto.getNombre());
        socio.setApellido(dto.getApellido());
        socio.setFechaNacimiento(dto.getFechaNacimiento());
        if (dto.getFotoUrl() != null) {
            socio.setFotoUrl(dto.getFotoUrl());
        }
        if (dto.getAlias() != null) {
            socio.setAlias(dto.getAlias());
        }
    }

    public void patchEntityFromDto(SocioPatchRequestDto dto, Socio socio) {
        if (dto.getNombre() != null) {
            socio.setNombre(dto.getNombre());
        }
        if (dto.getApellido() != null) {
            socio.setApellido(dto.getApellido());
        }
        if (dto.getFechaNacimiento() != null) {
            socio.setFechaNacimiento(dto.getFechaNacimiento());
        }
    }

    public SocioResponseDto toResponseDto(Socio socio) {
        SocioResponseDto dto = new SocioResponseDto();
        dto.setId(socio.getId());
        dto.setNombre(socio.getNombre());
        dto.setApellido(socio.getApellido());
        dto.setEmail(socio.getEmail());
        dto.setDni(socio.getDni());
        dto.setFechaNacimiento(socio.getFechaNacimiento());
        return dto;
    }
}


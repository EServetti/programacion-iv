package com.programacion4.unidad3ej1.feature.socio.services.impl;

import com.programacion4.unidad3ej1.feature.socio.repositories.SocioRepository;
import com.programacion4.unidad3ej1.feature.socio.services.interfaces.ISocioDeleteService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class SocioDeleteService implements ISocioDeleteService {

    private final SocioRepository socioRepository;

    public SocioDeleteService(SocioRepository socioRepository) {
        this.socioRepository = socioRepository;
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!socioRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Socio no encontrado");
        }
        socioRepository.deleteById(id);
    }
}


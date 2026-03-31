package com.programacion4.unidad3ej1.feature.socio.services.impl;

import com.programacion4.unidad3ej1.feature.socio.repositories.SocioRepository;
import com.programacion4.unidad3ej1.feature.socio.services.interfaces.ISocioDeleteService;
import com.programacion4.unidad3ej1.shared.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
            throw new NotFoundException("Socio no encontrado");
        }
        socioRepository.deleteById(id);
    }
}


package com.programacion4.unidad3ej1.feature.socio.repositories;

import com.programacion4.unidad3ej1.feature.socio.models.Socio;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SocioRepository extends CrudRepository<Socio, Long> {
}


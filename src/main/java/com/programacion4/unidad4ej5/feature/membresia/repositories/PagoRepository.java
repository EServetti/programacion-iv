package com.programacion4.unidad4ej5.feature.membresia.repositories;

import com.programacion4.unidad4ej5.feature.membresia.model.Pago;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PagoRepository extends CrudRepository<Pago, Long> {
}

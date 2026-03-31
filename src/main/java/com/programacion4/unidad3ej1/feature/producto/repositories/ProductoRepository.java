package com.programacion4.unidad3ej1.feature.producto.repositories;

import com.programacion4.unidad3ej1.feature.producto.models.Producto;
import org.springframework.data.repository.CrudRepository;

public interface ProductoRepository extends CrudRepository<Producto, Long> {
    public Producto findByNombre(String nombre);
}

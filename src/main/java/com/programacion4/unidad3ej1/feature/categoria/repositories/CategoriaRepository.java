package com.programacion4.unidad3ej1.feature.categoria.repositories;

import com.programacion4.unidad3ej1.feature.categoria.models.Categoria;
import org.springframework.data.repository.CrudRepository;

public interface CategoriaRepository extends CrudRepository<Categoria, Long> {
}

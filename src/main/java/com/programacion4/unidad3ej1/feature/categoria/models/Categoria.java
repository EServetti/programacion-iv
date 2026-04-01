package com.programacion4.unidad3ej1.feature.categoria.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter
    private Long id;
    @Getter
    @Setter
    private String nombre;

    public Categoria() {}

    public Long getId() {
        return id;
    }
}

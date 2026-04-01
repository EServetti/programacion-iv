package com.programacion4.unidad3ej1.feature.producto.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;

@Getter
@Entity
@Table(name = "productos")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String nombre;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Setter
    private String descripcion;
    @Setter
    private float precio;
    @Setter
    private int stock;
    @Setter
    private Long idCategoria;
    @Setter
    private boolean estaEliminado;

    public Producto() {
    }

}

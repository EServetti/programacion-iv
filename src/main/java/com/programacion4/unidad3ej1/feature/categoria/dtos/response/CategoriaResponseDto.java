package com.programacion4.unidad3ej1.feature.categoria.dtos.response;

public class CategoriaResponseDto {
    private Long id;
    private String nombre;

    public CategoriaResponseDto() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

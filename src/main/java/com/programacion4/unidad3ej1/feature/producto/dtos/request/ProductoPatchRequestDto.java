package com.programacion4.unidad3ej1.feature.producto.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductoPatchRequestDto {
    private String nombre;
    private String descripcion;
    private Float precio;
    private Integer stock = 1;
    private Long idCategoria;
    private Boolean estaEliminado = false;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Float getPrecio() {
        return precio;
    }

    public Integer getStock() {
        return stock;
    }

    public Long getIdCategoria() {
        return idCategoria;
    }

    public Boolean isEstaEliminado() {
        return estaEliminado;
    }

}

package com.programacion4.unidad3ej1.feature.producto.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductoCreateRequestDto {
    @NotBlank(message = "Debes ingresar el nombre del producto")
    private String nombre;
    private String descripcion;
    @NotNull(message = "Debes ingresar el precio del producto")
    private float precio;
    private int stock = 1;
    @NotNull(message = "Debes ingresar el id de la categoria")
    private Long idCategoria;
    private boolean estaEliminado = false;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public float getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public Long getIdCategoria() {
        return idCategoria;
    }

    public boolean isEstaEliminado() {
        return estaEliminado;
    }
}

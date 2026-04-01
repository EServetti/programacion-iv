package com.programacion4.unidad3ej1.feature.producto.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductoUpdateRequestDto {
    @NotBlank(message = "Debes ingresar el nombre del producto")
    private String nombre;
    private String descripcion;
    @NotNull(message = "Debes ingresar el precio del producto")
    private Float precio;
    private int stock = 1;
    @NotNull(message = "Debes ingresar el id de categoria del producto")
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

    public boolean isEstaEliminado() {
        return estaEliminado;
    }

    public Long getIdCategoria() {
        return idCategoria;
    }
}


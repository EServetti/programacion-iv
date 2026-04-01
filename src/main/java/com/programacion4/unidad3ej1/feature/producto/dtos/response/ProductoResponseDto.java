package com.programacion4.unidad3ej1.feature.producto.dtos.response;

import com.programacion4.unidad3ej1.feature.categoria.models.Categoria;

public class ProductoResponseDto {
    private Long id;
    private String nombre;
    private String descripcion;
    private float precio;
    private int stock;
    private Categoria categoria;
    private boolean estaEliminado;

    public ProductoResponseDto() {
    }

    public void setEstaEliminado(boolean estaEliminado) {
        this.estaEliminado = estaEliminado;
    }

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

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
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

    public Categoria getCategoria() {
        return categoria;
    }

    public boolean isEstaEliminado() {
        return estaEliminado;
    }
}

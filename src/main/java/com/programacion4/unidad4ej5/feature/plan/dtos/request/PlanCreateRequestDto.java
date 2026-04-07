package com.programacion4.unidad4ej5.feature.plan.dtos.request;

import jakarta.validation.constraints.*;

import java.util.List;

public class PlanCreateRequestDto {
    @NotBlank(message = "Debe ingresar objetivo")
    @Size(min = 10, max = 200)
    private String objetivo;
    @NotNull(message = "Debe ingresar frecuencia")
    @Min(1)
    @Max(7)
    private Integer frecuencia;
    @NotNull(message = "Debe ingresar pesoInicial")
    @Min(30)
    @Max(250)
    private Float pesoInicial;
    @NotNull(message = "Debe ingresar altura")
    @DecimalMin(value = "1.0")
    @DecimalMax(value = "2.5")
    private Float alturaInicial;
    @NotEmpty(message = "La lista de ejercicios no puede estar vacia")
    @Size(min = 3, max = 20)
    private List<String> ejercicios;

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public List<String> getEjercicios() {
        return ejercicios;
    }

    public void setEjercicios(List<String> ejercicios) {
        this.ejercicios = ejercicios;
    }

    public Float getAlturaInicial() {
        return alturaInicial;
    }

    public void setAlturaInicial(Float alturaInicial) {
        this.alturaInicial = alturaInicial;
    }

    public Float getPesoInicial() {
        return pesoInicial;
    }

    public void setPesoInicial(Float pesoInicial) {
        this.pesoInicial = pesoInicial;
    }

    public Integer getFrecuencia() {
        return frecuencia;
    }

    public void setFrecuencia(Integer frecuencia) {
        this.frecuencia = frecuencia;
    }
}

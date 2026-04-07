package com.programacion4.unidad4ej5.feature.plan.dtos.response;

import java.util.List;

public class PlanResponseDto {
    private String objetivo;
    private Integer frecuencia;
    private Float pesoInicial;
    private Float alturaInicial;
    private List<String> ejercicios;
    public PlanResponseDto() {}

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public Integer getFrecuencia() {
        return frecuencia;
    }

    public void setFrecuencia(Integer frecuencia) {
        this.frecuencia = frecuencia;
    }

    public Float getPesoInicial() {
        return pesoInicial;
    }

    public void setPesoInicial(Float pesoInicial) {
        this.pesoInicial = pesoInicial;
    }

    public Float getAlturaInicial() {
        return alturaInicial;
    }

    public void setAlturaInicial(Float alturaInicial) {
        this.alturaInicial = alturaInicial;
    }

    public List<String> getEjercicios() {
        return ejercicios;
    }

    public void setEjercicios(List<String> ejercicios) {
        this.ejercicios = ejercicios;
    }
}

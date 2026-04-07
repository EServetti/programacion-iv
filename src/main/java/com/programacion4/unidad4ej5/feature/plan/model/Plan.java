package com.programacion4.unidad4ej5.feature.plan.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "planes")
public class Plan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String objetivo;
    private Integer frecuencia;
    private Float pesoInicial;
    private Float alturaInicial;

    @ElementCollection
    @CollectionTable(name = "plan_ejercicios", joinColumns = @JoinColumn(name = "plan_id"))
    @Column(name = "ejercicio")
    private List<String> ejercicios;

    public Plan() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

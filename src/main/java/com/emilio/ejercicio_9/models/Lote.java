package com.emilio.ejercicio_9.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "lotes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Lote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer numero;

    @Column(nullable = false)
    private Double superficie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "campo_id", nullable = false)
    private Campo campo;

    @OneToMany(mappedBy = "lote", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Suelo> suelos = new ArrayList<>();

    @OneToMany(mappedBy = "lote", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Siembra> siembras = new ArrayList<>();

    public Lote(Integer numero, Double superficie) {
        this.numero = numero;
        this.superficie = superficie;
    }

    // Métodos auxiliares
    public void addSuelo(Suelo suelo) {
        suelos.add(suelo);
        suelo.setLote(this);
    }

    public void removeSuelo(Suelo suelo) {
        suelos.remove(suelo);
        suelo.setLote(null);
    }

    public void addSiembra(Siembra siembra) {
        siembras.add(siembra);
        siembra.setLote(this);
    }

    public void removeSiembra(Siembra siembra) {
        siembras.remove(siembra);
        siembra.setLote(null);
    }
}

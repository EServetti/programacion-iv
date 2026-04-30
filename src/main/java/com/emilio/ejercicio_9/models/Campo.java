package com.emilio.ejercicio_9.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "campos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Campo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(name = "hectareas_totales", nullable = false)
    private Double hectareasTotales;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "productor_id", nullable = false)
    private Productor productor;

    @OneToMany(mappedBy = "campo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Lote> lotes = new ArrayList<>();

    public Campo(String nombre, Double hectareasTotales) {
        this.nombre = nombre;
        this.hectareasTotales = hectareasTotales;
    }

    // Métodos auxiliares
    public void addLote(Lote lote) {
        lotes.add(lote);
        lote.setCampo(this);
    }

    public void removeLote(Lote lote) {
        lotes.remove(lote);
        lote.setCampo(null);
    }
}

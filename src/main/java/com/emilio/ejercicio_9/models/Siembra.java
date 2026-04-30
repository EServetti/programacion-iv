package com.emilio.ejercicio_9.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "siembras")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Siembra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(nullable = false)
    private String estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id", nullable = false)
    private Lote lote;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cultivo_id", nullable = false)
    private Cultivo cultivo;

    @ManyToMany
    @JoinTable(
        name = "siembra_agroquimico",
        joinColumns = @JoinColumn(name = "siembra_id"),
        inverseJoinColumns = @JoinColumn(name = "agroquimico_id")
    )
    private List<Agroquimico> agroquimicos = new ArrayList<>();

    public Siembra(LocalDate fechaInicio, String estado) {
        this.fechaInicio = fechaInicio;
        this.estado = estado;
    }

    // Métodos auxiliares
    public void addAgroquimico(Agroquimico agroquimico) {
        agroquimicos.add(agroquimico);
        agroquimico.getSiembras().add(this);
    }

    public void removeAgroquimico(Agroquimico agroquimico) {
        agroquimicos.remove(agroquimico);
        agroquimico.getSiembras().remove(this);
    }
}

package com.emilio.ejercicio_9.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cultivos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cultivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(name = "tipo_grano", nullable = false)
    private String tipoGrano;

    @OneToMany(mappedBy = "cultivo")
    private List<Siembra> siembras = new ArrayList<>();

    public Cultivo(String nombre, String tipoGrano) {
        this.nombre = nombre;
        this.tipoGrano = tipoGrano;
    }
}

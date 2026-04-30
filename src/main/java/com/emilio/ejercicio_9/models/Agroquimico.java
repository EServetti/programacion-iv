package com.emilio.ejercicio_9.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "agroquimicos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Agroquimico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String composicion;

    @ManyToMany(mappedBy = "agroquimicos")
    private List<Siembra> siembras = new ArrayList<>();

    public Agroquimico(String nombre, String composicion) {
        this.nombre = nombre;
        this.composicion = composicion;
    }
}

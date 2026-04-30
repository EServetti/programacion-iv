package com.emilio.ejercicio_9.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "productores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Productor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false, unique = true)
    private String cuit;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "perfil_productor_id", referencedColumnName = "id")
    private PerfilProductor perfilProductor;

    @OneToMany(mappedBy = "productor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Campo> campos = new ArrayList<>();

    public Productor(String nombre, String cuit) {
        this.nombre = nombre;
        this.cuit = cuit;
    }

    // Métodos auxiliares
    public void addCampo(Campo campo) {
        campos.add(campo);
        campo.setProductor(this);
    }

    public void removeCampo(Campo campo) {
        campos.remove(campo);
        campo.setProductor(null);
    }
}
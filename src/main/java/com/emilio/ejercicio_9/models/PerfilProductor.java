package com.emilio.ejercicio_9.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "perfiles_productores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PerfilProductor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "contacto_emergencia")
    private String contactoEmergencia;

    @Column(columnDefinition = "TEXT")
    private String observaciones;

    @OneToOne(mappedBy = "perfilProductor")
    private Productor productor;

    public PerfilProductor(String contactoEmergencia, String observaciones) {
        this.contactoEmergencia = contactoEmergencia;
        this.observaciones = observaciones;
    }
}

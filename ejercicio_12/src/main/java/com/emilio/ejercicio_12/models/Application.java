package com.emilio.ejercicio_12.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    public Application() {
    }

    public Application(String name, String description, String email) {
        this.name = name;
        this.description = description;
        this.email = email;
    }

    @Column(nullable = false)
    private String name;

    @Column
    private String description;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false, unique = true, updatable = false)
    private UUID apiKey;
}

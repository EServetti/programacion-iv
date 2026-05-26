package com.emilio.ejercicio_12.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "app_log")
@Getter
@Setter
public class Log {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 1000)
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LogLevel logLevel;

    @Column(nullable = false)
    private UUID appId;

    @Column(nullable = false, updatable = false)
    private LocalDateTime timestamp;

    public Log() {
    }

    public Log(String message, LogLevel logLevel, UUID appId) {
        this.message = message;
        this.logLevel = logLevel;
        this.appId = appId;
    }

    @PrePersist
    protected void onCreate() {
        this.timestamp = LocalDateTime.now();
    }
}

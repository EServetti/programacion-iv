package com.emilio.ejercicio_12.dto;

import com.emilio.ejercicio_12.models.LogLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class LogRequest {

    @NotBlank(message = "El mensaje es obligatorio")
    @Size(max = 1000, message = "El mensaje no puede superar 1000 caracteres")
    private String message;

    @NotNull(message = "El logLevel es obligatorio")
    private LogLevel logLevel;

    @NotNull(message = "El appId es obligatorio")
    private UUID appId;
}

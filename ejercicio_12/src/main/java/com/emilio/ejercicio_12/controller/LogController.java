package com.emilio.ejercicio_12.controller;

import com.emilio.ejercicio_12.config.OpenApiConfig;
import com.emilio.ejercicio_12.dto.LogRequest;
import com.emilio.ejercicio_12.exceptions.InvalidApiKeyException;
import com.emilio.ejercicio_12.models.Application;
import com.emilio.ejercicio_12.models.Log;
import com.emilio.ejercicio_12.services.LogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/log")
@Tag(name = "Logs", description = "Registro y consulta de logs enviados por las aplicaciones")
public class LogController {

    private final LogService logService;

    public LogController(LogService logService) {
        this.logService = logService;
    }

    @PostMapping
    @Operation(
            summary = "Registrar un log",
            description = "Registra un nuevo log para la aplicación dueña de la API key enviada en la cabecera " +
                    "`X-API-KEY`. El `appId` del body debe coincidir con la aplicación que posee esa key.",
            security = @SecurityRequirement(name = OpenApiConfig.API_KEY_SCHEME)
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Log registrado exitosamente",
                    content = @Content(schema = @Schema(implementation = String.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Errores de validación en el body (campos faltantes, logLevel inválido, etc.)",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "API key faltante, con formato inválido, desconocida, " +
                            "o que no pertenece a la aplicación indicada en `appId`",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "La aplicación referenciada en `appId` no está registrada",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            )
    })
    public ResponseEntity<String> save(@Valid @RequestBody LogRequest request,
                                       @Parameter(hidden = true)
                                       @AuthenticationPrincipal Application authenticatedApp) {
        if (authenticatedApp == null || !authenticatedApp.getId().equals(request.getAppId())) {
            throw new InvalidApiKeyException("La API key no pertenece a la aplicación indicada en appId");
        }
        logService.registerLog(request);
        return ResponseEntity.status(HttpStatus.CREATED).body("The log has been saved successfully");
    }

    @GetMapping
    @Operation(
            summary = "Listar logs con filtros opcionales",
            description = "Devuelve los logs registrados ordenados por fecha descendente. " +
                    "Todos los filtros (`appId`, `from`, `to`) son opcionales y combinables."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Listado de logs (puede estar vacío si los filtros no matchean)",
                    content = @Content(schema = @Schema(implementation = Log.class))
            )
    })
    public ResponseEntity<List<Log>> getAll(
            @Parameter(description = "Filtra logs por el ID de la aplicación que los envió")
            @RequestParam(value = "appId", required = false) UUID appId,
            @Parameter(description = "Fecha/hora desde (formato ISO: yyyy-MM-ddTHH:mm:ss)",
                    example = "2026-05-01T00:00:00")
            @RequestParam(value = "from", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @Parameter(description = "Fecha/hora hasta (formato ISO: yyyy-MM-ddTHH:mm:ss)",
                    example = "2026-05-26T23:59:59")
            @RequestParam(value = "to", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to
    ) {
        return ResponseEntity.ok(logService.getLogs(appId, from, to));
    }
}
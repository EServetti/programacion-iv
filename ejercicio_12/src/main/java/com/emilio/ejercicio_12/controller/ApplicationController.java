package com.emilio.ejercicio_12.controller;

import com.emilio.ejercicio_12.models.Application;
import com.emilio.ejercicio_12.services.ApplicationService;
import com.emilio.ejercicio_12.dto.ApplicationRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/application")
@Tag(name = "Aplicaciones", description = "Registro y consulta de aplicaciones monitoreadas")
public class ApplicationController {
    @Autowired
    private ApplicationService appService;

    @PostMapping
    @Operation(
            summary = "Registrar una nueva aplicación",
            description = "Crea una aplicación y devuelve sus datos junto con la API key generada. " +
                    "Esa API key será necesaria para enviar logs en nombre de esta aplicación."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Aplicación creada exitosamente",
                    content = @Content(schema = @Schema(implementation = Application.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Errores de validación en el cuerpo del request",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            )
    })
    public ResponseEntity<Application> save(@Valid @RequestBody ApplicationRequest application) {
        Application saved = appService.registerApplication(application);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    @Operation(
            summary = "Listar todas las aplicaciones",
            description = "Devuelve el listado completo de aplicaciones registradas en el sistema."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Listado de aplicaciones",
                    content = @Content(schema = @Schema(implementation = Application.class))
            )
    })
    public ResponseEntity<Iterable<Application>> getAll() {
        Iterable<Application> apps = appService.getApplications();
        return ResponseEntity.ok(apps);
    }

    @GetMapping("/id")
    @Operation(
            summary = "Obtener una aplicación por ID",
            description = "Devuelve la aplicación cuyo ID coincida con el parámetro indicado."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Aplicación encontrada",
                    content = @Content(schema = @Schema(implementation = Application.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No existe ninguna aplicación con ese ID",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            )
    })
    public ResponseEntity<Application> getById(
            @Parameter(description = "UUID de la aplicación", required = true)
            @RequestParam(value = "id") String id) {
        return ResponseEntity.ok(appService.getApplication(id));
    }
}
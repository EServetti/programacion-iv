package com.emilio.ejercicio_12.services;

import com.emilio.ejercicio_12.exceptions.ApplicationNotFoundException;
import com.emilio.ejercicio_12.mappers.ApplicationMapper;
import com.emilio.ejercicio_12.models.Application;
import com.emilio.ejercicio_12.repository.ApplicationRepository;
import com.emilio.ejercicio_12.dto.ApplicationRequest;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ApplicationService {
    ApplicationRepository repository;
    ApplicationMapper mapper;
    public ApplicationService(ApplicationRepository repository, ApplicationMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public Iterable<Application> getApplications() {
        return repository.findAll();
    }

    public Application getApplication(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ApplicationNotFoundException(
                        "La aplicación con id " + id + " no se encontró"
                ));
    }

    public Application registerApplication(ApplicationRequest appRequest) {
        Application app = mapper.objectToEntity(appRequest);
        app.setApiKey(UUID.randomUUID());
        return repository.save(app);
    }
}

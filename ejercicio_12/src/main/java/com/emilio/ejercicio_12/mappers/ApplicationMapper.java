package com.emilio.ejercicio_12.mappers;

import com.emilio.ejercicio_12.models.Application;
import com.emilio.ejercicio_12.dto.ApplicationRequest;
import org.springframework.stereotype.Component;

@Component
public class ApplicationMapper {
    public Application objectToEntity(ApplicationRequest application) {
        return new Application(application.getName(), application.getDescription(), application.getEmail());
    }
}

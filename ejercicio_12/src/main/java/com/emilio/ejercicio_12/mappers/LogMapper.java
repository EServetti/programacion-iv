package com.emilio.ejercicio_12.mappers;

import com.emilio.ejercicio_12.dto.LogRequest;
import com.emilio.ejercicio_12.models.Log;
import org.springframework.stereotype.Component;

@Component
public class LogMapper {
    public Log objectToEntity(LogRequest request) {
        return new Log(request.getMessage(), request.getLogLevel(), request.getAppId());
    }
}

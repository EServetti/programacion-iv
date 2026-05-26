package com.emilio.ejercicio_12.services;

import com.emilio.ejercicio_12.dto.LogRequest;
import com.emilio.ejercicio_12.exceptions.ApplicationNotFoundException;
import com.emilio.ejercicio_12.mappers.LogMapper;
import com.emilio.ejercicio_12.models.Log;
import com.emilio.ejercicio_12.repository.ApplicationRepository;
import com.emilio.ejercicio_12.repository.LogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class LogService {
    private final LogRepository repository;
    private final ApplicationRepository applicationRepository;
    private final LogMapper mapper;

    public LogService(LogRepository repository,
                      ApplicationRepository applicationRepository,
                      LogMapper mapper) {
        this.repository = repository;
        this.applicationRepository = applicationRepository;
        this.mapper = mapper;
    }

    public void registerLog(LogRequest request) {
        if (!applicationRepository.existsByAppId(request.getAppId())) {
            throw new ApplicationNotFoundException(
                    "La aplicación con id " + request.getAppId() + " no está registrada"
            );
        }
        Log log = mapper.objectToEntity(request);
        repository.save(log);
    }

    public List<Log> getLogs(UUID appId, LocalDateTime from, LocalDateTime to) {
        return repository.findByFilters(appId, from, to);
    }
}

package com.emilio.ejercicio_12.repository;

import com.emilio.ejercicio_12.models.Application;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ApplicationRepository extends CrudRepository<Application, String> {

    @Query("SELECT COUNT(a) > 0 FROM Application a WHERE a.id = :id")
    boolean existsByAppId(@Param("id") UUID id);

    Optional<Application> findByApiKey(UUID apiKey);
}

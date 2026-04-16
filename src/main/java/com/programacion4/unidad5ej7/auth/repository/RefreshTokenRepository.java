package com.programacion4.unidad5ej7.auth.repository;

import com.programacion4.unidad5ej7.auth.models.RefreshTokenEntity;
import com.programacion4.unidad5ej7.auth.models.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity, Long> {
    Optional<RefreshTokenEntity> findByToken(String token);
    void deleteByToken(String token);
    void deleteByUser(UserEntity user);
}

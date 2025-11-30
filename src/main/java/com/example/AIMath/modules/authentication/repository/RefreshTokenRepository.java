package com.example.AIMath.modules.authentication.repository;

import com.example.AIMath.modules.authentication.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, UUID> {
    void deleteByToken(String token);
    Optional<RefreshToken> findByToken(String token);
}

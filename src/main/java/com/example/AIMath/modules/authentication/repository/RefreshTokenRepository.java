package com.example.AIMath.modules.authentication.repository;

import com.example.AIMath.modules.authentication.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, String> {
    void deleteByToken(String token);
    Optional<RefreshToken> findByToken(String token);
}

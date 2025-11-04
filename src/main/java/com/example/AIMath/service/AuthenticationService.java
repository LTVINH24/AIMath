package com.example.AIMath.service;


import com.example.AIMath.dto.request.AuthenticationRequest;
import com.example.AIMath.dto.request.LogoutRequest;
import com.example.AIMath.dto.request.RefreshRequest;
import com.example.AIMath.dto.request.UserCreationRequest;

import com.example.AIMath.dto.response.AuthenticationResponse;
import com.example.AIMath.entity.RefreshToken;
import com.example.AIMath.entity.User;
import com.example.AIMath.enums.Role;
import com.example.AIMath.exception.AppException;
import com.example.AIMath.exception.ErrorCode;
import com.example.AIMath.mapper.UserMapper;
import com.example.AIMath.repository.RefreshTokenRepository;
import com.example.AIMath.repository.UserRepository;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationService {
    UserRepository userRepository;
    RefreshTokenRepository refreshTokenRepository;
    UserMapper userMapper;
    PasswordEncoder passwordEncoder;
    @NonFinal
    @Value("${jwt.signerKey}")
    protected String SIGNER_KEY ;
    @NonFinal
    @Value("${jwt.accessTokenExpiration}")
    protected long ACCESS_DURATION ;
    @NonFinal
    @Value("${jwt.refreshTokenExpiration}")
    protected long REFRESH_DURATION ;
    public User createUser(UserCreationRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new AppException(ErrorCode.USER_EXISTS);
        }
        User user = userMapper.toUser(request);
        user.setRole(Role.USER);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        try{
            user = userRepository.save(user);
        }
        catch (DataIntegrityViolationException e){
            throw new AppException(ErrorCode.USER_EXISTS);
        }
        return userRepository.save(user);
    }
    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        var user = userRepository.findByEmail(request.getEmail()).orElseThrow(()
                -> new AppException(ErrorCode.USER_NOT_EXISTS));
        boolean authenticated= passwordEncoder.matches(request.getPassword(), user.getPassword());
        if(!authenticated){
            throw new AppException(ErrorCode.UNAUTHENTICATED);
        }
        var accessToken = generateAccessToken(user);
        var refreshToken = generateRefreshToken(user);
        return AuthenticationResponse.builder().
                accessToken(accessToken).
                refreshToken(refreshToken).
                authenticated(true)
                .build();
    }
    @Transactional
    public void logout(LogoutRequest request) {
        refreshTokenRepository.deleteByToken(request.getToken());
    }
    @Transactional
    public AuthenticationResponse refreshToken(RefreshRequest request)
    {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(request.getToken())
                .orElseThrow(()->new AppException(ErrorCode.INVALID_REFRESH_TOKEN));
        if(refreshToken.getExpiryDate().isBefore(Instant.now()))
        {
            refreshTokenRepository.delete(refreshToken);
            throw new AppException(ErrorCode.INVALID_REFRESH_TOKEN);
        }
        User user = refreshToken.getUser();
        String accessToken = generateAccessToken(user);
        return AuthenticationResponse.builder().
                accessToken(accessToken).
                refreshToken(refreshToken.getToken()).
                authenticated(true)
                .build();
    }
    private String generateAccessToken(User user) {
        JWSHeader header = new JWSHeader.Builder(JWSAlgorithm.HS512)
                .type(JOSEObjectType.JWT)
                .build();
        JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
                .subject(user.getId())
                .issuer("com.example.AIMath")
                .issueTime(new Date())
                .expirationTime(new Date(Instant.now().plus(ACCESS_DURATION, ChronoUnit.SECONDS).toEpochMilli()))
                .jwtID(UUID.randomUUID().toString())
                .claim("scope", user.getRole().name())
                .build();
        Payload payload = new Payload(jwtClaimsSet.toJSONObject());
        JWSObject jwsObject = new JWSObject(header,payload);
        try{
            jwsObject.sign(new MACSigner(SIGNER_KEY.getBytes()));
            return jwsObject.serialize();
        } catch (JOSEException e) {
            throw new RuntimeException(e);
        }
    }
    private String generateRefreshToken(User user){
        RefreshToken refreshToken = RefreshToken.builder()
                .user(user)
                .token(UUID.randomUUID().toString())
                .expiryDate(Instant.now().plus(REFRESH_DURATION, ChronoUnit.SECONDS))
                .build();
        refreshTokenRepository.save(refreshToken);
        return refreshToken.getToken();
    }
}

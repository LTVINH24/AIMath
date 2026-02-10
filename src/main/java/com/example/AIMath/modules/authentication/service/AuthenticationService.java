package com.example.AIMath.modules.authentication.service;


import com.example.AIMath.modules.authentication.dto.request.*;
import com.example.AIMath.modules.authentication.dto.response.AuthenticationResponse;
import com.example.AIMath.modules.authentication.entity.PasswordResetToken;
import com.example.AIMath.modules.authentication.entity.RefreshToken;
import com.example.AIMath.modules.authentication.repository.PasswordResetTokenRepository;
import com.example.AIMath.modules.token.service.TokenBalanceService;
import com.example.AIMath.modules.user.dto.request.UserCreationRequest;
import com.example.AIMath.modules.user.entity.User;
import com.example.AIMath.modules.user.enums.Role;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import com.example.AIMath.modules.user.mapper.UserMapper;
import com.example.AIMath.modules.authentication.repository.RefreshTokenRepository;
import com.example.AIMath.modules.user.repository.UserRepository;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationService {
    UserRepository userRepository;
    RefreshTokenRepository refreshTokenRepository;
    TokenBalanceService tokenBalanceService;
    UserMapper userMapper;
    PasswordEncoder passwordEncoder;
    JavaMailSender mailSender;
    PasswordResetTokenRepository passwordResetTokenRepository;
    @NonFinal
    @Value("${jwt.signerKey}")
    protected String SIGNER_KEY ;
    @NonFinal
    @Value("${jwt.accessTokenExpiration}")
    protected long ACCESS_DURATION ;
    @NonFinal
    @Value("${jwt.refreshTokenExpiration}")
    protected long REFRESH_DURATION ;
    @NonFinal
    @Value("${google.clientId}")
    protected String googleClientId ;
    @NonFinal
    @Value("${password.reset.token.expiration}")
    protected long PASSWORD_RESET_TOKEN_DURATION;
    @NonFinal
    @Value("${password.reset.url}")
    protected String PASSWORD_RESET_URL ;
    public User createUser(UserCreationRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new AppException(ErrorCode.USER_EXISTS);
        }
        User user = userMapper.toUser(request);
        user.setRole(Role.USER);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        try{
            user = userRepository.save(user);
            UUID userId = user.getId();
            tokenBalanceService.createInitialTokenBalanceForUser(userId);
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
    public AuthenticationResponse authenticationWithGoogle(GoogleAuthRequest request) {
        GoogleIdToken.Payload payload = verifyGoogleToken(request);
        String email = payload.getEmail();
        String name = (String) payload.get("name");
        boolean emailVerified = Boolean.TRUE.equals(payload.getEmailVerified());
        if (!emailVerified) {
            throw new AppException(ErrorCode.UNAUTHENTICATED);
        }
        User user = userRepository.findByEmail(email).orElse(null);
        if(user == null){
            user = User.builder()
                    .email(email)
                    .password(passwordEncoder.encode(UUID.randomUUID().toString()))
                    .fullName(name)
                    .grade(1L)
                    .role(Role.USER)
                    .build();
            try {
                user = userRepository.save(user);
            } catch (DataIntegrityViolationException e) {
                user = userRepository.findByEmail(email).orElseThrow(() -> new AppException(ErrorCode.USER_EXISTS));
            }
        }
        var accessToken = generateAccessToken(user);
        var refreshToken = generateRefreshToken(user);
        return AuthenticationResponse.builder().
                accessToken(accessToken).
                refreshToken(refreshToken).
                authenticated(true)
                .build();
    }
    public void forgotPassword(ForgotPasswordRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElse(null);
        if(user == null) {
            return;
        }


        String token = UUID.randomUUID().toString();
        PasswordResetToken passwordResetToken = PasswordResetToken.builder()
                .userId(user.getId())
                .token(token)
                .expiresAt(Instant.now().plus(PASSWORD_RESET_TOKEN_DURATION,ChronoUnit.MINUTES))
                .build();
        passwordResetTokenRepository.save(passwordResetToken);
        String resetLink = PASSWORD_RESET_URL + "?token=" + token;
        String subject = "AIMath thay đổi mật khẩu";
        String body = "Hãy nhấn vào link để thay đổi mật khẩu: " + resetLink;
        sendEmail(user.getEmail(), subject, body);
    }
    @Transactional
    public void resetPassword(ResetPasswordRequest request){
        PasswordResetToken passwordResetToken = passwordResetTokenRepository.findByToken(request.getToken())
                .orElseThrow(()->new AppException(ErrorCode.INVALID_RESET_TOKEN));
        if(passwordResetToken.getExpiresAt().isBefore(Instant.now())){
            throw new AppException(ErrorCode.INVALID_RESET_TOKEN);
        }
        User user = userRepository.findById(passwordResetToken.getUserId())
                .orElseThrow(()->new AppException(ErrorCode.USER_NOT_EXISTS));
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
        passwordResetTokenRepository.delete(passwordResetToken);
    }

    private String generateAccessToken(User user) {
        JWSHeader header = new JWSHeader.Builder(JWSAlgorithm.HS512)
                .type(JOSEObjectType.JWT)
                .build();
        JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
                .subject(user.getId().toString())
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
    private GoogleIdToken.Payload verifyGoogleToken(GoogleAuthRequest request) {
        try{
            var transport = GoogleNetHttpTransport.newTrustedTransport();
            var jsonFactory = GsonFactory.getDefaultInstance();
            GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(transport, jsonFactory)
                    .setAudience(Collections.singletonList(googleClientId))
                    .build();
            GoogleIdToken idToken = verifier.verify(request.getIdToken());
            if(idToken == null){
                throw new AppException(ErrorCode.UNAUTHENTICATED);
            }
            return idToken.getPayload();
        }
        catch (Exception e){
            throw new AppException(ErrorCode.UNAUTHENTICATED);
        }
    }
    private void sendEmail(String to,String subject, String body){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        mailSender.send(message);
    }
}

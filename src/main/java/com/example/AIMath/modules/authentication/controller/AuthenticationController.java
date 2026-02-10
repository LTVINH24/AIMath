package com.example.AIMath.modules.authentication.controller;
import com.example.AIMath.modules.authentication.dto.request.*;
import com.example.AIMath.modules.user.dto.request.UserCreationRequest;
import com.example.AIMath.shared.dto.ApiResponse;


import com.example.AIMath.modules.authentication.dto.response.AuthenticationResponse;
import com.example.AIMath.modules.user.dto.response.UserResponse;
import com.example.AIMath.modules.user.mapper.UserMapper;
import com.example.AIMath.modules.authentication.service.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationController {

    AuthenticationService authenticationService;
    private final UserMapper userMapper;

    @PostMapping("/register")
    ApiResponse<UserResponse> createUser(@RequestBody @Valid UserCreationRequest request)
    {
        ApiResponse<UserResponse> apiResponse = new ApiResponse<>();
        apiResponse.setResult(userMapper.toUserResponse(authenticationService.createUser(request)));
        return apiResponse;
    }
    @PostMapping("/login")
    ApiResponse<AuthenticationResponse> authenticate(@RequestBody @Valid AuthenticationRequest request){
        var result = authenticationService.authenticate(request);
        return ApiResponse.<AuthenticationResponse>builder()
                .result(result)
                .build();
    }
    @PostMapping("/logout")
    ApiResponse<Void> logout(@RequestBody @Valid LogoutRequest request){
        authenticationService.logout(request);
        return ApiResponse.<Void>builder().build();
    }
    @PostMapping("/refresh")
    ApiResponse<AuthenticationResponse> refresh(@RequestBody @Valid RefreshRequest request){
        return ApiResponse.<AuthenticationResponse>builder()
                .result(authenticationService.refreshToken(request))
                .build();
    }
    @PostMapping("/google")
    ApiResponse<AuthenticationResponse> googleAuth(@RequestBody @Valid GoogleAuthRequest request){
        return ApiResponse.<AuthenticationResponse>builder()
                .result(authenticationService.authenticationWithGoogle(request))
                .build();
    }
    @PostMapping("/forgot-password")
    ApiResponse<Void> forgotPassword(@RequestBody @Valid ForgotPasswordRequest request){
        authenticationService.forgotPassword(request);
        return ApiResponse.<Void>builder().build();
    }
    @PostMapping("/reset-password")
    ApiResponse<Void> resetPassword(@RequestBody @Valid ResetPasswordRequest request) {
        authenticationService.resetPassword(request);
        return ApiResponse.<Void>builder().build();
    }
}

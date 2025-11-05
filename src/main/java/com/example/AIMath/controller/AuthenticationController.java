package com.example.AIMath.controller;
import com.example.AIMath.dto.request.*;
import com.example.AIMath.dto.response.ApiResponse;


import com.example.AIMath.dto.response.AuthenticationResponse;
import com.example.AIMath.dto.response.UserResponse;
import com.example.AIMath.mapper.UserMapper;
import com.example.AIMath.service.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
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
}

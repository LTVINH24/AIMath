package com.example.AIMath.controller;

import com.example.AIMath.dto.request.UserChangePasswordRequest;
import com.example.AIMath.dto.request.UserUpdateRequest;
import com.example.AIMath.dto.response.ApiResponse;
import com.example.AIMath.dto.response.UserResponse;
import com.example.AIMath.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class UserController {
    UserService userService;
    @GetMapping("/me")
    ApiResponse<UserResponse> getCurrentUser(){
        return ApiResponse.<UserResponse>builder()
                .result(userService.getMyInfo())
                .build();
    }
    @PostMapping("/update")
    ApiResponse<UserResponse> updateUser(@RequestBody @Valid UserUpdateRequest request){
        return ApiResponse.<UserResponse>builder()
                .result(userService.updateUserInfo(request))
                .build();
    }
    @PostMapping("/change-password")
    ApiResponse<Void> changePassword(@RequestBody @Valid UserChangePasswordRequest request){
        userService.changePassword(request);
        return ApiResponse.<Void>builder()
                .build();
    }
}

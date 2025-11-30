package com.example.AIMath.modules.user.controller;

import com.example.AIMath.modules.user.dto.request.UserChangePasswordRequest;
import com.example.AIMath.modules.user.dto.request.UserUpdateRequest;
import com.example.AIMath.shared.dto.ApiResponse;
import com.example.AIMath.modules.user.dto.response.UserResponse;
import com.example.AIMath.modules.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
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

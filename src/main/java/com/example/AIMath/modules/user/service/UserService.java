package com.example.AIMath.modules.user.service;

import com.example.AIMath.modules.user.dto.request.UserChangePasswordRequest;
import com.example.AIMath.modules.user.dto.request.UserUpdateRequest;
import com.example.AIMath.modules.user.dto.response.UserResponse;
import com.example.AIMath.modules.user.entity.User;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import com.example.AIMath.modules.user.mapper.UserMapper;
import com.example.AIMath.modules.user.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserService {
    UserRepository userRepository;
    UserMapper userMapper;
    PasswordEncoder passwordEncoder;
    public UserResponse getMyInfo()
    {
        User user = getCurrentUser();
        return userMapper.toUserResponse(user);
    }
    @Transactional
    public UserResponse updateUserInfo(UserUpdateRequest request)
    {
        User user = getCurrentUser();
        userMapper.updateUser(user, request);
        return userMapper.toUserResponse(user);
    }
    @Transactional
    public void changePassword(UserChangePasswordRequest request)
    {
        User user = getCurrentUser();
        boolean matches = passwordEncoder.matches(request.getOldPassword(), user.getPassword());
        if(!matches)
        {
            throw new AppException(ErrorCode.INVALID_OLD_PASSWORD);
        }
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
    }
    private User getCurrentUser()
    {
        var context = SecurityContextHolder.getContext();
        String name = context.getAuthentication().getName();
        UUID userId;
        try {
            userId = UUID.fromString(name);
        } catch (IllegalArgumentException e) {
            throw new AppException(ErrorCode.USER_NOT_EXISTS);
        }
        return userRepository.findById(userId)
                .orElseThrow(()-> new AppException(ErrorCode.USER_NOT_EXISTS));
    }
}

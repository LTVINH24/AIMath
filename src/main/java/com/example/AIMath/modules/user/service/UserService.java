package com.example.AIMath.modules.user.service;

import com.example.AIMath.modules.user.dto.request.UserChangePasswordRequest;
import com.example.AIMath.modules.user.dto.request.UserUpdateRequest;
import com.example.AIMath.modules.user.dto.response.UserResponse;
import com.example.AIMath.modules.user.entity.User;
import com.example.AIMath.modules.user.repository.UserRepository;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import com.example.AIMath.modules.user.mapper.UserMapper;
import com.example.AIMath.shared.helper.HelperGetUser;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserService {
    UserMapper userMapper;
    PasswordEncoder passwordEncoder;
    HelperGetUser helperGetUser;
    UserRepository userRepository;
    public UserResponse getMyInfo()
    {
        User user = helperGetUser.getCurrentUser();
        return userMapper.toUserResponse(user);
    }
    @Transactional
    public UserResponse updateUserInfo(UserUpdateRequest request)
    {
        User user = helperGetUser.getCurrentUser();
        userMapper.updateUser(user, request);
        return userMapper.toUserResponse(user);
    }
    @Transactional
    public void changePassword(UserChangePasswordRequest request)
    {
        User user = helperGetUser.getCurrentUser();
        boolean matches = passwordEncoder.matches(request.getOldPassword(), user.getPassword());
        if(!matches)
        {
            throw new AppException(ErrorCode.INVALID_OLD_PASSWORD);
        }
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
    }
    public User getUserOrThrow(UUID id)
    {
        return userRepository.findById(id)
                .orElseThrow(()->new AppException(ErrorCode.USER_NOT_FOUND));
    }

    public List<User> getUsersByIds(List<UUID> userIds)
    {
        return userRepository.findAllById(userIds);
    }
}

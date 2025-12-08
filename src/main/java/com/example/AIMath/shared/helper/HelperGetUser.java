package com.example.AIMath.shared.helper;

import com.example.AIMath.modules.user.entity.User;
import com.example.AIMath.modules.user.repository.UserRepository;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class HelperGetUser {
    UserRepository userRepository;
    public User getCurrentUser()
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

    public UUID getCurrentUserId()
    {

        var context = SecurityContextHolder.getContext();
        String name = context.getAuthentication().getName();
        UUID userId;
        try {
            userId = UUID.fromString(name);
        } catch (IllegalArgumentException e) {
            throw new AppException(ErrorCode.USER_NOT_EXISTS);
        }
        return userId;
    }
}

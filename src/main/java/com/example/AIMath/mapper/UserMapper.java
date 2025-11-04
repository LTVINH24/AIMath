package com.example.AIMath.mapper;

import com.example.AIMath.dto.request.UserCreationRequest;

import com.example.AIMath.dto.response.UserResponse;
import com.example.AIMath.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest request);
    UserResponse toUserResponse(User user);
}

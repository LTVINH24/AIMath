package com.example.AIMath.mapper;

import com.example.AIMath.dto.request.UserCreationRequest;

import com.example.AIMath.dto.request.UserUpdateRequest;
import com.example.AIMath.dto.response.UserResponse;
import com.example.AIMath.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest request);
    UserResponse toUserResponse(User user);

    void updateUser(@MappingTarget User user, UserUpdateRequest request);
}

package com.example.AIMath.modules.user.mapper;

import com.example.AIMath.modules.user.dto.request.UserCreationRequest;

import com.example.AIMath.modules.user.dto.request.UserUpdateRequest;
import com.example.AIMath.modules.user.dto.response.UserResponse;
import com.example.AIMath.modules.user.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest request);
    UserResponse toUserResponse(User user);

    void updateUser(@MappingTarget User user, UserUpdateRequest request);
}

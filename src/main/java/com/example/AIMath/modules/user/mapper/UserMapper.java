package com.example.AIMath.modules.user.mapper;

import com.example.AIMath.modules.user.dto.request.UserCreationRequest;
import com.example.AIMath.modules.user.dto.request.UserUpdateRequest;
import com.example.AIMath.modules.user.dto.response.UserResponse;
import com.example.AIMath.modules.user.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "createdAt", ignore = true),
            @Mapping(target = "role", ignore = true)
    })
    User toUser(UserCreationRequest request);

    UserResponse toUserResponse(User user);

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "email", ignore = true),
            @Mapping(target = "password", ignore = true),
            @Mapping(target = "createdAt", ignore = true),
            @Mapping(target = "role", ignore = true)
    })
    void updateUser(@MappingTarget User user, UserUpdateRequest request);
}

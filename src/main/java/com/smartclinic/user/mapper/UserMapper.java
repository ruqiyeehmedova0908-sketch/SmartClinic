package com.smartclinic.user.mapper;

import com.smartclinic.user.dto.response.UserResponse;
import com.smartclinic.user.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toResponse(User user);
}
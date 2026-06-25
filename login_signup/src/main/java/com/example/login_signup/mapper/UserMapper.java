package com.example.login_signup.mapper;

import com.example.login_signup.dto.SignupRequest;
import com.example.login_signup.dto.UserResponseDto;
import com.example.login_signup.entity.User;

public class UserMapper {

    public static User toEntity(SignupRequest dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPhone(dto.getPhone());
        user.setPassword(dto.getPassword());

        return user;
    }

    public static UserResponseDto toDto(User user) {
        return UserResponseDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .phone(user.getPhone())
                .build();
    }
}
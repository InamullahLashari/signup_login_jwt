package com.example.login_signup.service;
import com.example.login_signup.dto.LoginRequest;
import com.example.login_signup.dto.SignupRequest;
import com.example.login_signup.dto.UserResponseDto;

public interface AuthService {

    UserResponseDto signup(SignupRequest request);

    String login(LoginRequest request);
}
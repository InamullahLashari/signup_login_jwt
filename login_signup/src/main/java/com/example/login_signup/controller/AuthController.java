package com.example.login_signup.controller;

import com.example.login_signup.dto.*;
import com.example.login_signup.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(
            @RequestBody @Valid LoginRequest loginRequest) {

        log.info("Login attempt with phone: {}", loginRequest.getPhone());

        String token = authService.login(loginRequest);

        log.info("Login successful for phone: {}", loginRequest.getPhone());

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "SUCCESS",
                        "Login successful",
                        token
                )
        );
    }



    //=================================User SignUp=============================================//

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<?>> signUpUser(
            @RequestBody @Valid SignupRequest signupRequest) {

        try {
            UserResponseDto user = authService.signup(signupRequest);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>("SUCCESS", "User signup successful", user));
        } catch (RuntimeException e) {
            log.error("Signup failed: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>("ERROR", e.getMessage(), null));
        }
    }


}
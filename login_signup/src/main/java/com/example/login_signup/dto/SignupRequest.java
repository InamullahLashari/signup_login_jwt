package com.example.login_signup.dto;

import lombok.Data;

@Data
public class SignupRequest {

    private String username;
    private String phone;
    private String password;
}
package com.example.login_signup.config;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.annotation.Validated;

@Data
@Configuration
@Validated
@ConfigurationProperties(prefix = "jwt")
public class JwtConfig {

    @NotBlank(message = "JWT secret cannot be empty")
    private String secret;

    @NotNull(message = "JWT expiration cannot be null")
    private Long expiration;

    private String header = "Authorization";
    private String prefix = "Bearer ";
}


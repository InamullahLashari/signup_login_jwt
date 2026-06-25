package com.example.login_signup.serviceImp;

import com.example.login_signup.dto.LoginRequest;
import com.example.login_signup.dto.SignupRequest;
import com.example.login_signup.dto.UserResponseDto;
import com.example.login_signup.entity.User;
import com.example.login_signup.mapper.UserMapper;
import com.example.login_signup.repository.UserRepository;
import com.example.login_signup.security.JwtTokenProvider;
import com.example.login_signup.service.AuthService;
import lombok.RequiredArgsConstructor;  // ✅ Only this one
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public UserResponseDto signup(SignupRequest request) {

        if (userRepository.existsByPhone(request.getPhone())) {
            throw new RuntimeException("Phone number already registered.");
        }

        User user = UserMapper.toEntity(request);

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        User savedUser = userRepository.save(user);

        return UserMapper.toDto(savedUser);
    }

    @Override
    public String login(LoginRequest request) {

        // Check if user exists
        Optional<User> userOptional = userRepository.findByPhone(request.getPhone());

        if (userOptional.isEmpty()) {
            throw new RuntimeException("Phone number not found! Please sign up first.");
        }

        User user = userOptional.get();

        // Check password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Wrong password! Please try again.");
        }

        return jwtTokenProvider.generateToken(user.getPhone());
    }
}
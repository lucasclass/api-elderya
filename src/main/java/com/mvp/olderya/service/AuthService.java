package com.mvp.olderya.service;

import com.mvp.olderya.domain.User;
import com.mvp.olderya.dto.request.LoginRequest;
import com.mvp.olderya.dto.request.UserRequest;
import com.mvp.olderya.dto.response.AuthResponse;
import com.mvp.olderya.exception.EmailAlreadyRegisteredException;
import com.mvp.olderya.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public AuthResponse register(UserRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new EmailAlreadyRegisteredException(request.getEmail());
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole() != null ? request.getRole() : "USER");

        User saved = userRepository.save(user);
        return new AuthResponse("Registration successful", true, saved.getRole(), saved.getName(), saved.getEmail());
    }

    public AuthResponse login(LoginRequest request) {
        Optional<User> userOpt = userRepository.findByEmail(request.getEmail());

        if (userOpt.isEmpty()) {
            return new AuthResponse("User not found", false, null, null, request.getEmail());
        }

        User user = userOpt.get();
        boolean passwordMatches = passwordEncoder.matches(request.getPassword(), user.getPassword());

        if (!passwordMatches) {
            return new AuthResponse("Invalid credentials", false, user.getRole(), user.getName(), user.getEmail());
        }

        return new AuthResponse("Login successful", true, user.getRole(), user.getName(), user.getEmail());
    }
}


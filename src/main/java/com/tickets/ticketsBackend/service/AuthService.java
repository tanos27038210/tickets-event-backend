package com.tickets.ticketsBackend.service;

import com.tickets.ticketsBackend.dto.AuthResponse;
import com.tickets.ticketsBackend.dto.LoginRequest;
import com.tickets.ticketsBackend.dto.RegisterRequest;
import com.tickets.ticketsBackend.dto.UserResponse;
import com.tickets.ticketsBackend.entity.Role;
import com.tickets.ticketsBackend.entity.User;
import com.tickets.ticketsBackend.entity.UserStatus;
import com.tickets.ticketsBackend.exception.ConflictException;
import com.tickets.ticketsBackend.exception.InvalidCredentialsException;
import com.tickets.ticketsBackend.repository.UserRepository;
import com.tickets.ticketsBackend.security.JwtService;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String email = request.email().trim().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            throw new ConflictException("Email already exists");
        }

        User user = new User();
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setFullName(request.fullName());
        user.setPhone(request.phone());
        user.setRole(Role.USER);
        user.setStatus(UserStatus.ACTIVE);

        User saved = userRepository.save(user);
        String token = jwtService.generateToken(saved);

        return new AuthResponse(token, UserResponse.from(saved));
    }

    public AuthResponse login(LoginRequest request) {
        String validatedEmail = request.email().trim().toLowerCase();

        User user = userRepository.findByEmail(validatedEmail)
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));

        if (user.getPasswordHash() == null) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        if (user.getStatus() == UserStatus.BLOCKED) {
            throw new AccessDeniedException("Status is blocked");
        }

        String token = jwtService.generateToken(user);

        return new AuthResponse(token, UserResponse.from(user));
    }
}

package com.tickets.ticketsBackend.controller;

import com.tickets.ticketsBackend.dto.AuthResponse;
import com.tickets.ticketsBackend.dto.LoginRequest;
import com.tickets.ticketsBackend.dto.RegisterRequest;
import com.tickets.ticketsBackend.dto.UserResponse;
import com.tickets.ticketsBackend.entity.User;
import com.tickets.ticketsBackend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponse register(@Valid
                                 @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid
                              @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/me")
    public UserResponse me(@AuthenticationPrincipal User user) {
        return UserResponse.from(user);
    }
}

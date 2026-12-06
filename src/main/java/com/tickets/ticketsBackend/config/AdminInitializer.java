package com.tickets.ticketsBackend.config;

import com.tickets.ticketsBackend.entity.Role;
import com.tickets.ticketsBackend.entity.User;
import com.tickets.ticketsBackend.entity.UserStatus;
import com.tickets.ticketsBackend.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class AdminInitializer implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private final String adminEmail;
    private final String adminPassword;
    private final String adminFullName;

    private static final Logger logger = LoggerFactory.getLogger(AdminInitializer.class);

    public AdminInitializer(UserRepository userRepository,
                            PasswordEncoder passwordEncoder,
                            @Value("${app.admin.email}") String adminEmail,
                            @Value("${app.admin.password}") String adminPassword,
                            @Value("${app.admin.full-name}") String adminFullName
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.adminEmail = adminEmail;
        this.adminPassword = adminPassword;
        this.adminFullName = adminFullName;
    }

    @Override
    public void run(String... args) {
        String normalizedEmail = adminEmail.trim().toLowerCase();

        if (userRepository.existsByEmail(normalizedEmail)) {
            return;
        }

        User user = new User();
        user.setEmail(normalizedEmail);
        user.setPasswordHash(passwordEncoder.encode(adminPassword));
        user.setFullName(adminFullName);
        user.setRole(Role.ADMIN);
        user.setStatus(UserStatus.ACTIVE);

        userRepository.save(user);

        logger.info("Initial admin created: {}", normalizedEmail);
    }
}

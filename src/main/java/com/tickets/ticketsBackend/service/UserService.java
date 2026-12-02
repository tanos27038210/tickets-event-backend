package com.tickets.ticketsBackend.service;

import com.tickets.ticketsBackend.dto.RegisterRequest;
import com.tickets.ticketsBackend.dto.UserResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.tickets.ticketsBackend.repository.UserRepository;

@Service
@Transactional(readOnly = true)
public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

//    @Transactional
//    public UserResponse createUser(RegisterRequest request) {
//    }
}

package com.juan.expensetracker.service.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.juan.expensetracker.dto.request.LogInUserRequest;
import com.juan.expensetracker.dto.request.RegisterUserRequest;
import com.juan.expensetracker.dto.response.UserResponse;
import com.juan.expensetracker.entity.User;
import com.juan.expensetracker.repository.UserRepository;
import com.juan.expensetracker.service.interfaz.AuthenticationService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    @Override
    public UserResponse register(RegisterUserRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User savedUser = userRepository.save(user);

        return UserResponse.builder().id(savedUser.getId()).name(savedUser.getName()).lastName(savedUser.getLastName())
                .email(savedUser.getEmail()).build();
    }

    @Override
    public UserResponse logIn(LogInUserRequest request) {
        authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

        User user = userRepository.findByEmail(request.getEmail()).orElseThrow();

        return UserResponse.builder().name(user.getName()).lastName(user.getLastName())
                .email(user.getEmail()).build();
    }

}

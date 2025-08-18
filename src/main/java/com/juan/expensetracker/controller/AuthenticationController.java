package com.juan.expensetracker.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.juan.expensetracker.dto.request.LogInUserRequest;
import com.juan.expensetracker.dto.request.RegisterUserRequest;
import com.juan.expensetracker.dto.response.LogInResponse;
import com.juan.expensetracker.dto.response.UserResponse;
import com.juan.expensetracker.security.JwtService;
import com.juan.expensetracker.service.impl.AuthenticationServiceImpl;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthenticationController {

    private final JwtService jwtService;
    private final AuthenticationServiceImpl authenticationService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterUserRequest request) {
        UserResponse registeredUser = authenticationService.register(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LogInResponse> logIn(@Valid @RequestBody LogInUserRequest request) {
        UserResponse authenticatedUser = authenticationService.logIn(request);

        String jwtToken = jwtService.generateToken(authenticatedUser.getEmail());

        LogInResponse logInResponse = LogInResponse.builder().token(jwtToken)
                .expiresIn(jwtService.getExpirationTime()).build();

        return ResponseEntity.ok(logInResponse);
    }

}

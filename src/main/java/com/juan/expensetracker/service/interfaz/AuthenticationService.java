package com.juan.expensetracker.service.interfaz;

import com.juan.expensetracker.dto.request.LogInUserRequest;
import com.juan.expensetracker.dto.request.RegisterUserRequest;
import com.juan.expensetracker.dto.response.UserResponse;

public interface AuthenticationService {

    UserResponse register(RegisterUserRequest request);

    UserResponse logIn(LogInUserRequest request);
}

package com.juan.expensetracker.dto.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegisterUserRequest {

    @NotEmpty(message = "Email can't be null")
    private String email;

    @NotEmpty(message = "Password can't be null")
    private String password;

    @NotEmpty(message = "Name can't be null")
    private String name;

    @NotEmpty(message = "LastName can't be null")
    private String lastName;
}

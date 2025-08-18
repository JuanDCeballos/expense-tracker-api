package com.juan.expensetracker.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LogInResponse {

    private String token;
    private long expiresIn;

}

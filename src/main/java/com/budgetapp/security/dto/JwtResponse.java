package com.budgetapp.security.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtResponse {
    private String token;
    private String type = "Bearer";
    private String username;
    private String[] roles;

    public JwtResponse(String token) {
        this.token = token;
    }
}

package com.example.demo11.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class LoginResponse {
    private String token;
    private String type;
    private long expiresIn;
}

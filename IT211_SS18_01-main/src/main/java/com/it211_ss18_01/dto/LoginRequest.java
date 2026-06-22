package com.it211_ss18_01.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
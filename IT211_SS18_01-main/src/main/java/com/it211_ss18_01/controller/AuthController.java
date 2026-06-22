package com.it211_ss18_01.controller;

import com.it211_ss18_01.dto.AuthResponse;
import com.it211_ss18_01.dto.LoginRequest;
import com.it211_ss18_01.dto.RegisterRequest;
import com.it211_ss18_01.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request){
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request){
        return authService.login(request);
    }
}
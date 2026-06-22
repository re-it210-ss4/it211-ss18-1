package com.it211_ss18_01.service;


import com.it211_ss18_01.dto.AuthResponse;
import com.it211_ss18_01.dto.LoginRequest;
import com.it211_ss18_01.dto.RegisterRequest;
import com.it211_ss18_01.entity.User;
import com.it211_ss18_01.repository.UserRepository;
import com.it211_ss18_01.security.CustomUserDetailsService;
import com.it211_ss18_01.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    public String register(RegisterRequest request){
        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email existed");
        }
        User user = User.builder()
                .email(request.getEmail())
                .phone(request.getPhone())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("ROLE_USER")
                .build();
        userRepository.save(user);
        return "Register Success";
    }

    public AuthResponse login(LoginRequest request){
        var userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        if(!passwordEncoder.matches(request.getPassword(), userDetails.getPassword())){
            throw new RuntimeException("Wrong password");
        }
        String accessToken = jwtService.generateToken(userDetails);
        String refreshToken =jwtService.generateRefreshToken(userDetails);
        return new AuthResponse(accessToken, refreshToken);
    }
}
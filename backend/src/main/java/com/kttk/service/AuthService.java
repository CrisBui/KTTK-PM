package com.kttk.service;

import com.kttk.dto.LoginRequest;
import com.kttk.dto.LoginResponse;
import com.kttk.entity.QuanLy;
import com.kttk.repository.QuanLyRepository;
import com.kttk.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    
    @Autowired
    private QuanLyRepository quanLyRepository;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public LoginResponse authenticate(LoginRequest loginRequest) {
        QuanLy quanLy = quanLyRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (!passwordEncoder.matches(loginRequest.getPassword(), quanLy.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        
        String token = jwtUtil.generateToken(quanLy.getUsername());
        
        return new LoginResponse(token, quanLy.getUsername(), quanLy.getRole());
    }
}

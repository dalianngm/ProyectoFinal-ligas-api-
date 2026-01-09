package com.upiiiz.ligas_api.controller;

import com.upiiiz.ligas_api.dto.AuthResponse;
import com.upiiiz.ligas_api.dto.LoginRequest;
import com.upiiiz.ligas_api.dto.RegisterRequest;
import com.upiiiz.ligas_api.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public void register(@RequestBody RegisterRequest request) {
        authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

}



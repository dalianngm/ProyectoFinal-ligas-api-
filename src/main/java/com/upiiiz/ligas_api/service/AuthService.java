package com.upiiiz.ligas_api.service;

import com.upiiiz.ligas_api.dto.AuthResponse;
import com.upiiiz.ligas_api.dto.LoginRequest;
import com.upiiiz.ligas_api.dto.RegisterRequest;
import com.upiiiz.ligas_api.entity.Role;
import com.upiiiz.ligas_api.entity.User;
import com.upiiiz.ligas_api.repository.UserRepository;
import com.upiiiz.ligas_api.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    // ✅ REGISTER
    public void register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email ya registrado");
        }

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .nombre(request.getNombre())
                .roles(Set.of(Role.ROLE_USER))
                .build();

        userRepository.save(user);
    }

    // ✅ LOGIN CORRECTO
    public AuthResponse login(LoginRequest request) {

        // 1️⃣ Buscar usuario
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // 2️⃣ Validar contraseña
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        // 3️⃣ Obtener roles
        List<String> roles = user.getRoles()
                .stream()
                .map(Enum::name) // ROLE_USER
                .toList();

        // 4️⃣ Generar token
        String token = jwtUtil.generateToken(user.getEmail(), roles);

        // 5️⃣ Responder
        return new AuthResponse(token);
    }
}


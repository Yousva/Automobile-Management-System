package com.automobile.project.controller;

import com.automobile.project.dto.AuthRequest;
import com.automobile.project.dto.AuthResponse;
import com.automobile.project.dto.RegisterRequest;
import com.automobile.project.entity.Role;
import com.automobile.project.entity.User;
import com.automobile.project.repository.RoleRepository;
import com.automobile.project.repository.UserRepository;
import com.automobile.project.security.JwtUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil;

    // ==========================================
    // Register User
    // ==========================================
    @PostMapping("/register")
    public User register(@Valid @RequestBody RegisterRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists.");
        }

        String roleName = request.getRole().toUpperCase();

        if (!roleName.startsWith("ROLE_")) {
            roleName = "ROLE_" + roleName;
        }

        String finalRoleName = roleName;
        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() ->
                        new RuntimeException("Role not found : " + finalRoleName));

        User user = new User();

        user.setUsername(request.getUsername());

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRoles(Set.of(role));

        return userRepository.save(user);
    }

    // ==========================================
    // Login
    // ==========================================
    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody AuthRequest request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("Invalid Username"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException("Invalid Password");
        }

        String token = jwtUtil.generateToken(user.getUsername());

        return new AuthResponse(
                token,
                "Login Successful"
        );
    }

}
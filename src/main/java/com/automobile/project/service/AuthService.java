package com.automobile.project.service;

import com.automobile.project.entity.Role;
import com.automobile.project.entity.User;
import com.automobile.project.repository.RoleRepository;
import com.automobile.project.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    public User register(User user, String roleName) {

        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        Role role = roleRepository.findByName("ROLE_" + roleName.toUpperCase())
                .orElseThrow(() ->
                        new RuntimeException("Role not found : " + roleName));

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        user.setRoles(Set.of(role));

        return userRepository.save(user);
    }

}
package com.automobile.project.service;

import com.automobile.project.entity.User;
import com.automobile.project.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    private final PasswordEncoder passwordEncoder;

    // Save User
    public User save(User user) {

        if (repository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return repository.save(user);
    }

    // Find User by ID or Username
    public User findByUserNameOrId(String input) {

        if (input.matches("\\d+")) {

            Long id = Long.parseLong(input);

            return repository.findById(id)
                    .orElseThrow(() ->
                            new RuntimeException("User not found with ID : " + id));

        }

        return repository.findByUsername(input)
                .orElseThrow(() ->
                        new RuntimeException("User not found with Username : " + input));

    }

    // Delete User
    public String delete(Long id) {

        User user = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        repository.delete(user);

        return "User deleted successfully";

    }

    // Get All Users
    public java.util.List<User> getAll() {
        return repository.findAll();
    }

}
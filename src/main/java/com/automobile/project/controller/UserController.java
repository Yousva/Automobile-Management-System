package com.automobile.project.controller;

import com.automobile.project.entity.User;
import com.automobile.project.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    // ==========================================
    // Create User
    // ==========================================
    @PostMapping
    public User save(@RequestBody User user) {
        return service.save(user);
    }

    // ==========================================
    // Get User By Username or ID
    // ==========================================
    @GetMapping("/{input}")
    public User get(@PathVariable String input) {
        return service.findByUserNameOrId(input);
    }

    // ==========================================
    // Get All Users
    // ==========================================
    @GetMapping
    public List<User> getAll() {
        return service.getAll();
    }

    // ==========================================
    // Delete User
    // ==========================================
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.delete(id);
    }

}
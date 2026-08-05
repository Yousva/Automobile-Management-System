package com.automobile.project.controller;

import com.automobile.project.entity.Role;
import com.automobile.project.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService service;

    // ==========================================
    // Create Role
    // ==========================================
    @PostMapping
    public Role save(@RequestBody Role role) {
        return service.save(role);
    }

    // ==========================================
    // Get All Roles
    // ==========================================
    @GetMapping
    public List<Role> getAll() {
        return service.getAll();
    }

    // ==========================================
    // Get Role By ID
    // ==========================================
    @GetMapping("/{id}")
    public Role getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // ==========================================
    // Get Role By Name
    // ==========================================
    @GetMapping("/name/{name}")
    public Role getByName(@PathVariable String name) {
        return service.getByName(name);
    }

    // ==========================================
    // Update Role
    // ==========================================
    @PutMapping("/{id}")
    public Role update(@PathVariable Long id,
                       @RequestBody Role role) {

        return service.update(id, role);
    }

    // ==========================================
    // Delete Role
    // ==========================================
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.delete(id);
    }

}
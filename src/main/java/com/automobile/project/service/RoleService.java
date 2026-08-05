package com.automobile.project.service;

import com.automobile.project.entity.Role;
import com.automobile.project.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository repository;

    // ==========================================
    // Save Role
    // ==========================================
    public Role save(Role role) {

        if (role.getName() == null || role.getName().isBlank()) {
            throw new RuntimeException("Role name cannot be empty.");
        }

        String roleName = role.getName().toUpperCase();

        // Automatically add ROLE_ prefix
        if (!roleName.startsWith("ROLE_")) {
            roleName = "ROLE_" + roleName;
        }

        if (repository.findByName(roleName).isPresent()) {
            throw new RuntimeException("Role already exists: " + roleName);
        }

        role.setName(roleName);

        return repository.save(role);
    }

    // ==========================================
    // Get All Roles
    // ==========================================
    public List<Role> getAll() {
        return repository.findAll();
    }

    // ==========================================
    // Get Role By ID
    // ==========================================
    public Role getById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Role not found with ID : " + id));

    }

    // ==========================================
    // Get Role By Name
    // ==========================================
    public Role getByName(String name) {

        String roleName = name.toUpperCase();

        if (!roleName.startsWith("ROLE_")) {
            roleName = "ROLE_" + roleName;
        }

        String finalRoleName = roleName;
        return repository.findByName(roleName)
                .orElseThrow(() ->
                        new RuntimeException("Role not found : " + finalRoleName));

    }

    // ==========================================
    // Update Role
    // ==========================================
    public Role update(Long id, Role role) {

        Role existingRole = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Role not found with ID : " + id));

        String roleName = role.getName().toUpperCase();

        if (!roleName.startsWith("ROLE_")) {
            roleName = "ROLE_" + roleName;
        }

        existingRole.setName(roleName);

        return repository.save(existingRole);
    }

    // ==========================================
    // Delete Role
    // ==========================================
    public String delete(Long id) {

        Role role = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Role not found with ID : " + id));

        repository.delete(role);

        return "Role deleted successfully.";
    }

}
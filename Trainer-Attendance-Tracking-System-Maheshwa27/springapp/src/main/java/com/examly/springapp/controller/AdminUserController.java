package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;

@RestController
@RequestMapping("/admin")
public class AdminUserController {

    @Autowired
    private AdminUserRepository adminUserRepository;

    @PostMapping("/create")
    public AdminUser createAdmin(@RequestBody AdminUser admin) {
        return adminUserRepository.save(admin);
    }

    @GetMapping("/{id}")
    public AdminUser getAdminById(@PathVariable Long id) {
        return adminUserRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public AdminUser updateAdmin(
            @PathVariable Long id,
            
            
            
            
            AdminUser admin) {

        AdminUser existing = adminUserRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setUsername(admin.getUsername());
            existing.setPassword(admin.getPassword());
            return adminUserRepository.save(existing);
        }
        return null;
    }

    @GetMapping
    public List<AdminUser> getAllAdmins() {
        return adminUserRepository.findAll();
    }
}

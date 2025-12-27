package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;

@RestController
@RequestMapping("/admin")
public class AdminUserController {

    @Autowired
    private AdminUserService adminUserService;

    @PostMapping("/create")
    public AdminUser createAdmin(@RequestBody AdminUser admin) {
        return adminUserService.createAdmin(admin);
    }

    @GetMapping("/{id}")
    public AdminUser getAdminById(@PathVariable Long id) {
        return adminUserService.getAdminById(id);
    }

    @PutMapping("/{id}")
    public AdminUser updateAdmin(@PathVariable Long id,
                                 @RequestBody AdminUser admin) {
        return adminUserService.updateAdmin(id, admin);
    }

    @GetMapping
    public List<AdminUser> getAllAdmins() {
        return adminUserService.getAllAdmins();
    }
}

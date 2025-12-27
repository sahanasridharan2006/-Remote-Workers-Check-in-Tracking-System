package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;

@Service
public class AdminUserServiceImpl implements AdminUserService {

    @Autowired
    private AdminUserRepository adminUserRepository;

    @Override
    public AdminUser createAdmin(AdminUser admin) {
        return adminUserRepository.save(admin);
    }

    @Override
    public AdminUser getAdminById(Long id) {
        return adminUserRepository.findById(id).orElse(null);
    }

    @Override
    public AdminUser updateAdmin(Long id, AdminUser admin) {
        AdminUser existing = adminUserRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setUsername(admin.getUsername());
            existing.setPassword(admin.getPassword());
            return adminUserRepository.save(existing);
        }
        return null;
    }

    @Override
    public List<AdminUser> getAllAdmins() {
        return adminUserRepository.findAll();
    }
}

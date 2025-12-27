package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.AdminUser;

public interface AdminUserService {

    AdminUser createAdmin(AdminUser admin);

    AdminUser getAdminById(Long id);

    AdminUser updateAdmin(Long id, AdminUser admin);

    List<AdminUser> getAllAdmins();
}

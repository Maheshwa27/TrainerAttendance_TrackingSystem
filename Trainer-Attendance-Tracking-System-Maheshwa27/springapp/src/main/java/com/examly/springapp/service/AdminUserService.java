package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.AdminUser;

public interface AdminUserService {

    AdminUser saveAdmin(AdminUser admin);

    AdminUser getAdminById(Long id);

    List<AdminUser> getAllAdmins();
}

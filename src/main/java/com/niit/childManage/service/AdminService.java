package com.niit.childManage.service;

import com.niit.childManage.pojo.Admin;
import java.util.List;

public interface AdminService {
    Admin getAdminById(int id);
    List<Admin> getAllAdmins();
    int addAdmin(Admin admin);
    int updateAdmin(Admin admin);
    int deleteAdmin(int id);
}
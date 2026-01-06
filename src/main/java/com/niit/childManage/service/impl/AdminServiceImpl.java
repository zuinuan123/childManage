package com.niit.childManage.service.impl;

import com.niit.childManage.mapper.AdminMapper;
import com.niit.childManage.pojo.Admin;
import com.niit.childManage.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminMapper adminMapper;

    @Override
    public Admin getAdminById(int id) {
        return adminMapper.selectById(id);
    }

    @Override
    public List<Admin> getAllAdmins() {
        return adminMapper.selectAll();
    }

    @Override
    public int addAdmin(Admin admin) {
        return adminMapper.insert(admin);
    }

    @Override
    public int updateAdmin(Admin admin) {
        return adminMapper.update(admin);
    }

    @Override
    public int deleteAdmin(int id) {
        return adminMapper.delete(id);
    }
}

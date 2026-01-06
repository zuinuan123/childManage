package com.niit.childManage.service;

import com.niit.childManage.pojo.User;
import java.util.List;

public interface UserService {
    User getUserById(int uid);
    List<User> getAllUsers();
    int addUser(User user);
    int updateUser(User user);
    int deleteUser(int uid);
}

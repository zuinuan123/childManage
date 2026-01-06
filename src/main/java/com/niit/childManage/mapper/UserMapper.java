package com.niit.childManage.mapper;

import com.niit.childManage.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface UserMapper {
    User selectById(int uid);
    List<User> selectAll();
    int insert(User user);
    int update(User user);
    int delete(int uid);
}
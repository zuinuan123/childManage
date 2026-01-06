package com.niit.childManage.mapper;

import com.niit.childManage.pojo.Admin;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface AdminMapper {
    Admin selectById(int id);
    List<Admin> selectAll();
    int insert(Admin admin);
    int update(Admin admin);
    int delete(int id);
}
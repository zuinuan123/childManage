package com.niit.childManage.mapper;

import com.niit.childManage.pojo.Classes;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface ClassesMapper {
    Classes selectById(int cid);
    List<Classes> selectAll();
    int insert(Classes classes);
    int update(Classes classes);
    int delete(int cid);
}
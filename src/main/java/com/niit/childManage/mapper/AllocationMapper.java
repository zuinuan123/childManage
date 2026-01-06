package com.niit.childManage.mapper;

import com.niit.childManage.pojo.Allocation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface AllocationMapper {
    Allocation selectById(@Param("cid") int cid, @Param("uid") int uid);
    List<Allocation> selectAll();
    int insert(Allocation allocation);
    int delete(@Param("cid") int cid, @Param("uid") int uid);
}
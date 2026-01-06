package com.niit.childManage.mapper;

import com.niit.childManage.pojo.Course;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface CourseMapper {
    Course selectById(int course);
    List<Course> selectAll();
    int insert(Course course);
    int update(Course course);
    int delete(int course);
}
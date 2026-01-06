package com.niit.childManage.service.impl;

import com.niit.childManage.mapper.CourseMapper;
import com.niit.childManage.pojo.Course;
import com.niit.childManage.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseMapper courseMapper;

    @Override
    public Course getCourseById(int course) {
        return courseMapper.selectById(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return courseMapper.selectAll();
    }

    @Override
    public int addCourse(Course course) {
        return courseMapper.insert(course);
    }

    @Override
    public int updateCourse(Course course) {
        return courseMapper.update(course);
    }

    @Override
    public int deleteCourse(int course) {
        return courseMapper.delete(course);
    }
}
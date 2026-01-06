package com.niit.childManage.service;

import com.niit.childManage.pojo.Course;
import java.util.List;

public interface CourseService {
    Course getCourseById(int course);
    List<Course> getAllCourses();
    int addCourse(Course course);
    int updateCourse(Course course);
    int deleteCourse(int course);
}
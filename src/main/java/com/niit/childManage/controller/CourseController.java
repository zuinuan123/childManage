package com.niit.childManage.controller;

import com.niit.childManage.pojo.Course;
import com.niit.childManage.pojo.User;
import com.niit.childManage.service.CourseService;
import com.niit.childManage.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CourseService courseService;
    @Autowired
    private UserService userService;

    @GetMapping
    public String list(Model model,
                       @RequestParam(value = "errorMsg", required = false) String errorMsg,
                       @RequestParam(value = "teacherIds", required = false) List<Integer> teacherIds,
                       @RequestParam(value = "teacherNames", required = false) List<String> teacherNames) {
        model.addAttribute("courses", courseService.getAllCourses());
        if (errorMsg != null) {
            model.addAttribute("errorMsg", errorMsg);
            model.addAttribute("teacherIds", teacherIds);
            model.addAttribute("teacherNames", teacherNames);
        }
        return "course";
    }

    @PostMapping("/add")
    public String add(Course course) {
        courseService.addCourse(course);
        return "redirect:/course";
    }

    @PostMapping("/edit")
    public String edit(Course course) {
        courseService.updateCourse(course);
        return "redirect:/course";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id, Model model) {
        // 检查是否有老师负责该课程
        List<User> teachers = userService.getAllUsers().stream()
                .filter(u -> u.getState() == 1)
                .filter(u -> u.getCourse() != null && u.getCourse().contains(getCourseNameById(id)))
                .collect(Collectors.toList());
        if (!teachers.isEmpty()) {
            // 有老师在任教，返回错误信息和老师列表
            String errorMsg = "当前课程仍有老师在任教，无法删除。";
            List<Integer> teacherIds = teachers.stream().map(User::getUid).collect(Collectors.toList());
            List<String> teacherNames = teachers.stream().map(User::getUname).collect(Collectors.toList());
            model.addAttribute("courses", courseService.getAllCourses());
            model.addAttribute("errorMsg", errorMsg);
            model.addAttribute("teacherIds", teacherIds);
            model.addAttribute("teacherNames", teacherNames);
            return "course";
        }
        courseService.deleteCourse(id);
        return "redirect:/course";
    }

    // 辅助方法：根据课程id获取课程名
    private String getCourseNameById(int id) {
        Course course = courseService.getCourseById(id);
        return course != null ? course.getConame() : "";
    }
}
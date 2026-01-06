package com.niit.childManage.controller;

import com.niit.childManage.pojo.Allocation;
import com.niit.childManage.pojo.Classes;
import com.niit.childManage.pojo.User;
import com.niit.childManage.pojo.Course;
import com.niit.childManage.service.AllocationService;
import com.niit.childManage.service.ClassesService;
import com.niit.childManage.service.UserService;
import com.niit.childManage.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private CourseService courseService;

    @GetMapping("/teacher")
    public String teacherList(
            @RequestParam(required = false) Integer uid,
            @RequestParam(required = false) String uname,
            @RequestParam(required = false) String course,
            @RequestParam(required = false) Integer cid,
            Model model) {
        List<User> allTeachers = userService.getAllUsers()
                .stream()
                .filter(u -> u.getState() == 1)
                .filter(u -> uid == null || u.getUid() == uid)
                .filter(u -> uname == null || u.getUname().contains(uname))
                .filter(u -> course == null || course.isEmpty() || (u.getCourse() != null && u.getCourse().contains(course)))
                .collect(Collectors.toList());

        // 获取所有班级
        List<Classes> classesList = classesService.getAllClasses();
        model.addAttribute("classesList", classesList);

        // 获取所有分配关系
        List<Allocation> allocations = allocationService.getAllAllocations();

        List<User> teachers;
        if (cid == null) {
            teachers = allTeachers;
        } else {
            // 只显示分配到该班级的老师
            List<Integer> teacherIds = allocations.stream()
                    .filter(a -> a.getCid() == cid)
                    .map(Allocation::getUid)
                    .collect(Collectors.toList());
            teachers = allTeachers.stream()
                    .filter(u -> teacherIds.contains(u.getUid()))
                    .collect(Collectors.toList());
        }



        List<Course> courses = courseService.getAllCourses();
        model.addAttribute("teachers", teachers);
        model.addAttribute("courses", courses);

        // 在 teacherList 方法里添加如下代码
        // 构建老师所教班级字符串 Map
        Map<Integer, String> teacherClassMap = new HashMap<>();
        for (User teacher : allTeachers) {
            List<Integer> classIds = allocations.stream()
                    .filter(a -> a.getUid() == teacher.getUid())
                    .map(Allocation::getCid)
                    .collect(Collectors.toList());
            String classNames = classesList.stream()
                    .filter(cls -> classIds.contains(cls.getCid()))
                    .map(cls -> cls.getGrade() + "级" + cls.getCname())
                    .collect(Collectors.joining(","));
            teacherClassMap.put(teacher.getUid(), classNames);
        }
        model.addAttribute("teacherClassMap", teacherClassMap);
        return "teacher";
    }

    // 新增老师
    @PostMapping("/teacher/add")
    public String addTeacher(@RequestParam String uname, @RequestParam String course) {
        User user = new User();
        user.setUname(uname);
        user.setCourse(course);
        user.setState(1); // 老师
        userService.addUser(user);
        return "redirect:/teacher";
    }

    // 编辑老师
    @PostMapping("/teacher/edit")
    public String editTeacher(@RequestParam int uid, @RequestParam String uname, @RequestParam String course) {
        User user = userService.getUserById(uid);
        if (user != null && user.getState() == 1) {
            user.setUname(uname);
            user.setCourse(course);
            userService.updateUser(user);
        }
        return "redirect:/teacher";
    }

    // 删除老师
    @PostMapping("/teacher/delete/{id}")
    public String deleteTeacher(@PathVariable("id") int uid) {
        User user = userService.getUserById(uid);
        if (user != null && user.getState() == 1) {
            userService.deleteUser(uid);
        }
        return "redirect:/teacher";
    }

    @Autowired
    private ClassesService classesService;
    @Autowired
    private AllocationService allocationService;

    @GetMapping("/student")
    public String studentList(
            @RequestParam(required = false) Integer uid,
            @RequestParam(required = false) String uname,
            @RequestParam(required = false) Integer cid,
            Model model) {
        List<User> allStudents = userService.getAllUsers()
                .stream()
                .filter(u -> u.getState() == 0)
                .filter(u -> uid == null || u.getUid() == uid)
                .filter(u -> uname == null || u.getUname().contains(uname))
                .collect(Collectors.toList());

        List<Classes> classesList = classesService.getAllClasses();
        model.addAttribute("classesList", classesList);

        List<Allocation> allocations = allocationService.getAllAllocations();
        Map<Integer, Classes> studentClassMap = new HashMap<>();
        for (Allocation alloc : allocations) {
            for (Classes cls : classesList) {
                if (alloc.getCid() == cls.getCid()) {
                    studentClassMap.put(alloc.getUid(), cls);
                }
            }
        }
        model.addAttribute("studentClassMap", studentClassMap);

        List<User> students;
        if (cid == null) {
            students = allStudents;
        } else if (cid == -1) {
            // 未分配
            students = allStudents.stream()
                    .filter(u -> !studentClassMap.containsKey(u.getUid()))
                    .collect(Collectors.toList());
        } else {
            // 已分配到指定班级
            students = allStudents.stream()
                    .filter(u -> studentClassMap.get(u.getUid()) != null && studentClassMap.get(u.getUid()).getCid() == cid)
                    .collect(Collectors.toList());
        }

        model.addAttribute("students", students);
        return "student";
    }

    @PostMapping("/student/add")
    public String addStudent(@RequestParam String uname) {
        User user = new User();
        user.setUname(uname);
        user.setState(0); // 学生
        userService.addUser(user);
        return "redirect:/student";
    }

    @PostMapping("/student/edit")
    public String editStudent(@RequestParam int uid, @RequestParam String uname) {
        User user = userService.getUserById(uid);
        if (user != null && user.getState() == 0) {
            user.setUname(uname);
            userService.updateUser(user);
        }
        return "redirect:/student";
    }

    @PostMapping("/student/delete/{id}")
    public String deleteStudent(@PathVariable("id") int uid) {
        User user = userService.getUserById(uid);
        if (user != null && user.getState() == 0) {
            userService.deleteUser(uid);
        }
        return "redirect:/student";
    }
}
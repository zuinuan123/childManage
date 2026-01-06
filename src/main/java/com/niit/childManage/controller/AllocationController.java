package com.niit.childManage.controller;

import com.niit.childManage.pojo.Allocation;
import com.niit.childManage.pojo.User;
import com.niit.childManage.pojo.Course;
import com.niit.childManage.service.AllocationService;
import com.niit.childManage.service.UserService;
import com.niit.childManage.service.CourseService;
import com.niit.childManage.pojo.Classes;
import com.niit.childManage.service.ClassesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/allocation")
public class AllocationController {

    @Autowired
    private AllocationService allocationService;
    @Autowired
    private UserService userService;
    @Autowired
    private ClassesService classesService;
    @Autowired
    private CourseService courseService;

    @GetMapping("/detail/{cid}")
    public String allocationDetail(
            @PathVariable("cid") int cid,
            @RequestParam(required = false) Integer searchUid,
            @RequestParam(required = false) String searchUname,
            @RequestParam(required = false) String searchCourse,
            @RequestParam(required = false) Integer searchStudentUid,
            @RequestParam(required = false) String searchStudentUname,
            Model model) {
        Classes cls = classesService.getClassesById(cid);
        List<Allocation> allocations = allocationService.getAllAllocations()
                .stream().filter(a -> a.getCid() == cid).collect(Collectors.toList());
        List<Course> courses = courseService.getAllCourses();

        // 支持多条件搜索老师
        List<User> allTeachers = userService.getAllUsers().stream()
                .filter(u -> u.getState() == 1)
                .filter(u -> searchUid == null || u.getUid() == searchUid)
                .filter(u -> searchUname == null || u.getUname().contains(searchUname))
                .filter(u -> searchCourse == null || searchCourse.isEmpty() ||
                        (u.getCourse() != null && u.getCourse().contains(searchCourse)))
                .collect(Collectors.toList());

        List<User> allocatedTeachers = allocations.stream()
                .map(a -> userService.getUserById(a.getUid()))
                .filter(u -> u != null && u.getState() == 1)
                .collect(Collectors.toList());
        List<User> allocatedStudents = allocations.stream()
                .map(a -> userService.getUserById(a.getUid()))
                .filter(u -> u != null && u.getState() == 0)
                .collect(Collectors.toList());

        // 获取所有未分配到该班级的学生
        List<User> allStudents = userService.getAllUsers().stream()
                .filter(u -> u.getState() == 0)
                .collect(Collectors.toList());
        // AllocationController.java allocationDetail 方法
        List<Integer> allAllocatedStudentIds = allocationService.getAllAllocations()
                .stream()
                .map(Allocation::getUid)
                .collect(Collectors.toList());

        List<User> unallocatedStudents = allStudents.stream()
                .filter(s -> !allAllocatedStudentIds.contains(s.getUid()))
                .filter(s -> searchStudentUid == null || s.getUid() == searchStudentUid)
                .filter(s -> searchStudentUname == null || s.getUname().contains(searchStudentUname))
                .collect(Collectors.toList());
        model.addAttribute("searchStudentUid", searchStudentUid);
        model.addAttribute("searchStudentUname", searchStudentUname);
        model.addAttribute("unallocatedStudents", unallocatedStudents);
        model.addAttribute("cls", cls);
        model.addAttribute("allocations", allocations);
        model.addAttribute("allocatedTeachers", allocatedTeachers);
        model.addAttribute("allocatedStudents", allocatedStudents);
        model.addAttribute("allTeachers", allTeachers);
        model.addAttribute("courses", courses);
        model.addAttribute("searchUid", searchUid);
        model.addAttribute("searchUname", searchUname);
        model.addAttribute("searchCourse", searchCourse);
        return "allocation";
    }

    @PostMapping("/add")
    @ResponseBody
    public Map<String, Object> addAllocationJson(@RequestBody Map<String, Object> req) {
        int cid = Integer.parseInt(req.get("cid").toString());
        int uid = Integer.parseInt(req.get("uid").toString());
        Map<String, Object> result = new HashMap<>();
        User newTeacher = userService.getUserById(uid);

        if (newTeacher == null || newTeacher.getState() != 1) {
            result.put("success", false);
            result.put("msg", "请选择有效的老师");
            return result;
        }
        List<Allocation> allocations = allocationService.getAllAllocations()
                .stream().filter(a -> a.getCid() == cid).collect(Collectors.toList());
        List<User> allocatedTeachers = allocations.stream()
                .map(a -> userService.getUserById(a.getUid()))
                .filter(u -> u != null && u.getState() == 1)
                .collect(Collectors.toList());
        boolean hasSameCourse = allocatedTeachers.stream()
                .anyMatch(t -> t.getCourse() != null && t.getCourse().equals(newTeacher.getCourse()));
        if (hasSameCourse) {
            result.put("success", false);
            result.put("msg", "该班级已分配此科目的老师！");
            return result;
        }
        allocationService.addAllocation(new Allocation() {{
            setCid(cid);
            setUid(uid);
        }});
        result.put("success", true);
        return result;
    }

    // AllocationController.java
    @PostMapping("/addStudent")
    @ResponseBody
    public Map<String, Object> addStudentAllocation(@RequestBody Map<String, Object> req) {
        int cid = Integer.parseInt(req.get("cid").toString());
        int uid = Integer.parseInt(req.get("uid").toString());
        Map<String, Object> result = new HashMap<>();
        User student = userService.getUserById(uid);

        if (student == null || student.getState() != 0) {
            result.put("success", false);
            result.put("msg", "请选择有效的学生");
            return result;
        }
        // 检查该学生是否已分配到任意班级（只查uid，不查cid）
        boolean alreadyAllocated = allocationService.getAllAllocations()
                .stream()
                .anyMatch(a -> a.getUid() == uid);
        if (alreadyAllocated) {
            result.put("success", false);
            result.put("msg", "该学生已分配到其他班级");
            return result;
        }
        allocationService.addAllocation(new Allocation() {{
            setCid(cid);
            setUid(uid);
        }});
        result.put("success", true);
        return result;
    }

    // 删除分配
    @PostMapping("/delete")
    public String deleteAllocation(@RequestParam int cid, @RequestParam int uid) {
        allocationService.deleteAllocation(cid, uid);
        return "redirect:/allocation/detail/" + cid;
    }
}
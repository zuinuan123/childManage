package com.niit.childManage.controller;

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
@RequestMapping("/classes")
public class ClassesController {

    @Autowired
    private ClassesService classesService;

    // 班级列表
    @GetMapping
    public String list(Model model) {
        List<Classes> classesList = classesService.getAllClasses();
        model.addAttribute("classesList", classesList);
        // 获取所有年级去重
        List<Integer> grades = classesList.stream().map(Classes::getGrade).distinct().sorted().collect(Collectors.toList());
        model.addAttribute("grades", grades);
        return "classes";
    }

    // 新增班级
    @PostMapping("/add")
    public String add(@RequestParam int grade, @RequestParam String cname) {
        Classes cls = new Classes();
        cls.setGrade(grade);
        cls.setCname(cname);
        classesService.addClasses(cls);
        return "redirect:/classes";
    }

    // 班级详情，跳转到allocation.html
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") int cid, Model model) {
        Classes cls = classesService.getClassesById(cid);
        model.addAttribute("cls", cls);
        return "allocation";
    }

    @PostMapping("/edit")
    @ResponseBody
    public Map<String, Object> editClass(@RequestParam int cid, @RequestParam int grade, @RequestParam String cname) {
        Map<String, Object> result = new HashMap<>();
        Classes cls = classesService.getClassesById(cid);
        if (cls == null) {
            result.put("success", false);
            result.put("msg", "班级不存在");
            return result;
        }
        cls.setGrade(grade);
        cls.setCname(cname);
        classesService.updateClasses(cls);
        result.put("success", true);
        return result;
    }
}
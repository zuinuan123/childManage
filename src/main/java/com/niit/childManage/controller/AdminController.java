package com.niit.childManage.controller;

import com.niit.childManage.pojo.Admin;
import com.niit.childManage.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {

    @Autowired
    private AdminService adminService;

    // 登录页 GET
    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    // 登录表单 POST
    @PostMapping("/login")
    public String login(@RequestParam String name,
                        @RequestParam String password,
                        Model model,
                        HttpSession session) {
        Admin admin = adminService.getAllAdmins()
                .stream()
                .filter(a -> a.getName().equals(name) && a.getPassword().equals(password))
                .findFirst()
                .orElse(null);
        if (admin != null) {
            session.setAttribute("adminName", admin.getName());
            session.setAttribute("adminId", admin.getId());
            return "redirect:/home";
        } else {
            model.addAttribute("error", "用户名或密码错误");
            return "login";
        }
    }

    // 主页 GET
    @GetMapping("/home")
    public String home(@RequestParam(value = "module", required = false, defaultValue = "student") String module,
                       Model model,
                       HttpSession session) {
        String adminName = (String) session.getAttribute("adminName");
        if (adminName == null) {
            return "redirect:/login";
        }
        model.addAttribute("adminName", adminName);
        model.addAttribute("active", module);
        return "home";
    }


    // 管理员信息页面，带所有管理员列表
    @GetMapping("/admin")
    public String adminInfo(Model model, HttpSession session) {
        Integer adminId = (Integer) session.getAttribute("adminId");
        if (adminId == null) {
            return "redirect:/login";
        }
        Admin admin = adminService.getAdminById(adminId);
        model.addAttribute("admin", admin);
        model.addAttribute("adminList", adminService.getAllAdmins());
        return "admin";
    }
 

    // 修改密码
    @PostMapping("/admin/update")
    public String updatePassword(@RequestParam int id,
                                 @RequestParam String password,
                                 Model model,
                                 HttpSession session) {
        Admin admin = adminService.getAdminById(id);
        if (admin != null) {
            admin.setPassword(password);
            adminService.updateAdmin(admin);
            model.addAttribute("admin", admin);
            model.addAttribute("msg", "密码修改成功！");
        } else {
            model.addAttribute("msg", "未找到管理员信息！");
        }
        return "admin";
    }


    // 添加管理员
    @PostMapping("/admin/add")
    public String addAdmin(@RequestParam String name, @RequestParam String password, Model model, HttpSession session) {
        Admin admin = new Admin();
        admin.setName(name);
        admin.setPassword(password);
        adminService.addAdmin(admin);
        return "redirect:/admin";
    }

    @GetMapping("/logout")
    public String logoutGet(HttpSession session) {
        session.invalidate();
        return "login";
    }

}
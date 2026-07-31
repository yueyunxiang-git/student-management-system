package com.example.student.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.student.entity.Admin;
import com.example.student.service.AdminService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {
    @Autowired
    private AdminService adminService;

    @GetMapping("/")
    public String toLogin(){
        return "login";
    }

    @PostMapping("/login")
    public String login(String username, String password, Model model, HttpSession session){
        LambdaQueryWrapper<Admin> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Admin::getUsername,username)
                .eq(Admin::getPassword,password);
        Admin admin = adminService.getOne(wrapper);
        if(admin != null){
            session.setAttribute("loginUser",admin);
            return "redirect:/student/list";
        }else{
            model.addAttribute("msg","账号或密码错误");
            return "login";
        }
    }
}
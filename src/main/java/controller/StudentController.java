package com.example.student.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.student.entity.Student;
import com.example.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/list")
    public String list(Model model, @RequestParam(required = false) String searchName){
        Page<Student> page = new Page<>(1,10);
        IPage<Student> pageData = studentService.page(page);
        model.addAttribute("pageData",pageData);
        return "student/list";
    }

    @GetMapping("/toAdd")
    public String toAdd(){
        return "student/add";
    }

    @PostMapping("/add")
    public String add(Student student){
        studentService.save(student);
        return "redirect:/student/list";
    }

    @GetMapping("/toEdit")
    public String toEdit(Integer id, Model model){
        Student student = studentService.getById(id);
        model.addAttribute("stu",student);
        return "student/edit";
    }

    @PostMapping("/update")
    public String update(Student student){
        studentService.updateById(student);
        return "redirect:/student/list";
    }

    @GetMapping("/delete")
    public String delete(Integer id){
        studentService.removeById(id);
        return "redirect:/student/list";
    }
}
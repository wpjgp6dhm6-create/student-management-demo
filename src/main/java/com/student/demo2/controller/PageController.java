package com.student.demo2.controller;

import com.student.demo2.entity.Student;
import com.student.demo2.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/page")
public class PageController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public String studentPage(Model model) {
        List<Student> students = studentService.list();
        model.addAttribute("students", students);
        return "student";
    }
}

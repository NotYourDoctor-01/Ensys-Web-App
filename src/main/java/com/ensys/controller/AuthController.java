package com.ensys.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

import com.ensys.model.Student;
import com.ensys.model.TestStudent;
import com.ensys.repository.StudentRepo;
import com.ensys.repository.TestStudentRepo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class AuthController {

    @Autowired
    private StudentRepo studentRepo;

    @GetMapping("student")
    public String showStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "student";
    }

    @PostMapping("/student/save")
    public String studentCred(@ModelAttribute Student student) {
        studentRepo.save(student);

        return "redirect:/display.html";
    }

}

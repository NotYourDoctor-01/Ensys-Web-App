package com.ensys.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

import com.ensys.model.Student;
import com.ensys.repository.StudentRepo;
import com.ensys.specs.StudentSpecs;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class AdminController {

    @Autowired
    private StudentRepo studentRepo;

    // Display admin login HTML view
    @GetMapping("/admin")
    public String admin() {
        return "admin";
    }

    @PostMapping("/admin")
    public String adminCred(@RequestParam String password, Model model) {
        if (!password.equals("admin1234")) {
            model.addAttribute("error", "Incorrect password");
            return "admin";
        }

        return "redirect:/admin-dashboard";
    }

    // Controller for showing total student count and list of enrolled students
    @GetMapping("/admin-dashboard")
    public String adminDashboard(
            @RequestParam(required = false) String yearLevel,
            @RequestParam(required = false) String course,
            @RequestParam(required = false) String semester,
            Model model) {

        Specification<Student> spec = Specification.allOf(
                StudentSpecs.hasYearLevel(yearLevel),
                StudentSpecs.hasSemester(semester),
                StudentSpecs.hasCourse(course));

        List<Student> students = studentRepo.findAll(spec);
        int studentTotal = (int) studentRepo.count();

        model.addAttribute("students", students);
        model.addAttribute("total", studentTotal);

        return "adminDashboard";
    }

}

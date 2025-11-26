package com.ensys.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

import com.ensys.model.Student;
import com.ensys.repository.StudentRepo;

import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class AdminController {

    @Autowired
    private StudentRepo studentRepo;

    // Controller for showing total student count and list of enrolled students
    @GetMapping("/admin-dashboard")
    public String adminDashboard(@RequestParam(required = false) String yearLevel,
            @RequestParam(required = false) String course, @RequestParam(required = false) String semester,
            Model model) {
        List<Student> students;

        boolean filterByYear = (yearLevel != null && !yearLevel.isEmpty());
        boolean filterByCourse = (course != null && !course.isEmpty());
        boolean filterBySemester = (semester != null && !semester.isEmpty());

        // Filter student list
        if (filterByYear && filterByCourse && filterBySemester) {
            students = studentRepo.findByYearLevelAndCourseAndSemester(yearLevel, course, semester);
        } else if (filterByCourse) {
            students = studentRepo.findByCourse(course);
        } else if (filterByYear) {
            students = studentRepo.findByYearLevel(yearLevel);
        } else if (filterBySemester) {
            students = studentRepo.findBySemester(semester);
        } else {
            students = studentRepo.findAll();
        }

        // Add students and total objects to adminDashboard view
        model.addAttribute("students", students);
        model.addAttribute("total", students.size());

        // Return adminDashboard HTML view
        return "adminDashboard";
    }

}

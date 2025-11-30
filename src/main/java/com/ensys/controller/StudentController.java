package com.ensys.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

import com.ensys.model.Student;
import com.ensys.model.Subjects;
import com.ensys.repository.StudentRepo;
import com.ensys.repository.SubjectRepo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentRepo studentRepo;

    @Autowired
    private SubjectRepo subjectRepo;

    // Create new Student object and display student sign up HTML view
    @GetMapping("/student")
    public String showStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "student";
    }

    // Method for saving student credetials to databse and fetching subjects
    // from database that match student's information
    @PostMapping("/student/save")
    public String studentCred(@ModelAttribute Student student, Model model) {
        studentRepo.save(student);

        Student lastStudent = studentRepo.findTopByOrderByIdDesc();

        int year = Integer.parseInt(lastStudent.getYearLevel());
        String semester = lastStudent.getSemester();

        List<Subjects> subjects = subjectRepo.findByCourseAndYearAndSemester(lastStudent.getCourse(), year, semester);

        model.addAttribute("student", lastStudent);
        model.addAttribute("subjects", subjects);

        return "display";
    }
}

package com.ensys.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

import com.ensys.model.Student;
import com.ensys.model.Subjects;
import com.ensys.model.CashPayment;
import com.ensys.repository.StudentRepo;
import com.ensys.repository.SubjectRepo;
import com.ensys.repository.CashPaymentRepo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class AuthController {

    @Autowired
    private StudentRepo studentRepo;

    @Autowired
    private SubjectRepo subjectRepo;

    @Autowired
    private CashPaymentRepo cashPaymentRepo;

    @GetMapping("/student")
    public String showStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "student";
    }

    @PostMapping("/student/save")
    public String studentCred(@ModelAttribute Student student, Model model) {
        studentRepo.save(student);

        Student lastStudent = studentRepo.findTopByOrderByIdDesc();
        // Subjects subs = subjectRepo();

        int year = Integer.parseInt(lastStudent.getYearLevel());
        String semester = lastStudent.getSemester();

        System.out.println("DEBUG COURSE: " + lastStudent.getCourse());
        System.out.println("DEBUG YEAR: " + lastStudent.getYearLevel());
        System.out.println("DEBUG SEMESTER: " + lastStudent.getSemester());

        List<Subjects> subjects = subjectRepo.findByCourseAndYearAndSemester(lastStudent.getCourse(), year, semester);

        model.addAttribute("student", lastStudent);
        model.addAttribute("subjects", subjects);

        return "display";
    }

    @GetMapping("/cash")
    public String getCashPayment(Model model) {
        model.addAttribute("cashPayment", new CashPayment());
        return "cash";
    }

    @PostMapping("/pay/cash")
    public String enoughCash(@ModelAttribute CashPayment cashPayment, Model model) {
        cashPaymentRepo.save(cashPayment);

        CashPayment lastPayment = cashPaymentRepo.findTopByOrderByIdDesc();

        int pays = lastPayment.getCashMoney();

        if (pays >= 4000) {
            return "paid";
        } else {
            return "notEnough";
        }
    }

}

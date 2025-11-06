package com.ensys.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ensys.model.Student;

@Controller
public class HomeController {
    @RequestMapping("/")
    public String index() {
        return "landing.html";
    }

    @RequestMapping("/fakeStudent")
    public String student() {
        return "fakeStudent.html";
    }

    @RequestMapping("/login")
    public String login() {
        return "login.html";
    }

    @RequestMapping("/admin")
    public String admin() {
        return "admin.html";
    }

    @RequestMapping("/payment")
    public String payment() {
        return "payment.html";
    }

    @RequestMapping("/cash")
    public String cash() {
        return "cash.html";
    }

    @RequestMapping("/inst")
    public String inst() {
        return "inst.html";
    }

    @RequestMapping("payInst")
    public String payInst() {
        return "paid.html";
    }

    @RequestMapping("payCash")
    public String payCash() {
        return "paid.html";
    }

    // @RequestMapping("/student/save")
    // public String displaySubs() {

    // return "/display.html";
    // }
}

package com.ensys.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
    // Display landing page HTML view
    @RequestMapping("/")
    public String index() {
        return "landing";
    }

    // Display login page HTML view
    @RequestMapping("/login")
    public String login() {
        return "login";
    }

    // Display admin login HTML view
    @RequestMapping("/admin")
    public String admin() {
        return "admin";
    }
}

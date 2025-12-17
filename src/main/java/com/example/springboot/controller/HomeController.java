package com.example.springboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("message", "Welcome to Task Management System");
        return "home"; // возвращает home.html
    }

    @GetMapping("/login")
    public String login() {
        return "login"; // возвращает login.html
    }
}

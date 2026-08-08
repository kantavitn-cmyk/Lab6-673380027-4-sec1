package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "Hi I'm Kantavit Naknual");
        model.addAttribute("studentid", "673380027-4");
        return "home";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("message", "Hi my name is kantavit i'm a compter sicence student in KKU now i'm a Junior");
        return "about";
    }
}
